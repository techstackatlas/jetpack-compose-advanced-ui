#!/usr/bin/env python3
"""The catalog: one source of truth for the samples, their screenshots, the READMEs and the course app.

Every category is a folder in components/ with Kotlin files and a catalog.toml that names the sample functions.
A category's previews.json can describe designs as live previews for the course app ("component/variant": a tree of
nodes the app draws with Flutter widgets); those designs ship without pictures, which keeps the app small.
Android Studio tour pages are in guide/*.toml, starter projects in projects/*/project.toml.

  python3 tool/catalog.py gen              # check everything; write the Kotlin sample list and every README
  python3 tool/catalog.py shots            # render every sample on a connected device (light and dark)
  python3 tool/catalog.py export DIR       # catalog.json + webp pictures for the course app (DIR/catalog.json)

Needs only Python 3.11+ (tomllib) and, for export, Pillow.
"""
from __future__ import annotations

import json
import re
import shutil
import subprocess
import sys
import tomllib
from dataclasses import dataclass, field
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
REPO = tomllib.loads((ROOT / "repo.toml").read_text())
COMPONENTS = ROOT / "components"
GUIDE = ROOT / "guide"
PROJECTS = ROOT / "projects"
APP_PACKAGE = "com.techstackatlas.composeui"
REGISTRY = ROOT / "app/src/main/java" / APP_PACKAGE.replace(".", "/") / "catalog/GeneratedSamples.kt"
README_START, README_END = "<!-- catalog:start -->", "<!-- catalog:end -->"


class CatalogError(Exception):
    pass


@dataclass
class Variant:
    id: str
    title: str
    function: str
    note: str
    code: str = ""
    lines: tuple[int, int] = (0, 0)
    window: bool = False  # the sample opens its own window (dialog, bottom sheet): the shot is of that window
    preview: dict | None = None  # the design as a live preview for the course app (previews.json)


@dataclass
class Component:
    id: str
    title: str
    summary: str
    purpose: str
    when: list[str]
    avoid: list[str]
    docs: str
    file: str
    variants: list[Variant]


@dataclass
class Category:
    id: str
    title: str
    icon: str
    order: int
    summary: str
    folder: Path
    components: list[Component] = field(default_factory=list)
    package: str = ""


# ---------- reading ----------

def _strings(v, where: str) -> list[str]:
    if not isinstance(v, list) or not all(isinstance(x, str) and x.strip() for x in v):
        raise CatalogError(f"{where}: expected a list of sentences")
    return v


def _need(d: dict, key: str, where: str) -> str:
    v = d.get(key)
    if not isinstance(v, str) or not v.strip():
        raise CatalogError(f"{where}: '{key}' is missing")
    return v.strip()


def extract_function(source: str, name: str, where: str) -> tuple[str, tuple[int, int]]:
    """The function [name] with the imports it uses, and its 1-based line range (annotations included)."""
    lines = source.splitlines()
    start = next((i for i, l in enumerate(lines) if re.match(rf"\s*(private |internal )?fun {re.escape(name)}\(", l)), None)
    if start is None:
        raise CatalogError(f"{where}: function {name}() not found")
    top = start
    while top > 0 and lines[top - 1].strip().startswith("@"):
        top -= 1
    depth, end, seen = 0, None, False
    for i in range(start, len(lines)):
        code = re.sub(r'"(?:\\.|[^"\\])*"', '""', lines[i].split("//")[0])
        for ch in code:
            if ch == "{":
                depth, seen = depth + 1, True
            elif ch == "}":
                depth -= 1
        if seen and depth == 0:
            end = i
            break
    if end is None:
        raise CatalogError(f"{where}: can't find the end of {name}()")
    body = [l for l in lines[top:end + 1] if not l.strip().startswith("@Preview")]
    text = "\n".join(body)
    used = []
    for l in lines:
        m = re.match(r"import ([\w.]+)\.(\w+)$", l.strip())
        if m and re.search(rf"\b{m.group(2)}\b", text):
            used.append(l.strip())
    snippet = ("\n".join(used) + "\n\n" if used else "") + text
    return snippet, (top + 1, end + 1)


