import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

import * as io from '../clone3d-io.js';
import { COS_TABLE, SIN_TABLE } from '../clone3d-math.js';
import { decodeFontMetrics } from '../font-original.js';
import { parseStandardMidi } from '../clone3d-audio.js';

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..', 'assets');
const readAsset = (rel) => new Uint8Array(fs.readFileSync(path.join(ROOT, rel)));

test('decodes encrypted JAR text packs (tm, he, hh, ab, tg)', () => {
  const tm = io.wrapText(io.decodeEncryptedText(readAsset('tm.png')), null, 240, false, false);
  assert.equal(tm.length, 70);
  assert.equal(tm[50], 'мультиплеер');
  assert.equal(tm[68], 'рекорды');

  const tg = io.splitEqualsTable(io.decodeEncryptedText(readAsset('tg.png')));
  assert.equal(tg.length, 19);
  assert.ok(tg[0][0].length > 50);
  assert.ok(tg[12][0].length > 50);

  const he = io.decodeEncryptedText(readAsset('he.png'));
  const hh = io.decodeEncryptedText(readAsset('hh.png'));
  const ab = io.decodeEncryptedText(readAsset('ab.png'));
  assert.ok(he.includes('Управление'));
  assert.ok(hh.length > 40);
  assert.ok(ab.includes('NET Lizard'));
});

test('decodes all BIP textures, fp* weapon sprites, cu/ccc tables, and cf font metrics', () => {
  const cf = decodeFontMetrics(readAsset('cf.png'));
  assert.equal(cf.iCount, 128);
  assert.equal(cf.hasLower, false);

  const cu = io.parseCuTable(readAsset('cu.png'));
  const ccc = io.parseCccTable(readAsset('ccc.png'));
  assert.equal(cu.length, 14);
  assert.equal(ccc.length, 7);

  for (let w = 1; w <= 56; w += 1) {
    const p = path.join(ROOT, 'w', `w${w}.png`);
    if (!fs.existsSync(p)) continue;
    const b = new Uint8Array(fs.readFileSync(p));
    const meta = io.decodeBipMeta(b);
    const pal = io.decodeBipPalette(b);
    const pix = io.decodeBipPixels(b);
    assert.ok(meta.width > 0 && meta.height > 0);
    assert.equal(pal.length, meta.colorCount);
    assert.equal(pix.length, meta.width * meta.height);
  }

  for (let fp = 1; fp <= 11; fp += 1) {
    if (fp === 8) continue;
    const b = readAsset(`fp${fp}.png`);
    const meta = io.decodeBipMeta(b);
    const pix = io.decodeBipPixels(b);
    assert.ok(meta.width > 0 && meta.height > 0 && pix.length > 0);
  }
});

test('parses all 12 campaign levels, scripts, props, unit models, and MIDI files', () => {
  const unitHP = new Int32Array([100, 100, 100, 1024, 80, 2000, 100, 2500]);
  for (let lvl = 1; lvl <= 12; lvl += 1) {
    const res = io.parseLevel(readAsset(`lvl${lvl}.png`), lvl, SIN_TABLE, COS_TABLE, unitHP, false);
    assert.ok(res.sectors.length > 5, `lvl${lvl} should have sectors`);
    assert.ok(res.units.length >= 1, `lvl${lvl} should have player unit`);
    const sc = io.parseLevelScript(readAsset(`s${lvl}.png`));
    assert.ok(sc.length >= 1, `s${lvl} should parse`);
  }

  const neededTex = new Uint8Array(57);
  for (let u = 1; u <= 4; u += 1) {
    const mdl = io.parseUnitModel(readAsset(`un${u}.png`), u, neededTex);
    assert.ok(mdl.a.length > 0);
  }
  for (let o = 0; o <= 44; o += 1) {
    const p = path.join(ROOT, 'o', `o${o}.png`);
    if (!fs.existsSync(p)) continue;
    const mesh = io.parsePropMesh(new Uint8Array(fs.readFileSync(p)), o, neededTex);
    assert.ok(mesh.b.length > 0);
  }
  for (const mid of ['mm.mid', 'mm0.mid', 'mm1.mid', 'mm2.mid']) {
    const m = parseStandardMidi(readAsset(mid));
    assert.ok(m.events.length > 10 && m.durationSec > 1);
  }
});
