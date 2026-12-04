# Class Responsibilities & Binary Schemas — `clone3d` (`Clone 3D`, NET Lizard 2010)

- **Original JAR**: `original/clone3d_mrfjcnzy.jar` (SHA-256 `92729973a85667997d3bed4ded6595ba9774012a123c274126f62676e6673902`)
- **MIDlet**: `NET_Lizard` (`MIDP-1.0`, `CLDC-1.0`, `240×320` fullscreen `Canvas`)
- **Tick Rate**: `77 ms` (`~13 Hz` simulation tick in `r.java:617-621`)

---

## 1. Complete Class Map (26 Game Classes + Stripped Commercial/Online Wrappers)

| Class | Size | Role | Key Citations |
|---|---:|---|---|
| `NET_Lizard` | 515 B | MIDlet entry point: initializes `o.d` and `r`, starts loop on `startApp()` | `NET_Lizard.java:10-37` |
| `m` | 1,446 B | `Canvas` base (`240×320`), `setFullScreenMode(true)`, alpha-blended rectangle `m.a()` | `m.java:15-75` |
| `r` | 22,302 B | Main thread (`run()` `77ms` loop), key bitmask `ak`, `paint()` HUD & 3D `drawRGB` blit, Bluetooth MP 385B packet sync, audio dispatch | `r.java:136-1578` |
| `v` | 15,981 B | Menu state machine (`v.n = 0..30`), bevel green menu chrome, typewriter cutscenes (`v.c`), squad popup (`v.b`), computer terminal (`n=25..28`), `ccu`/`ccc` muzzle flash (`v.a(g, aj, x, y)`), cheats `#2225`/`#7775`/`#8885` | `v.java:81-1413` |
| `f` | 74,382 B | 3D world state, BIP/level/prop/unit binary loaders (`i(int)`, `L()`, `M()`, `P()`, `R()`, `b(int)`), portal visibility `f.a(int[],int)`, scene draw `f.a(int[])`, RLE FP weapon blitter, weapons `0..6`, shooting/headshots/explosions, doors/elevators/fans/turrets/mechs/pickups, RMS save (`o.a[400]`) | `f.java:154-4925` |
| `g` | 26,572 B | Fixed-point 16.16 360-entry trig (`a`=cos, `d`=sin), `g.b` u16 LE, 3D camera transforms, sector bounds, wall/floor/prop sliding + gravity `g.b(p)`, unit separation `g.a(p, idx)`, ray-wall `g.a(c,e0,e1)`, ray-unit, ray-prop, projectile/particle sim `g.c()` | `g.java:25-1215` |
| `l` | 14,246 B | Software 3D rasterizer into `Int32Array(60960)` (`0x00RRGGBB`): `l.a` perspective-correct 16px-span 128×128 lit triangle, `l.b` transparent-keyed 128×128 tri, `l.c` opaque 256×256 tri, 3D square particle, 50%-blended billboard sprite | `l.java:19-765` |
| `j` | 1,443 B | Portal polygon & 5-plane frustum clipper (`j.a(out, in, planes)`) | `j.java:10-77` |
| `c` | 458 B | Sector (room) struct: AABB `(d..i)`, vertex shorts `a[]`, face triangles `b[]` (stride 7), collision planes `j[]`, portal list `m[]` | `c.java:4-29` |
| `e` | 276 B | 3D vertex / ray point struct (`j,k,l` world, `a,b,c` camera, `d,e` screen, `f,h` UV, `g,i,m` 1/z) | `e.java:4-19` |
| `h` | 388 B | 3D prop / door / turret / pickup struct (`l,m,n` pos, `o,p` pitch/yaw, `q` sector, `s` type `0..58`, `t` active) | `h.java:4-25` |
| `p` | 986 B | Unit / player / clone / guard / mech struct (`w,x,y` pos, `C,D` pitch/yaw, `E[]` dir, `s` HP, `M` model type `0..4`, `K` faction `1..6`, `O` weapon, `P` firing, `L` anim state, `h` frame, `m` mech/rider link) | `p.java:4-55` |
| `w` | 257 B | Static prop mesh (`a[]` verts, `b[]` tris stride 16, AABB `(e..j)`, frustum bounds `c,d`) | `w.java:4-16` |
| `s` | 197 B | Animated unit mesh (`a[][]` frame verts, `c[][]` frame normals, `b[]` tris stride 16) | `s.java:4-10` |
| `y` | 2,870 B | 5-model (`M=0..4`) skeletal/vertex animation state machine (`b[][]` anim lengths/starts, `a[][]` frame sequences) | `y.java:4-141` |
| `q` | 10,272 B | AI controller (`q.a(p)` units, `q.a()` security turrets `V[]`/`W[]`, line-of-sight via portals, patrol/chase/strafe/retreat) | `q.java:15-702` |
| `u` | 7,860 B | Cutscene & level trigger script VM (`s1..12.png`, opcodes `97..122`, wait conditions `0..8`, `u.e()` instant skip) | `u.java:22-672` |
| `b` | 6,640 B | In-game computer mini-game: 21-level Space Invaders (`r.s = true`) | `b.java:8-429` |
| `n` | 6,593 B | `fnt.png` + `cf.png` bitmap font metrics, baseline centering, glyph mapper, clip-aware `draw` & `measure` | `n.java:18-386` |
| `o` | 7,504 B | Resource loader, XOR-100 decryptor, UTF-16LE/CP1251 text decoder, `=` table splitter, word-wrap, `RecordStore` `clone` (`400` bytes) | `o.java:19-495` |
| `x` | 5,230 B | Audio manager: `1..5.wav` SFX + `mm.mid` (menu) & `mm0..2.mid` (levels), volume `x.c` | `x.java:19-325` |
| `k`, `a`, `t` | 7,546 B | Bluetooth L2CAP 2P multiplayer transport (`385`-byte packet, Host `k.a=true` / Client `k.a=false`) — adapted to Web 2–4P Co-op & PvP in `multiplayer.js` | `k.java:21-334` |
| `d`, `GlomoReg.*` | — | **Commercial SMS paywall/trial wrapper** — stripped cleanly so full 11-level campaign + ending is unlocked (`r.l = false`, `v.g = false`) | `d.java:1-1608` |
| `i` | 24,134 B | Online HTTP scoreboard (`netlizard.net/records.php`) — replaced with local high score persistence (`r.D[11]`) | `i.java:1-1699` |