# The node types the course apps can draw (presentation/preview/preview_registry.dart there). The apps' tests check
# every setting and icon; this catches a mistyped type early.
PREVIEW_TYPES = {
    "column", "row", "box", "spacer", "divider", "grid", "text", "icon", "image", "button", "icon_button", "fab",
    "segmented", "text_field", "search_bar", "dropdown", "checkbox", "switch", "radio_group", "slider",
    "range_slider", "chip", "card", "list_item", "scaffold", "top_app_bar", "navigation_bar", "navigation_rail",
    "navigation_drawer", "tabs", "dialog", "snackbar", "progress", "badge", "date_picker", "time_picker",
}


def check_preview(node, where: str) -> None:
    if not isinstance(node, dict) or not isinstance(node.get("type"), str):
        raise CatalogError(f"{where}: a preview node needs a 'type'")
    if node["type"] not in PREVIEW_TYPES:
        raise CatalogError(f"{where}: unknown preview type '{node['type']}'")
    for key, value in node.items():
        if key == "children":
            if not isinstance(value, list):
                raise CatalogError(f"{where}: 'children' must be a list")
            for i, child in enumerate(value):
                check_preview(child, f"{where} › {node['type']}[{i}]")
        elif isinstance(value, dict) and "type" in value:
            check_preview(value, f"{where} › {key}")


def read_previews(folder: Path, where: str) -> dict[str, dict]:
    path = folder / "previews.json"
    if not path.exists():
        return {}
    try:
        data = json.loads(path.read_text())
    except json.JSONDecodeError as e:
        raise CatalogError(f"{where}: previews.json is not valid JSON ({e})") from e
    for key, node in data.items():
        check_preview(node, f"{where} › previews.json › {key}")
    return data


def read_categories() -> list[Category]:
    cats: list[Category] = []
    seen_fns: set[str] = set()
    for toml_path in sorted(COMPONENTS.glob("*/catalog.toml")):
        where = str(toml_path.relative_to(ROOT))
        d = tomllib.loads(toml_path.read_text())
        cat = Category(
            id=_need(d, "id", where), title=_need(d, "title", where), icon=_need(d, "icon", where),
            order=int(d.get("order", 100)), summary=_need(d, "summary", where), folder=toml_path.parent,
        )
        if cat.id != toml_path.parent.name:
            raise CatalogError(f"{where}: id '{cat.id}' must equal the folder name")
        ids: set[str] = set()
        previews = read_previews(cat.folder, where)
        used_previews: set[str] = set()
        for c in d.get("components", []):
            cw = f"{where} › {c.get('id')}"
            src_file = cat.folder / _need(c, "file", cw)
            if not src_file.exists():
                raise CatalogError(f"{cw}: file {src_file.name} not found")
            source = src_file.read_text()
            pkg = re.search(r"^package ([\w.]+)", source, re.M)
            if not pkg:
                raise CatalogError(f"{cw}: {src_file.name} has no package")
            cat.package = pkg.group(1)
            variants = []
            for v in c.get("variants", []):
                vw = f"{cw} › {v.get('id')}"
                fn = _need(v, "function", vw)
                if fn in seen_fns:
                    raise CatalogError(f"{vw}: {fn} is used twice")
                seen_fns.add(fn)
                code, rng = extract_function(source, fn, vw)
                variant = Variant(_need(v, "id", vw), _need(v, "title", vw), fn, _need(v, "note", vw), code, rng, bool(v.get("window", False)))
                key = f"{c.get('id')}/{variant.id}"
                if key in previews:
                    variant.preview = previews[key]
                    used_previews.add(key)
                variants.append(variant)
            comp = Component(
                id=_need(c, "id", cw), title=_need(c, "title", cw), summary=_need(c, "summary", cw),
                purpose=_need(c, "purpose", cw), when=_strings(c.get("when"), f"{cw} › when"),
                avoid=_strings(c.get("avoid", []), f"{cw} › avoid") if c.get("avoid") else [],
                docs=_need(c, "docs", cw), file=src_file.name, variants=variants,
            )
            if not variants:
                raise CatalogError(f"{cw}: no variants")
            if comp.id in ids:
                raise CatalogError(f"{cw}: duplicate id")
            ids.add(comp.id)
            cat.components.append(comp)
        if unknown := sorted(set(previews) - used_previews):
            raise CatalogError(f"{where}: previews.json names designs that don't exist: {', '.join(unknown)}")
        cats.append(cat)
    if not cats:
        raise CatalogError("no categories in components/")
    return sorted(cats, key=lambda c: (c.order, c.title))


