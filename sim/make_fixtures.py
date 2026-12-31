"""Generate seed histories for the simulated-user runs.

Dates are written as days before "today" so the app's 28-day and yearly windows
always have data no matter when the simulation runs.
Run: python3 sim/make_fixtures.py
"""
import json
import random
from pathlib import Path

OUT = Path(__file__).parent / "fixtures"


def history(seed, n, gap, start_odo, l_per_100, price, currency, dunit="KM", vunit="LITER",
            stations=("Shell", "Esso", "Costco"), octane=None, partial_every=0, use_odometer=True):
    rnd = random.Random(seed)
    out = []
    odo = start_odo
    days = gap * n
    for i in range(n):
        dist = rnd.uniform(380, 620)
        full = not (partial_every and i % partial_every == partial_every - 1)
        vol_l = dist * (l_per_100 + rnd.uniform(-0.6, 0.6)) / 100.0
        if not full:
            vol_l *= 0.5
        odo += dist
        p = price * (1 + rnd.uniform(-0.06, 0.06))
        if dunit == "MILE":
            d_out, odo_out = dist / 1.609344, odo / 1.609344
        else:
            d_out, odo_out = dist, odo
        vol_out = vol_l / 3.785411784 if vunit == "GALLON" else vol_l
        r = {
            "daysAgo": days,
            "volume": round(vol_out, 2),
            # price is per litre, so the cost is right whatever unit the volume is in
            "cost": round(vol_l * p, 2),
            "currency": currency,
            "distanceUnit": dunit,
            "volumeUnit": vunit,
            "station": rnd.choice(stations),
        }
        if octane:
            r["octane"] = octane
        if use_odometer:
            r["odometer"] = round(odo_out, 0)
        else:
            r["distance"] = round(d_out, 1)
        if not full:
            r["fullTank"] = False
        out.append(r)
        days -= gap + rnd.randint(-3, 3)
        days = max(days, 1)
    return {"refills": out}


def main():
    OUT.mkdir(exist_ok=True)
    seeds = {
        "steady-km-eur.json": history(1, 26, 16, 41200, 6.8, 1.82, "EUR", stations=("Aral", "Shell", "Total")),
        "commuter-km-cad.json": history(2, 40, 9, 88000, 8.9, 1.62, "CAD", octane=87, stations=("Costco", "Petro-Canada", "Shell", "Esso")),
        "us-miles-usd.json": history(3, 30, 12, 50000, 10.2, 0.92, "USD", dunit="MILE", vunit="GALLON", stations=("Costco", "Chevron", "Arco")),
        "few-refills.json": history(4, 3, 20, 12000, 7.5, 1.75, "EUR"),
        "trip-km-aud.json": history(6, 30, 12, 0, 7.9, 1.95, "AUD", use_odometer=False, stations=("Ampol", "BP", "7-Eleven")),
        "manual-distance-gbp.json": history(5, 18, 14, 0, 6.2, 1.45, "GBP", dunit="MILE", use_odometer=False, stations=("Tesco", "Sainsbury's", "BP")),
    }
    for name, data in seeds.items():
        (OUT / name).write_text(json.dumps(data, indent=1) + "\n")
    print("wrote", ", ".join(seeds))


if __name__ == "__main__":
    main()
