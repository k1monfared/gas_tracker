from __future__ import annotations

import datetime as dt
from dataclasses import dataclass

from .processing import Sample, paired_cost_distance, paired_distance_volume
from .units import km_to_miles, liters_to_gallons

DAYS_PER_WEEK = 7.0
DAYS_PER_MONTH = 28.0
DAYS_PER_YEAR = 365.25
MIN_RATE_REFILLS = 2
MIN_RATE_COVERAGE_DAYS = 7
STALE_AFTER_MIN_DAYS = 28
"""No projection when the last fill-up is older than this, or than the span
the rate is measured over, whichever is longer: the car may not be in use."""
MIN_YEARLY_EXTRAPOLATION_DAYS = 28


@dataclass(frozen=True, slots=True)
class WindowResult:
    window_days: int
    n_refills: int
    start: dt.date | None
    total_distance_km: float | None
    total_volume_l: float
    total_cost: float | None
    distance_per_day: float | None
    cost_per_day: float | None
    coverage_days: int = 0
    can_extrapolate: bool = False


@dataclass(frozen=True, slots=True)
class RatioMetrics:
    km_per_l: float | None
    l_per_100_km: float | None
    mpg: float | None
    cost_per_km: float | None
    avg_price_per_liter: float | None


@dataclass(frozen=True, slots=True)
class YearlyView:
    period_days: int
    n_refills: int
    actual_cost: float | None
    actual_distance_km: float | None
    extrapolated_cost: float | None
    extrapolated_distance_km: float | None


def _span_days(start: dt.date, end: dt.date) -> int:
    return max((end - start).days + 1, 1)


def _rate_basis(samples: list[Sample]) -> tuple[int, float | None, float | None]:
    """Days, distance and spend between the first and the last fill in view.

    The first fill's distance was driven before the window and its fuel is burnt
    after it, so a rate uses only the fills after the first one, over the days
    from the first fill to the last.
    """
    if len(samples) < 2:
        return 0, None, None
    later = samples[1:]
    days = (samples[-1].date - samples[0].date).days
    distances = [s.distance_km for s in later if s.distance_km is not None]
    distance = sum(distances) if len(distances) == len(later) else None
    costs = [s.cost for s in later if s.cost is not None]
    cost = sum(costs) if len(costs) == len(later) else None
    return days, distance, cost


def recent_window(
    samples: tuple[Sample, ...] | list[Sample],
    today: dt.date,
    primary_days: int = 28,
    expanded_days: int = 90,
    min_refills: int = 2,
) -> WindowResult:
    ordered = sorted(samples, key=lambda s: s.date)
    if not ordered:
        return WindowResult(
            window_days=primary_days, n_refills=0, start=None,
            total_distance_km=None, total_volume_l=0.0, total_cost=None,
            distance_per_day=None, cost_per_day=None,
            coverage_days=0, can_extrapolate=False,
        )

    def window(days: int) -> list[Sample]:
        cutoff = today - dt.timedelta(days=days - 1)
        return [s for s in ordered if s.date >= cutoff and s.date <= today]

    chosen = window(primary_days)
    used_days = primary_days
    if len(chosen) < min_refills:
        expanded = window(expanded_days)
        if len(expanded) >= min_refills or not chosen:
            chosen = expanded
            used_days = expanded_days

    if not chosen:
        return WindowResult(
            window_days=used_days, n_refills=0, start=None,
            total_distance_km=None, total_volume_l=0.0, total_cost=None,
            distance_per_day=None, cost_per_day=None,
            coverage_days=0, can_extrapolate=False,
        )

    coverage_days = _span_days(min(s.date for s in chosen), today)
    rate_days, rate_distance, rate_cost = _rate_basis(chosen)
    days_since_last = (today - chosen[-1].date).days
    stale = days_since_last > max(rate_days, STALE_AFTER_MIN_DAYS)
    can_extrapolate = (
        len(chosen) >= MIN_RATE_REFILLS and rate_days >= MIN_RATE_COVERAGE_DAYS and not stale
    )
    distances = [s.distance_km for s in chosen if s.distance_km is not None]
    costs = [s.cost for s in chosen if s.cost is not None]
    total_distance = sum(distances) if distances else None
    total_cost = sum(costs) if costs else None

    return WindowResult(
        window_days=coverage_days,
        n_refills=len(chosen),
        start=min(s.date for s in chosen),
        total_distance_km=total_distance,
        total_volume_l=sum(s.volume_l for s in chosen),
        total_cost=total_cost,
        distance_per_day=(
            rate_distance / rate_days if rate_distance is not None and can_extrapolate else None
        ),
        cost_per_day=(
            rate_cost / rate_days if rate_cost is not None and can_extrapolate else None
        ),
        coverage_days=coverage_days,
        can_extrapolate=can_extrapolate,
    )


def flow_value(per_day: float | None, period_days: float) -> float | None:
    if per_day is None:
        return None
    return per_day * period_days


def window_ratios(samples: tuple[Sample, ...] | list[Sample]) -> RatioMetrics:
    total_volume = sum(s.volume_l for s in samples)
    if total_volume == 0:
        return RatioMetrics(None, None, None, None, None)

    paired = paired_distance_volume(samples)
    if paired:
        dist, vol = paired
        km_per_l = dist / vol
        l_per_100 = vol / dist * 100
        mpg = km_to_miles(dist) / liters_to_gallons(vol)
    else:
        km_per_l = l_per_100 = mpg = None

    cost_pair = paired_cost_distance(samples)
    cost_per_km = cost_pair[0] / cost_pair[1] if cost_pair else None
    priced = [s for s in samples if s.cost is not None]
    avg_price = (
        sum(s.cost for s in priced) / sum(s.volume_l for s in priced) if priced else None
    )

    return RatioMetrics(km_per_l, l_per_100, mpg, cost_per_km, avg_price)


def yearly_view(
    samples: tuple[Sample, ...] | list[Sample],
    today: dt.date,
    year_days: int = 365,
) -> YearlyView:
    ordered = sorted(samples, key=lambda s: s.date)
    cutoff = today - dt.timedelta(days=year_days - 1)
    in_year = [s for s in ordered if s.date >= cutoff and s.date <= today]

    if not in_year:
        return YearlyView(
            period_days=year_days, n_refills=0,
            actual_cost=None, actual_distance_km=None,
            extrapolated_cost=None, extrapolated_distance_km=None,
        )

    distances = [s.distance_km for s in in_year if s.distance_km is not None]
    costs = [s.cost for s in in_year if s.cost is not None]
    total_distance = sum(distances) if distances else None
    total_cost = sum(costs) if costs else None
    rate_days, rate_distance, rate_cost = _rate_basis(in_year)
    can_extrapolate = (
        len(in_year) >= MIN_RATE_REFILLS and rate_days >= MIN_YEARLY_EXTRAPOLATION_DAYS
    )

    return YearlyView(
        period_days=year_days,
        n_refills=len(in_year),
        actual_cost=total_cost,
        actual_distance_km=total_distance,
        extrapolated_cost=(
            flow_value(rate_cost / rate_days if rate_cost is not None else None, year_days)
            if can_extrapolate else None
        ),
        extrapolated_distance_km=(
            flow_value(rate_distance / rate_days if rate_distance is not None else None, year_days)
            if can_extrapolate else None
        ),
    )
