import json, sys

with open(sys.argv[1]) as f:
	elements = json.load(f)["elements"]

boxes = []
for e in elements:
	a, b = e["from"], e["to"]
	flat = any(x == y for x, y in zip(a, b))
	rotated = e.get("rotation", {}).get("angle", 0) != 0
	if not flat and not rotated:  # skips fire planes and tilted parts
		boxes.append(f"    Block.box({', '.join(map(str, a + b))})")

print("Shapes.or(\n" + ",\n".join(boxes) + "\n);")
