#!/usr/bin/env python3
"""
Extract all original Clone 3D assets from analysis/recovered/ into web-port/assets/,
decode the 6 XOR-100 PNG images (verifying PNG chunks + zlib IDAT), and composite
the 240x320 cover.png (or.png + or_f.png) for the Game Portal.
"""
import json
import pathlib
import shutil
import struct
import zlib

ROOT = pathlib.Path(__file__).resolve().parent.parent
RECOVERED = ROOT / "analysis" / "recovered"
ASSETS = ROOT / "web-port" / "assets"

XOR_PNGS = {"or.png", "or_f.png", "lz.png", "nl.png", "b.png", "ccu.png"}

COPY_FILES = [
    "fnt.png", "cf.png", "icons/ico.png",
    "oi.png", "cu.png", "ccc.png",
    "tm.png", "he.png", "hh.png", "ab.png", "tg.png", "se.png",
    "u0.png",
    "1.wav", "2.wav", "3.wav", "4.wav", "5.wav",
    "mm.mid", "mm0.mid", "mm1.mid", "mm2.mid",
]


def xor_decrypt(data: bytes, key: int = 100) -> bytes:
    out = bytearray(len(data))
    for i, b in enumerate(data):
        out[i] = b ^ key
        key = (key + 1) & 0xFF
    return bytes(out)


def verify_png_bytes(data: bytes, name: str) -> tuple[int, int, int, bytes, bytes, bytes]:
    if not data.startswith(b"\x89PNG\r\n\x1a\n"):
        raise ValueError(f"{name}: invalid PNG signature")
    pos = 8
    w = h = color_type = bit_depth = 0
    plte = b""
    trns = b""
    idat_parts = []
    while pos < len(data):
        length = struct.unpack(">I", data[pos:pos + 4])[0]
        ctype = data[pos + 4:pos + 8]
        cdata = data[pos + 8:pos + 8 + length]
        crc_actual = struct.unpack(">I", data[pos + 8 + length:pos + 12 + length])[0]
        crc_expected = zlib.crc32(ctype + cdata) & 0xFFFFFFFF
        if crc_actual != crc_expected:
            raise ValueError(f"{name}: CRC mismatch in {ctype!r}")
        if ctype == b"IHDR":
            w, h, bit_depth, color_type = struct.unpack(">IIBB", cdata[:10])
        elif ctype == b"PLTE":
            plte = cdata
        elif ctype == b"tRNS":
            trns = cdata
        elif ctype == b"IDAT":
            idat_parts.append(cdata)
        elif ctype == b"IEND":
            break
        pos += 12 + length
    raw = zlib.decompress(b"".join(idat_parts))
    return w, h, color_type, bit_depth, plte, trns, raw


def unfilter_png_rgba(data: bytes, name: str) -> tuple[int, int, list[bytearray]]:
    w, h, color_type, bit_depth, plte, trns, raw = verify_png_bytes(data, name)
    if bit_depth != 8:
        raise ValueError(f"{name}: unsupported bit depth {bit_depth}")
    bpp = {0: 1, 2: 3, 3: 1, 4: 2, 6: 4}[color_type]
    stride = w * bpp
    rows = []
    prev = bytearray(stride)
    pos = 0
    for _ in range(h):
        ftype = raw[pos]
        pos += 1
        scan = bytearray(raw[pos:pos + stride])
        pos += stride
        for i in range(stride):
            a = scan[i - bpp] if i >= bpp else 0
            b = prev[i]
            c = prev[i - bpp] if i >= bpp else 0
            if ftype == 1:
                scan[i] = (scan[i] + a) & 0xFF
            elif ftype == 2:
                scan[i] = (scan[i] + b) & 0xFF
            elif ftype == 3:
                scan[i] = (scan[i] + ((a + b) >> 1)) & 0xFF
            elif ftype == 4:
                p = a + b - c
                pa, pb, pc = abs(p - a), abs(p - b), abs(p - c)
                pr = a if (pa <= pb and pa <= pc) else (b if pb <= pc else c)
                scan[i] = (scan[i] + pr) & 0xFF
        prev = scan
        rgba = bytearray(w * 4)
        for x in range(w):
            if color_type == 3:
                idx = scan[x]
                rgba[x * 4] = plte[idx * 3]
                rgba[x * 4 + 1] = plte[idx * 3 + 1]
                rgba[x * 4 + 2] = plte[idx * 3 + 2]
                rgba[x * 4 + 3] = trns[idx] if idx < len(trns) else 255
            elif color_type == 2:
                rgba[x * 4] = scan[x * 3]
                rgba[x * 4 + 1] = scan[x * 3 + 1]
                rgba[x * 4 + 2] = scan[x * 3 + 2]
                rgba[x * 4 + 3] = 255
            elif color_type == 6:
                rgba[x * 4:x * 4 + 4] = scan[x * 4:x * 4 + 4]
            else:
                v = scan[x * bpp]
                rgba[x * 4:x * 4 + 4] = bytes((v, v, v, scan[x * 2 + 1] if color_type == 4 else 255))
        rows.append(rgba)
    return w, h, rows