---

## 2. Game State Machine (`r.java` + `v.java`)

1. **Startup / Splash (`r.ah = true`, `v.t < 100`)**: Black screen + centered `lz.png` + green progress bar (`y=300..305`, `w=180*t/100`).
2. **Title Screen (`r.ah = true`, `v.t >= 100`)**: `or.png` (`240×320`) + `or_f.png` sliding up from bottom + `nl.png` corner frames + blinking `r.G[49]` ("Press 5 or OK").
3. **Menu (`v.h = true`, `r.d = true`)**:
   - `v.n = 0`: Sound prompt (`G[15]`: Yes/No)
   - `v.n = 1`: Main Menu (`New Game`, `[Continue]`, `[Locations]`, `Multiplayer` `id=50`, `Records` `id=68`, `Options`, `Help`, `About`, `Exit`)
   - `v.n = 2`: Pause Menu (`Continue`, `Restart`, Options toggles, `Main Menu`, `Exit`)
   - `v.n = 3`: Options (`Volume`, `Vibration`, `Sound/Music`, `Inertia`, `Auto-aim`, `Controls A/B`, `Sensitivity`, `Reset Progress`, `Back`)
   - `v.n = 4`: Locations (`1..10`, `11. Exit`, plus `lvl12` ending when unlocked or `#2225` cheat active)
   - `v.n = 5`: Difficulty (`Easy` `q.a=0`, `Normal` `q.a=1`, `Hard` `q.a=2`)
   - `v.n = 6..9, 16`: Confirmation dialogs (`Restart?`, `Exit to Menu?`, `Quit?`, `Reset?`, `Data Deleted`)
   - `v.n = 14`: Help (`he.png`, scrollable)
   - `v.n = 15`: About (`ab.png`, scrollable; `#2225` unlocks all levels, `#7775` godmode, `#8885` all weapons+ammo)
   - `v.n = 19`: Game Over (`Retry` / `Main Menu`)
   - `v.n = 20, 22`: Original Bluetooth MP screens (wired to `#mp-lobby` in web port)
   - `v.n = 25..28`: In-game Computer Terminal (`Security` -> Turrets `26`/`27` toggle ON/OFF or Control Camera `f.z`, `Documents` -> `28` reading `tg.png` rows `11..18`, `Games` -> `29`/`r.s=true` Space Invaders)
   - `v.n = 29`: Victory screen after completing `lvl12` ending
   - `v.n = 30`: Records (`Local` / `Online` -> local top scores `r.D[0..10]`)
