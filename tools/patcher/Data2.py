import json, sys, pathlib
r = pathlib.Path(sys.argv[1])
def dump(p, d): p.write_text(json.dumps(d, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
n = 0
for p in sorted((r/"data/extragenerators/loot_tables/blocks").glob("*.json")):
    t = p.read_text(encoding="utf-8")
    if "storedPower" in t:
        p.write_text(t.replace("storedPower", "storedEnergy"), encoding="utf-8"); n += 1
print("loot tables", n)
# deepslate can be mined with any pickaxe
dump(r/"data/minecraft/tags/blocks/needs_stone_tool.json", {"replace": False, "values": []})
m = json.loads((r/"fabric.mod.json").read_text()); m["version"] = "1.2.1-BETA+1.20.1-fix4"; dump(r/"fabric.mod.json", m)