def encode_png_rgba(w: int, h: int, rows: list[bytearray]) -> bytes:
    def chunk(ctype: bytes, data: bytes) -> bytes:
        return struct.pack(">I", len(data)) + ctype + data + struct.pack(">I", zlib.crc32(ctype + data) & 0xFFFFFFFF)
    ihdr = struct.pack(">IIBBBBB", w, h, 8, 6, 0, 0, 0)
    raw = b"".join(b"\x00" + bytes(r) for r in rows)
    idat = zlib.compress(raw, 9)
    return b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", ihdr) + chunk(b"IDAT", idat) + chunk(b"IEND", b"")


def main() -> None:
    if not RECOVERED.exists():
        raise SystemExit(f"Missing recovered dir: {RECOVERED}")
    ASSETS.mkdir(parents=True, exist_ok=True)

    copied = 0
    for rel in COPY_FILES:
        src = RECOVERED / rel
        if not src.exists():
            raise FileNotFoundError(f"Missing recovered asset: {src}")
        dst = ASSETS / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(src, dst)
        copied += 1

    # Level packs (1..12), scripts (1..12), FP weapons (1..7, 9..11), units (1..4), walls (1..56), props (0..58)
    patterns = [
        *[f"lvl{i}.png" for i in range(1, 13)],
        *[f"s{i}.png" for i in range(1, 13)],
        *[f"fp{i}.png" for i in range(1, 12) if i != 8],
        *[f"un{i}.png" for i in range(1, 5)],
        *[f"w/w{i}.png" for i in range(1, 57)],
        *[f"o/o{i}.png" for i in range(0, 59)],
    ]
    for rel in patterns:
        src = RECOVERED / rel
        if not src.exists():
            raise FileNotFoundError(f"Missing recovered asset: {src}")
        dst = ASSETS / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(src, dst)
        copied += 1

    # Verify fnt.png and ico.png
    verify_png_bytes((ASSETS / "fnt.png").read_bytes(), "fnt.png")
    verify_png_bytes((ASSETS / "icons" / "ico.png").read_bytes(), "icons/ico.png")

    # Decode XOR-100 PNGs
    decoded_imgs = {}
    for name in sorted(XOR_PNGS):
        raw = (RECOVERED / name).read_bytes()
        png_bytes = xor_decrypt(raw, 100)
        w, h, *_ = verify_png_bytes(png_bytes, name)
        (ASSETS / name).write_bytes(png_bytes)
        decoded_imgs[name] = (w, h, png_bytes)

    # Composite cover.png (240x320) from or.png + or_f.png (r.java:971, 982)
    bw, bh, base_rows = unfilter_png_rgba(decoded_imgs["or.png"][2], "or.png")
    fw, fh, fg_rows = unfilter_png_rgba(decoded_imgs["or_f.png"][2], "or_f.png")
    ox = (bw - fw) >> 1
    oy = bh - (fh + 5)
    for y in range(fh):
        dy = oy + y
        if 0 <= dy < bh:
            src_row = fg_rows[y]
            dst_row = base_rows[dy]
            for x in range(fw):
                dx = ox + x
                if 0 <= dx < bw:
                    sa = src_row[x * 4 + 3]
                    if sa > 0:
                        if sa == 255:
                            dst_row[dx * 4:dx * 4 + 4] = src_row[x * 4:x * 4 + 4]
                        else:
                            inv = 255 - sa
                            dst_row[dx * 4] = (src_row[x * 4] * sa + dst_row[dx * 4] * inv) // 255
                            dst_row[dx * 4 + 1] = (src_row[x * 4 + 1] * sa + dst_row[dx * 4 + 1] * inv) // 255
                            dst_row[dx * 4 + 2] = (src_row[x * 4 + 2] * sa + dst_row[dx * 4 + 2] * inv) // 255
                            dst_row[dx * 4 + 3] = 255
    cover_bytes = encode_png_rgba(bw, bh, base_rows)
    verify_png_bytes(cover_bytes, "cover.png")
    (ASSETS / "cover.png").write_bytes(cover_bytes)

    print(f"[OK] Extracted {copied} raw assets, decoded {len(XOR_PNGS)} XOR-100 PNGs, generated cover.png ({bw}x{bh})")


if __name__ == "__main__":
    main()