4. **Loading (`v.l = true`, `v.t = 0..100`)**: Level title band (`r.G[30+y]`), `hh.png[y-1]` hint text, green progress bar.
5. **Active 3D Gameplay / Cutscene (`v.h = false`, `r.d = false`)**:
   - `u.a = true`: Cutscene camera/actor script (`s<lvl>.png`), letterbox bars (`r.F = 8`), typewriter subtitles (`tg.png[lvl-1]` in `v.c`), `#`/RSK skips via `u.e()`.
   - `r.ai = true`: `*` Squad Command overlay (`Forward`, `Follow me`, `Hold`).

---

## 3. Binary Resource Formats & Verified Offsets

1. **XOR-100 Cipher (`o.java:108-119`)**:
   - `out[i] = data[i] ^ key; key = (key + 1) & 0xff` starting with `key = 100`.
   - Applied to encrypted PNGs (`or.png`, `or_f.png`, `lz.png`, `nl.png`, `b.png`, `ccu.png`) and text packs starting with `[0x3B, 0x43]` (`tm.png`, `he.png`, `hh.png`, `ab.png`, `tg.png`, `se.png`).
2. **BIP Images (`w/w1..56.png`, `fp1..7.png`, `fp9..11.png`, `u0.png`) (`f.java:2701-2739, 2943-3043`, verified in `f.javap.txt`)**:
   - Header: `"BIP"`, `alpha = b[3]` (`0` = 3B RGB palette, `1` = 4B ARGB palette where `a==0 => 0`), `rle = b[4]`, `colors = b[5] & 0xff`.
   - Palette starts at byte `6`: `colors * (alpha ? 4 : 3)` bytes. Let `off = 5 + colors * (alpha ? 4 : 3)`.
   - Dimensions: `w = u16BE(b, off + 1)`, `h = u16BE(b, off + 3)`.
   - Raw (`rle == 0`): 1 byte skipped at `off + 5`, `w * h` palette indices start at `off + 6` (note: in `f.java:3003`, `++n8` advances to `off + 5` then loop reads `byArray[++n8]` = `off + 6`).
   - RLE (`rle == 1`): 2 bytes skipped (`off + 5` is ignored per `f.javap.txt` pc 127 & 174!), RLE stream starts at `off + 6`: signed byte `v`: if `v < 0`, `run = -v` and next byte is `colorIdx` (repeat `1 + run` times, with transparent color `0` fast-row-skipping); if `v >= 0`, `v` itself is `colorIdx` for 1 pixel.