def read_guide() -> list[dict]:
    pages = []
    for p in sorted(GUIDE.glob("*.toml")):
        d = tomllib.loads(p.read_text())
        where = str(p.relative_to(ROOT))
        page = {
            "id": p.stem, "title": _need(d, "title", where), "icon": _need(d, "icon", where),
            "order": int(d.get("order", 100)), "summary": _need(d, "summary", where), "items": [],
        }
        for it in d.get("items", []):
            iw = f"{where} › {it.get('id')}"
            item = {
                "id": _need(it, "id", iw), "title": _need(it, "title", iw), "what": _need(it, "what", iw),
                "when": _strings(it.get("when"), f"{iw} › when"), "how": _strings(it.get("how"), f"{iw} › how"),
            }
            for k in ("shortcut", "shortcut_mac", "image", "docs"):
                if it.get(k):
                    item[k] = it[k]
            if "image" in item and not (GUIDE / item["image"]).exists():
                raise CatalogError(f"{iw}: picture {item['image']} not found in guide/")
            page["items"].append(item)
        pages.append(page)
    return sorted(pages, key=lambda g: (g["order"], g["title"]))


def read_projects() -> list[dict]:
    out = []
    for p in sorted(PROJECTS.glob("*/project.toml")):
        d = tomllib.loads(p.read_text())
        where = str(p.relative_to(ROOT))
        proj = {
            "id": p.parent.name, "title": _need(d, "title", where), "icon": _need(d, "icon", where),
            "order": int(d.get("order", 100)), "level": _need(d, "level", where), "summary": _need(d, "summary", where),
            "learn": _strings(d.get("learn"), f"{where} › learn"), "uses": _strings(d.get("uses"), f"{where} › uses"),
            "steps": _strings(d.get("steps"), f"{where} › steps"), "path": f"projects/{p.parent.name}",
        }
        fn, file = _need(d, "function", where), p.parent / _need(d, "file", where)
        if not file.exists():
            raise CatalogError(f"{where}: file {file.name} not found")
        source = file.read_text()
        pkg = re.search(r"^package ([\w.]+)", source, re.M)
        if not pkg:
            raise CatalogError(f"{where}: {file.name} has no package")
        extract_function(source, fn, where)  # checks the entry point exists
        # A project shows its whole file: several composables and their state, like a real screen.
        body = [ln for ln in source.splitlines() if not ln.startswith("package ") and not ln.strip().startswith("@Preview")]
        code = "\n".join(body).strip() + "\n"
        proj.update({"function": fn, "file": file.name, "package": pkg.group(1), "code": code,
                     "lines": (1, len(source.splitlines()))})
        out.append(proj)
    return sorted(out, key=lambda x: (x["order"], x["title"]))


# ---------- writing ----------

def sample_id(cat: Category, comp: Component, v: Variant) -> str:
    return f"{cat.id}/{comp.id}/{v.id}"


