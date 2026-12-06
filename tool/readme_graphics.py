#!/usr/bin/env python3
"""Draws docs/showcase.png and docs/projects.png for the README from the real screenshots (run after `catalog.py shots`).

    python3 tool/readme_graphics.py
"""
from pathlib import Path

from PIL import Image, ImageDraw, ImageFilter

ROOT = Path(__file__).resolve().parent.parent
DOCS = ROOT / "docs"
NIGHT, BRAND = (0x0B, 0x1A, 0x40), (0x2F, 0x66, 0xE0)
SURFACE = {False: (250, 248, 255), True: (19, 19, 24)}

SHOWCASE = [
    "buttons/button-filled", "navigation/navigation-bar-badges", "selection/slider-range",
    "cards/media-card-media", "dialogs/alert-dialog-icon", "text-fields/text-field-icons",
    "custom-ui/canvas-donut", "lists/list-item-two-line", "chips/chip-filter",
    "feedback/empty-error-state-error", "navigation/tabs-primary", "custom-ui/canvas-bars",
]
PROJECTS = [("sign-in", False), ("settings", True), ("shop", False)]


def gradient(w: int, h: int) -> Image.Image:
    g = Image.new("RGB", (w, h))
    px = g.load()
    for y in range(h):
        for x in range(w):
            t = x / w * 0.6 + y / h * 0.4
            px[x, y] = tuple(int(NIGHT[i] + (BRAND[i] - NIGHT[i]) * t) for i in range(3))
    return g.convert("RGBA")


def rounded(im: Image.Image, r: int) -> Image.Image:
    mask = Image.new("L", im.size, 0)
    ImageDraw.Draw(mask).rounded_rectangle((0, 0, im.width - 1, im.height - 1), r, fill=255)
    out = Image.new("RGBA", im.size)
    out.paste(im, (0, 0), mask)
    return out


def with_shadow(bg: Image.Image, im: Image.Image, xy: tuple[int, int], r: int = 28) -> None:
    sh = Image.new("RGBA", (im.width + 80, im.height + 80), (0, 0, 0, 0))
    ImageDraw.Draw(sh).rounded_rectangle((40, 52, 40 + im.width, 52 + im.height), r, fill=(5, 12, 40, 110))
    bg.alpha_composite(sh.filter(ImageFilter.GaussianBlur(18)), (xy[0] - 40, xy[1] - 40))
    bg.alpha_composite(im, xy)


def shot(path: Path, dark: bool, width: int) -> Image.Image:
    """A screenshot on its theme's surface (window shots have transparent corners), scaled to [width]."""
    im = Image.open(path).convert("RGBA")
    flat = Image.new("RGBA", im.size, SURFACE[dark] + (255,))
    flat.alpha_composite(im)
    return flat.resize((width, round(im.height * width / im.width)), Image.LANCZOS)


def showcase() -> None:
    w, h, colw, gap = 1600, 900, 440, 40
    bg = gradient(w, h)
    x0 = (w - 3 * colw - 2 * gap) // 2
    cols: list[list[Image.Image]] = [[], [], []]
    for i, name in enumerate(SHOWCASE):
        cat, file = name.split("/")
        dark = i % 2 == 1
        cols[i % 3].append(rounded(shot(ROOT / "components" / cat / "screenshots" / f"{file}{'-dark' if dark else ''}.png", dark, colw), 24))
    for c, items in enumerate(cols):
        y = 60 - c * 70
        for im in items:
            with_shadow(bg, im, (x0 + c * (colw + gap), y))
            y += im.height + 34
    bg.convert("RGB").save(DOCS / "showcase.png", optimize=True)


def projects() -> None:
    w, h, sw = 1600, 860, 340
    bg = gradient(w, h)
    for i, (pid, dark) in enumerate(PROJECTS):
        im = shot(ROOT / "projects" / pid / f"screenshot{'-dark' if dark else ''}.png", dark, sw)
        frame = Image.new("RGBA", (sw + 24, im.height + 24), (0, 0, 0, 0))
        ImageDraw.Draw(frame).rounded_rectangle((0, 0, frame.width - 1, frame.height - 1), 48, fill=(17, 20, 28, 255))
        frame.alpha_composite(rounded(im, 38), (12, 12))
        with_shadow(bg, frame, (w // 2 - sw // 2 - 12 + (i - 1) * 480, 50 + (0 if i == 1 else 30)), 48)
    bg.convert("RGB").save(DOCS / "projects.png", optimize=True)


if __name__ == "__main__":
    DOCS.mkdir(exist_ok=True)
    showcase()
    projects()
    print("✓ docs/showcase.png, docs/projects.png")