3. **Levels (`lvl1..12.png`, `f.java:3068-3454`)**: All 16-bit ints are Little-Endian (`g.b(lo, hi)`).
   - `bg[u16]` sector exit triggers; player spawn `(ab[0..2] << 16)`, `Z` (pitch), `aa` (yaw); `c[]` normals `Math.trunc(((u16 << 16) | 0) / 10000)`; `bG[]` UVs `Math.trunc((128 * u16) / 100)`.
   - `Y` sectors (`c`): AABB `(d..i << 16)`, `k` vertices (`*1` short), `l` tris (3 verts `*3`, 3 UV pairs `*2`, texId `u8`, light `max(70, u8)`), `j` collision planes `[normalIdx*3, vertIdx*3]`.
   - Portals (`f[]`): 4 quad vertices, normal axis `a` (`1=X, 2=Y, 3=Z`), connected sectors `c, d` (`999` = void).
   - Props (`e[]`): pos `<< 16`, pitch `p`, yaw `o`, type `s` (`3..6`/`34..37` mark sliding doors in `Q[]`/`bb[]`; `31` registers turret in `V[]`/`W[]`; `52..55` within `|dy|<=30` equip nearby unit weapon `O = s - 51`!).
   - Units (`i[]`): per-sector unit list `(w, x, y << 16)`, type `M` (`10/20/30` prefix sets faction `K=2/3/4`; `M=2 -> K=5`, `M=3/4 -> K=6`), yaw `D`, sector `B`.
   - Patrol waypoints `aK[aJ*3]`, wave trigger sectors `m[]`.
4. **3D Props (`o/o0..58.png`, `oi.png`), Unit Models (`un1..4.png`), Font (`fnt.png` + `cf.png`), Cutscene Scripts (`s1..12.png`)**:
   - `o/oN.png`: 6-int AABB, counts `(verts, tris, uvPairs)`, vertices, tris (`*3`), face normals (`s8`), UV pairs (scale `128`, or `256` for `id 44..51`), texture IDs.
   - `un0..4.png`: header counts `(verts@12, tris@14, uv@16, frames@18)`, per-frame vertex positions (negated XY if `id < 3`), tris (`*3`), per-frame tri normals (negated XY if `id < 3`), UVs (`256 * u16 / 1000`), texture IDs.
   - `cf.png`: 128 × 6-byte records `[sx(u8), sy(u8), w(s8), h(s8), ox(s8), oy(s8)]`.
   - `s1..12.png`: ASCII opcode lines (`a..z` -> opcode `97..122`, comma-separated `short` args, `\r\n`).

---

## 4. Core Gameplay & Rendering Formulas

- **Projection (`l.java:292-297`, `g.java:693-696`)**:
  - Viewport `240×250` at screen `y = 34` (`f.O = 240`, center `(120, 126)` relative to `f.s`).
  - `sx = (0x780000 + x * 0xF00000 / z) >> 16` (`120 + 240*x/z`)
  - `sy = (0x7E0000 - y * 0xF00000 / z) >> 16` (`126 - 240*y/z`)
- **Weapons (`f.java:169-175, 193-196, 4629-4747`)**:
  - `aj = 0..6`: `0` Fist/Unarmed, `1` Pistol (`clip=9, max=72, dmg=20, cd=4`), `2` Shotgun (`clip=5, max=50, dmg=30, 3 pellets, cd=9`), `3` Rifle (`clip=30, max=120, dmg=20, cd=2`), `4` Laser/Rail (`clip=5, max=30, dmg=120, hitscan flag 1, cd=20`), `5` Plasma (`clip=10, max=50, dmg=60, cd=4`), `6` Grenade/Launcher (player `aj=6` draws `fp6` when firing).
  - Headshot (`f.java:577-585`): if `hitZ - target.y > 0x5F0000` (`> 95`), non-player target is instant-killed (`s = -1`) with `+300` score; player takes `2x` damage.
- **Collision & Physics (`g.java:361-635`)**:
  - Unit radii `e[] = {35<<16?, ...}` -> let's port exact `g.e`, `g.f`, `g.g`, `g.b` tables from `g.java:1-24`.
  - Gravity `velZ -= 0x100000` when airborne (`p.c = true`); sector wall planes push position out and project velocity; prop AABB swept collision slides along faces.
