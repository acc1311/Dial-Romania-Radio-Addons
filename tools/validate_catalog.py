import json
from pathlib import Path

root = Path(__file__).resolve().parents[1]
stations = json.loads((root / "radio/catalog/stations.json").read_text(encoding="utf-8"))
categories = json.loads((root / "radio/catalog/categories.json").read_text(encoding="utf-8"))

category_ids = {item["id"] for item in categories["categories"]}
seen = set()
errors = []

for item in stations["stations"]:
    sid = item["id"]
    if sid in seen:
        errors.append(f"ID duplicat: {sid}")
    seen.add(sid)
    unknown = set(item["categories"]) - category_ids
    if unknown:
        errors.append(f"{sid}: categorii necunoscute: {sorted(unknown)}")
    if item["stream_url"] and not item["stream_url"].startswith(("http://", "https://")):
        errors.append(f"{sid}: stream_url trebuie să înceapă cu http:// sau https://")
    if item["verification"] == "verified" and not item["stream_url"]:
        errors.append(f"{sid}: un post verificat trebuie să aibă stream_url")

if errors:
    print("\\n".join(errors))
    raise SystemExit(1)

print(f"OK: {len(seen)} posturi și {len(category_ids)} categorii.")