def shot_name(comp: Component, v: Variant, dark: bool = False) -> str:
    return f"{comp.id}-{v.id}{'-dark' if dark else ''}.png"


def write_registry(cats: list[Category], projects: list[dict]) -> None:
    imports = sorted({f"import {c.package}.{v.function}" for c in cats for comp in c.components for v in comp.variants}
                     | {f"import {p['package']}.{p['function']}" for p in projects})
    rows = []
    for c in cats:
        for comp in c.components:
            for v in comp.variants:
                title = f"{comp.title}: {v.title}".replace('"', '\\"')
                rows.append(f'    Sample("{sample_id(c, comp, v)}", "{c.title}", "{title}") {{ {v.function}() }}' + (".inWindow()" if v.window else "") + ',')
    for p in projects:
        title = p["title"].replace('"', '\\"')
        rows.append(f'    Sample("projects/{p["id"]}", "Projects", "{title}") {{ {p["function"]}() }}.asScreen(),')
    REGISTRY.write_text(
        "// Generated by tool/catalog.py from components/*/catalog.toml. Don't edit: run `python3 tool/catalog.py gen`.\n"
        f"package {APP_PACKAGE}.catalog\n\n" + "\n".join(imports) + "\n\n"
        "/** Every sample, in catalog order. */\n"
        "val generatedSamples: List<Sample> = listOf(\n" + "\n".join(rows) + "\n)\n"
    )


def blob(path: str, lines: tuple[int, int] | None = None) -> str:
    url = f"{REPO['url']}/blob/{REPO['branch']}/{path}"
    return f"{url}#L{lines[0]}-L{lines[1]}" if lines else url


def write_category_readme(cat: Category) -> None:
    out = [f"# {cat.title} in Jetpack Compose", "", cat.summary, ""]
    for comp in cat.components:
        out += [f"## {comp.title}", "", f"**{comp.summary}.** {comp.purpose}", "", "**When to use**", ""]
        out += [f"- {w}" for w in comp.when]
        if comp.avoid:
            out += ["", "**Avoid**", ""] + [f"- {a}" for a in comp.avoid]
        out += ["", "| Variant | Light | Dark | Code |", "|---|---|---|---|"]
        for v in comp.variants:
            light, dark = shot_name(comp, v), shot_name(comp, v, True)
            has = (cat.folder / "screenshots" / light).exists()
            img = (lambda n: f'<img src="screenshots/{n}" width="240" alt="{comp.title}, {v.title}">') if has else (lambda n: "—")
            out.append(f"| **{v.title}**<br>{v.note} | {img(light)} | {img(dark)} | [`{v.function}`]({comp.file}#L{v.lines[0]}-L{v.lines[1]}) |")
        out += ["", f"Official guide: [{comp.title}]({comp.docs})", ""]
    out += [f"Learn it step by step in **[{REPO['app_name']}]({REPO['play_url']})**.", ""]
    (cat.folder / "README.md").write_text("\n".join(out))


def write_root_readme(cats: list[Category], guide: list[dict], projects: list[dict]) -> None:
    path = ROOT / "README.md"
    text = path.read_text()
    if README_START not in text or README_END not in text:
        raise CatalogError("README.md: catalog markers missing")
    rows = ["| Category | Components | Samples |", "|---|---|---|"]
    for c in cats:
        names = ", ".join(comp.title for comp in c.components)
        count = sum(len(comp.variants) for comp in c.components)
        rows.append(f"| [{c.title}](components/{c.id}) | {names} | {count} |")
    if guide:
        rows += ["", "**Android Studio guide:** " + " · ".join(f"[{g['title']}](guide/{g['id']}.toml)" for g in guide)]
    if projects:
        rows += ["", "**Projects:** " + " · ".join(f"[{p['title']}]({p['path']})" for p in projects)]
    block = README_START + "\n" + "\n".join(rows) + "\n" + README_END
    text = re.sub(re.escape(README_START) + ".*?" + re.escape(README_END), lambda _: block, text, flags=re.S)
    path.write_text(text)


