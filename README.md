# Clone 3D (`клон 3D`) — Standalone Clone

- **Vendor**: NET Lizard (v1.0)
- **Resolution**: `240×320` (MIDP 1.0 / CLDC 1.0)
- **Genre**: First-Person 3D Portal-Sector Shooter · J2ME Port

- 1:1 J2ME `240×320` software 3D portal-sector rasterizer (`l.java`, `j.java`, `g.java`, `f.java`), `BIP` textures (`w/w1..56.png`), RLE first-person weapons (`fp1..11.png`), 3D props (`o/o0..58.png`), and animated 3D unit models (`un1..4.png`)
- Original bitmap font (`fnt.png` + `cf.png`) with Vietnamese NFD diacritics, English, and original Russian UI/cutscenes (`tm.png`, `he.png`, `hh.png`, `ab.png`, `tg.png`)
- Full 11-level Campaign + Ending (`lvl1..12.png`, `s1..12.png` cutscene VM), 7 weapons, pilotable Mech, remote-controlled security turrets, friendly clone squad commands (`*`), and in-game Space Invaders terminal mini-game (`b.java`)
- Authentic `1..5.wav` SFX & `mm/mm0..2.mid` BGM via Web Audio API + local high scores
- Online 2–4P Co-op Campaign & PvP Deathmatch Multiplayer (`?mp=C3xxxx`, `/api/mp`, MQTT-WSS, ntfy HTTPS, BroadcastChannel)

## Project Layout

- `original/` — Original untouched J2ME `.jar`
- `analysis/` — Decompiled Java sources (Vineflower + CFR), `javap` bytecode dumps, and `CLASS-RESPONSIBILITIES.md`
- `web-port/` — HTML5 Canvas + ES Modules web port & Node unit tests
- `api/mp.mjs` — Same-origin multiplayer relay (`/api/mp`) for Vercel & Discord Activity
- `tools/extract-assets.py` — Extracts and decodes XOR-100 PNGs and raw packs into `web-port/assets/`
- `tools/build-dist.py` — Packages `web-port/` to `dist/` with cache-busting `?v=<timestamp>`
- `tools/verify-port-parity.py` — Runs syntax, unit tests, and decompilation parity checks

## Run, Test & Deploy

```bash
# Run unit tests
npm test

# Run parity checks
npm run verify

# Build dist/ and preview locally
npm run build
npm start
```
