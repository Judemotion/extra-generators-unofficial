import json, sys, pathlib
r = pathlib.Path(sys.argv[1])
def load(p): return json.loads((r/p).read_text(encoding="utf-8"))
def dump(p, d):
    (r/p).parent.mkdir(parents=True, exist_ok=True)
    (r/p).write_text(json.dumps(d, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
fix = {40690: 40960, 4069000: 4096000}
for n in ("dragon", "withered"):
    p = f"data/extragenerators/item_generators/{n}.json"
    d = load(p)
    for e in d:
        v = e["fuel"]["energyOutput"]
        if v in fix:
            print("fuel", n, e["ingredient"], v, "->", fix[v]); e["fuel"]["energyOutput"] = fix[v]
    dump(p, d)
count = 0
for f in sorted((r/"data/extragenerators/recipes").glob("*.json")):
    rec = json.loads(f.read_text()); rid = f"extragenerators:{f.stem}"
    keys = rec["key"]
    previous = [k for k in keys.values() if k.get("item", "").startswith("extragenerators:")]
    if "N" in keys: trigger = keys["N"]            # netherite block for the infinite ones
    elif "P" in keys and previous: trigger = keys["P"]  # previous generator
    else: trigger = {"tag": "c:iron_blocks"}
    cond = {"tag": trigger["tag"]} if "tag" in trigger else {"items": [trigger["item"]]}
    dump(f"data/extragenerators/advancements/recipes/{f.stem}.json", {
        "parent": "minecraft:recipes/root",
        "criteria": {
            "has_the_recipe": {"trigger": "minecraft:recipe_unlocked", "conditions": {"recipe": rid}},
            "has_ingredient": {"trigger": "minecraft:inventory_changed", "conditions": {"items": [cond]}}},
        "requirements": [["has_the_recipe", "has_ingredient"]],
        "rewards": {"recipes": [rid]}})
    count += 1
print("advancements", count)
def lang(code, hint, one, three):
    p = f"assets/extragenerators/lang/{code}.json"
    new = {"screen.extragenerators.thermo.hint": hint, "screen.extragenerators.thermo.one_axis": one,
           "screen.extragenerators.thermo.three_axes": three}
    if (r/p).exists():
        t = (r/p).read_text(encoding="utf-8").rstrip()
        assert t.endswith("}")
        extra = ",\n".join(f"  {json.dumps(k)}: {json.dumps(v, ensure_ascii=False)}" for k, v in new.items())
        (r/p).write_text(t[:-1].rstrip() + ",\n\n" + extra + "\n}\n", encoding="utf-8"); load(p)
    else: dump(p, new)
lang("en_us", "Hot and cold face to face", "1 pair of faces: %s E/t", "3 pairs (X, Y, Z): %s E/t")
lang("fr_fr", "Chaud et froid face à face", "1 paire de faces : %s E/t", "3 paires (X, Y, Z) : %s E/t")
lang("ru_ru", "Горячее и холодное напротив", "1 пара граней: %s E/t", "3 пары (X, Y, Z): %s E/t")
m = load("fabric.mod.json"); m["version"] = "1.2.1-BETA+1.20.1-fix1"; dump("fabric.mod.json", m)