def gen() -> tuple[list[Category], list[dict], list[dict]]:
    cats, guide, projects = read_categories(), read_guide(), read_projects()
    write_registry(cats, projects)
    for c in cats:
        write_category_readme(c)
    write_root_readme(cats, guide, projects)
    n = sum(len(comp.variants) for c in cats for comp in c.components)
    live = sum(1 for c in cats for comp in c.components for v in comp.variants if v.preview)
    print(f"✓ {len(cats)} categories, {sum(len(c.components) for c in cats)} components, {n} samples ({live} live), "
          f"{len(guide)} guide pages, {len(projects)} projects")
    return cats, guide, projects


# ---------- screenshots ----------

def trim_scrim(src: Path, dest: Path) -> None:
    """A window shot (dialog, bottom sheet): drop the plain scrim above it, and make the black outside its rounded
    corners transparent, so the picture is just the window."""
    from PIL import Image, ImageChops, ImageDraw

    im = Image.open(src).convert("RGB")
    plain = Image.new("RGB", im.size, im.getpixel((0, 0)))
    box = ImageChops.difference(im, plain).point(lambda x: 255 if x > 6 else 0).getbbox()
    if box and (box[1] > 0 or box[3] < im.height):
        im = im.crop((0, box[1], im.width, min(im.height, box[3] + 24)))
    im = im.convert("RGBA")
    for corner in ((0, 0), (im.width - 1, 0), (0, im.height - 1), (im.width - 1, im.height - 1)):
        if sum(im.getpixel(corner)[:3]) < 30:
            ImageDraw.floodfill(im, corner, (0, 0, 0, 0), thresh=40)
    im.save(dest)


def shots() -> None:
    cats, _, projects = gen()
    run = lambda *a: subprocess.run(a, cwd=ROOT, check=True)
    run("./gradlew", "-q", ":app:assembleDebug", ":app:assembleDebugAndroidTest")
    apks = ROOT / "app/build/outputs/apk"
    run("adb", "install", "-r", "-t", str(apks / "debug/app-debug.apk"))
    run("adb", "install", "-r", "-t", str(apks / "androidTest/debug/app-debug-androidTest.apk"))
    device_dir = f"/sdcard/Android/data/{APP_PACKAGE}/files/shots"
    subprocess.run(["adb", "shell", "rm", "-rf", device_dir], check=False)
    res = subprocess.run(["adb", "shell", "am", "instrument", "-w",
                          f"{APP_PACKAGE}.test/androidx.test.runner.AndroidJUnitRunner"], capture_output=True, text=True)
    print(res.stdout[-600:])
    if "FAILURES" in res.stdout or "OK (" not in res.stdout:
        raise CatalogError("rendering the samples failed (see above)")
    tmp = ROOT / "build/shots"
    shutil.rmtree(tmp, ignore_errors=True)
    tmp.parent.mkdir(exist_ok=True)
    run("adb", "pull", device_dir, str(tmp))
    count = 0
    for c in cats:
        dest = c.folder / "screenshots"
        shutil.rmtree(dest, ignore_errors=True)
        dest.mkdir()
        for comp in c.components:
            for v in comp.variants:
                for dark in (False, True):
                    src = tmp / (sample_id(c, comp, v).replace("/", "__") + ("-dark" if dark else "") + ".png")
                    if not src.exists():
                        raise CatalogError(f"no screenshot for {sample_id(c, comp, v)}")
                    if v.window:
                        trim_scrim(src, dest / shot_name(comp, v, dark))
                    else:
                        shutil.copy(src, dest / shot_name(comp, v, dark))
                    count += 1
    for p in projects:
        for dark in (False, True):
            src = tmp / (f"projects__{p['id']}" + ("-dark" if dark else "") + ".png")
            if not src.exists():
                raise CatalogError(f"no screenshot for project {p['id']}")
            shutil.copy(src, PROJECTS / p["id"] / ("screenshot-dark.png" if dark else "screenshot.png"))
            count += 1
    gen()
    print(f"✓ {count} screenshots")


# ---------- export for the course app ----------

def export(out_dir: str) -> None:
    from PIL import Image

    cats, guide, projects = gen()
    out = Path(out_dir)
    img_dir = out / "img"
    shutil.rmtree(img_dir, ignore_errors=True)
    img_dir.mkdir(parents=True)

    def picture(src: Path, name: str, width: int = 720) -> str:
        im = Image.open(src)
        if im.width > width:
            im = im.resize((width, round(im.height * width / im.width)), Image.LANCZOS)
        im.save(img_dir / name, "WEBP", quality=88, method=6)
        return f"img/{name}"

    data_cats = []
    for c in cats:
        comps = []
        for comp in c.components:
            variants = []
            for v in comp.variants:
                light = c.folder / "screenshots" / shot_name(comp, v)
                dark = c.folder / "screenshots" / shot_name(comp, v, True)
                if not light.exists() or not dark.exists():
                    raise CatalogError(f"{sample_id(c, comp, v)}: run `catalog.py shots` first")
                base = sample_id(c, comp, v).replace("/", "__")
                # A design the app draws live needs no pictures.
                look = {"preview": v.preview} if v.preview else {
                    "image": picture(light, base + ".webp"), "imageDark": picture(dark, base + "-dark.webp"),
                }
                variants.append({
                    "id": v.id, "title": v.title, "note": v.note, "function": v.function, "code": v.code,
                    **look, "source": blob(f"components/{c.id}/{comp.file}", v.lines),
                })
            comps.append({
                "id": comp.id, "title": comp.title, "summary": comp.summary, "purpose": comp.purpose,
                "when": comp.when, "avoid": comp.avoid, "docs": comp.docs, "variants": variants,
                "source": blob(f"components/{c.id}"),
            })
        data_cats.append({"id": c.id, "title": c.title, "icon": c.icon, "summary": c.summary, "components": comps})
    for g in guide:
        for it in g["items"]:
            if "image" in it:
                it["image"] = picture(GUIDE / it["image"], f"guide__{g['id']}__{it['id']}.webp", 1080)
    data_projects = []
    for p in projects:
        folder = PROJECTS / p["id"]
        if not (folder / "screenshot.png").exists() or not (folder / "screenshot-dark.png").exists():
            raise CatalogError(f"project {p['id']}: run `catalog.py shots` first")
        data_projects.append({
            **{k: p[k] for k in ("id", "title", "icon", "level", "summary", "learn", "uses", "steps", "function", "code")},
            "image": picture(folder / "screenshot.png", f"project__{p['id']}.webp"),
            "imageDark": picture(folder / "screenshot-dark.png", f"project__{p['id']}-dark.webp"),
            "source": blob(f"{p['path']}/{p['file']}", p["lines"]),
        })
    catalog = {
        "schema": 1,
        "repo": {"name": REPO["name"], "url": REPO["url"], "public": bool(REPO.get("public", False))},
        "guide": guide, "categories": data_cats, "projects": data_projects,
    }
    (out / "catalog.json").write_text(json.dumps(catalog, ensure_ascii=False, indent=1))
    size = sum(f.stat().st_size for f in out.rglob("*") if f.is_file())
    print(f"✓ exported to {out} ({size / 1024:.0f} KB)")


if __name__ == "__main__":
    try:
        cmd = sys.argv[1] if len(sys.argv) > 1 else "gen"
        if cmd == "gen":
            gen()
        elif cmd == "shots":
            shots()
        elif cmd == "export" and len(sys.argv) == 3:
            export(sys.argv[2])
        else:
            sys.exit(__doc__)
    except CatalogError as e:
        sys.exit(f"✗ {e}")
