// Port of o.java (RMS localStorage save + decoded JAR text packs), r.java:G[0..69], and local replacement for i.java (high scores).
import { decodeEncryptedText, splitEqualsTable, wrapText } from './clone3d-io.js';

export const SAVE_STORAGE_KEY = 'clone3d_save_v1';
export const SAVE_LEN = 400;

export const LANG_ORDER = ['vi', 'en', 'ru'];

const TM_VI = [
  'không', 'có', 'trò chơi mới', 'tiếp tục', 'kích hoạt', 'Clone 3D', 'màn chơi', 'tùy chọn',
  'hướng dẫn', 'giới thiệu', 'thoát', 'Bật', 'Tắt', 'Đang tải...', 'tiếp',
  'Bật âm thanh?', 'Âm thanh: ', 'Rung: ', 'game khác', 'dễ', 'thường', 'khó',
  'độ khó', 'quay lại', 'chơi lại', 'về menu', "nhấn '0'", 'theo tôi', 'đứng lại',
  'Lưu ý: trên thiết bị yếu âm thanh có thể giảm tốc độ!',
  'Cảm ứng:',
  '1. Vượt ngục', '2. Nhà kính', '3. Nhà máy', '4. Hầm mỏ', '5. Văn phòng',
  '6. Nhà chứa', '7. Nhà chứa 2', '8. Hành lang', '9. Thông gió', '10. Máy chủ',
  'nhạy: ', 'Đặt lại', 'Xóa tiến trình của bạn?', 'Trong game: ',
  'hiệu ứng', 'nhạc', 'Bạn chắc chứ?', 'Đã xóa dữ liệu', 'Nhấn 5 hoặc OK',
  'nhiều người', 'máy chủ', 'máy khách', 'bảo mật', 'tài liệu', 'mini game',
  'thiết bị đầu cuối', 'tháp pháo', 'kiểu phím:', 'trạng thái', '11. Thoát hiểm',
  'quán tính:', 'đang chờ đồng đội', 'đang tìm phòng', 'không thấy phòng',
  'vào trận', 'tìm kiếm', 'tự ngắm:', 'kỷ lục', 'bảng điểm',
];

const TM_EN = [
  'no', 'yes', 'new game', 'continue', 'activate', 'Clone 3D', 'locations', 'Options',
  'Help', 'About', 'Exit', 'On', 'Off', 'Loading...', 'next',
  'Enable sound?', 'Sound: ', 'Vibro: ', 'more games', 'easy', 'normal', 'hard',
  'difficulty', 'back', 'restart', 'to menu', "press '0'", 'follow me', 'hold pos',
  'Attention! On some phones, sound may slow down gameplay speed!',
  'Sensor:',
  '1. Escape', '2. Greenhouse', '3. Factory', '4. Mine', '5. Office',
  '6. Hangars', '7. Hangars 2', '8. Passage', '9. Ventilation', '10. Server',
  'sens: ', 'Reset', 'Delete your progress?', 'In game: ',
  'sfx', 'music', 'Are you sure?', 'Data erased', 'Press 5 or OK',
  'multiplayer', 'server', 'client', 'security', 'documents', 'games',
  'terminal', 'turret', 'controls:', 'status', '11. Exit',
  'inertia:', 'waiting player', 'searching game', 'game not found',
  'to game', 'search', 'autoaim:', 'records', 'Online rec.',
];

const HH_VI = [
  "Dùng '*' để ra lệnh cho đồng đội bản sao",
  "Có thể tắt tháp pháo tự động, dùng '0' để thao tác máy tính",
  'Tháp pháo rất nguy hiểm và gần như miễn nhiễm với súng lính gác',
  'Bạn có thể đọc hồ sơ mật bên trong các máy tính',
  'Bạn có thể chơi mini game Bắn Tàu Vũ Trụ trên máy tính',
  "Nhấn '0' để leo vào điều khiển Mech robot",
  "Nhấn '0' để điều khiển Mech hoặc kích hoạt công tắc",
  'Đầu là điểm yếu chí mạng nhất của mọi lính gác',
  'Phải tắt quạt thông gió mới đi qua được ống gió',
  'Cố gắng giữ an toàn cho những đồng đội bản sao còn sống',
  'Nếu thấy buồn chán, hãy thử chơi mini game trên máy tính!',
];

const HH_EN = [
  "Use '*' to command your clone teammates",
  "Turrets can be disabled — press '0' at a security terminal",
  'Turrets are deadly and nearly immune to guard sidearms',
  'Confidential research documents are stored inside terminals',
  'You can play the Invaders mini-game on security terminals',
  "Press '0' to climb into a combat Mech",
  "Press '0' to pilot a Mech or use switches",
  'The head is the most vulnerable weak point of any guard',
  'Disable the ventilation fan in order to pass through the shaft',
  'Try not to leave your surviving clone comrades behind',
  'Feeling bored? Play the classic mini-game on any computer!',
];

const HE_VI = `| * Điều khiển *

WASD / Phím mũi tên - di chuyển
Q / E / Chuột / 4, 6 - xoay trái/phải
Space / 5 / Enter / Click - bắn
1 / 3 (kiểu A) - nhìn lên/xuống
Z / X hoặc 7 / 9 - đi ngang trái/phải
0 / R - đổi súng / dùng máy tính / vào Mech
* - mở bảng lệnh đồng đội
C / Ctrl - cúi người
# / Esc - tạm dừng / mở menu

// Kiểu B hoán đổi nhìn lên-xuống & đi ngang

| * Cốt truyện *

Trong tương lai, các siêu tập đoàn thống trị thế giới bằng độc quyền năng lượng. Để thâu tóm thị trường và ép giá nhân công, tập đoàn "Our Resources" đã bí mật tạo ra công nhân nhân bản vô tính thay thế lao động thật. Các bản sao không hề hay biết về thế giới bên ngoài, nhưng chế độ hà khắc dưới hầm mỏ đã châm ngòi cho cuộc nổi dậy giành tự do.`;

const HE_EN = `| * Controls *

(4) / Q / A - turn left
(6) / E / D - turn right
(2) / W / Up - move forward
(8) / S / Down - move backward
(5) / Space / Click - fire (LSK)

// Layout A
(1) - look down   (3) - look up
(7) - strafe left (9) - strafe right

// Layout B swaps look and strafe

(0) / R - next weapon / use terminal / Mech
(*) - squad commands
(#) / Esc - pause menu

| * Introduction *

In the future, mega-corporations rule energy extraction. To monopolize resources and cut labor costs, the "Our Resources" corporation illegally created human clones to replace hired workers. Brutal conditions in the barracks and mines finally sparked a clone uprising. Alongside brave comrades, you must fight your way to freedom.`;

const AB_HEADER = `|Clone 3D

(c) NET Lizard 2010
Ver: 1.0 (Full Edition Web Port)

NET LIZARD:
Producer: Alexey Reshetilo
Programmers: Artem Ryzhov, Steve Bely
Design: Slava Efimov, Polina Shishman
Sound & Music: Bashi Records Team

WEB PORT & MULTIPLAYER:
1:1 Binary & Portal-3D Software Rasterizer
Full 11 Levels Unlocked + Co-op / PvP Arena

CHEAT CODES (Pause -> Press):
#2225 Unlock all 11 levels
#7775 God mode
#8885 All weapons + ammo`;

const TG_VI = {
  0: [
    'Tình hình trong doanh trại thật ngột ngạt: lính gác tàn bạo, công việc hầm mỏ khắc nghiệt đến mức công nhân ngã quỵ ngay dưới lòng đất. Không thể chịu đựng thêm nữa.',
    'Lính gác 1: Nghe nói đồng đội ca ngày hôm qua làm mất khẩu súng lục. Cậu nghĩ anh ta sẽ bị phạt gì?',
    'Lính gác 2: Chắc chắn bị giáng chức rồi đẩy xuống canh hầm mỏ...',
  ],
  1: [
    '- Các cậu định đi đâu đấy?',
    '- Đi ăn trưa. Đứng gác suốt 4 tiếng chẳng hiểu canh cái gì nữa.',
    '- Không liên lạc được với lính gác ở khu doanh trại. Hai cậu xuống đó kiểm tra ngay.',
    '- Chắc có ai ngủ gật trong ca trực thôi, để bọn tôi ăn xong rồi đi.',
    '- Không! Đi ngay lập tức, ăn sau. Rõ chưa?!',
    '- Rõ, thưa chỉ huy.',
    '- Sắp tới chắc họ cho bọn mình ăn khẩu phần như tụi nhân bản mất.',
    '- Đừng nhắc nữa. Hôm qua trong bát yến mạch tôi còn nhặt được cục đất sét.',
    '- Khốn kiếp thật...',
  ],
  5: [
    'Đội trưởng: Do sự lơ là của các đơn vị, chúng ta đã mất quyền kiểm soát khu sản xuất và doanh trại nhân bản. Mục tiêu bằng mọi giá phải chặn đứng cuộc đào tẩu!',
  ],
  12: [
    'Quy trình hệ thống an ninh: Khu căn cứ và phòng thí nghiệm dùng tháp pháo tự động ngụy trang điều khiển qua máy chủ đầu cuối. Có thể bật/tắt hoặc điều khiển thủ công từng tháp pháo.',
  ],
  13: [
    'Nhân bản nội tạng và mô: Cấy ghép cơ quan nhân bản giúp loại bỏ phản ứng đào thải, cho phép phục hồi nhanh chóng các công nhân bị thương nặng trong hầm mỏ.',
  ],
  14: [
    'Tạo con người không khiếm khuyết di truyền: Bằng cách chỉnh sửa mã gen, tập đoàn tạo ra những công nhân hoàn hảo: khỏe mạnh, bền bỉ và không bệnh tật.',
  ],
  15: [
    'Kiểm soát hành vi bản sao: Mục tiêu hiện tại là cấy tính phục tùng vào hệ gen, đồng thời ngăn bản sao tiếp cận kiến thức sử dụng vũ khí và thiết bị đầu cuối.',
  ],
  16: [
    'Báo cáo an ninh cho thấy các bản sao ngày càng khó kiểm soát. Cần đẩy nhanh tiến độ tạo thế hệ bản sao mới ngoan ngoãn hơn.',
  ],
  17: [
    'Tại khu khai thác than số 8 xảy ra vụ bản sao tấn công lính gác. Đối tượng và toàn bộ nhân chứng đã bị đưa về phòng thí nghiệm đông lạnh để tiêu hủy.',
  ],
  18: [
    'Nhiều lính gác phàn nàn về mùi độc hại và ngất xỉu gần doanh trại. Đề xuất nâng cấp hệ thống quạt thông gió công suất lớn.',
  ],
};

const TG_EN = {
  0: [
    'Conditions in the barracks have become unbearable. Guards are ruthless and shifts are deadly. Things could not go on like this any longer.',
    'Guard 1: My day-shift partner lost his pistol yesterday. What do you think will happen to him?',
    'Guard 2: Most likely demoted and transferred to night watch...',
  ],
  1: [
    '- Where are you two heading?',
    '- Grabbing lunch. Been guarding nothing for 4 hours straight.',
    '- We lost contact with the barracks guards. Head down there and check on them.',
    '- Probably someone fell asleep on duty. Better we eat first.',
    '- Negative! Go down there right now, eat later. Clear?',
    '- Yes, sir.',
    '- Soon they will feed us clone rations too.',
    '- Tell me about it. Found clay in my oatmeal yesterday.',
    '- What the...',
  ],
  5: [
    'Captain: Due to uncoordinated guard failures we lost control of the production sectors and clone barracks. Hold off the clone breakout at all costs!',
  ],
  12: [
    'Security System Manual: Automated camouflaged turrets protect all labs and bases. Terminals linked to the grid can toggle turret state or switch to manual remote aiming.',
  ],
  13: [
    'Organ & Tissue Cloning: Cloned organ transplants prevent rejection reactions, allowing rapid recovery of severely injured mine workers.',
  ],
  14: [
    'Eliminating Natural Defects: By engineering genetic code free from illness, Our Resources produces ideal workers—strong, tireless, and resilient.',
  ],
  15: [
    'Clone Behavior Control: Priority research focuses on genetic loyalty conditioning and separating technical maintenance skills from weapon and terminal access.',
  ],
  16: [
    'Guard reports indicate clones are growing harder to contain. Development of a more docile generation must be accelerated immediately.',
  ],
  17: [
    'Sector 8 Coal Mine Incident: A clone assaulted a guard. The attacker and all witness clones were frozen and scheduled for disposal.',
  ],
  18: [
    'Numerous complaints from guards about toxic fumes and fainting in the barracks. Industrial ventilation upgrade recommended.',
  ],
};

const UI_EXTRAS = {
  vi: {
    mpTitle: 'ĐẤU TRƯỜNG CLONE 3D',
    mpSubtitle: '2–4 người chơi · Đồng đội Co-op hoặc Đối kháng PvP',
    mpNameLabel: 'TÊN CHIẾN BINH',
    mpCreate: 'TẠO PHÒNG MỚI',
    mpOr: 'HOẶC VÀO PHÒNG',
    mpJoin: 'VÀO PHÒNG',
    mpJoinPlaceholder: 'MÃ PHÒNG (VD: C31234)',
    mpCodeLabel: 'MÃ PHÒNG:',
    mpCopy: 'Sao chép Link',
    mpCopied: 'Đã sao chép!',
    mpTab2: 'Mở Tab 2',
    mpModeLabel: 'CHẾ ĐỘ CHƠI',
    mpLevelLabel: 'BẢN ĐỒ',
    mpLimitLabel: 'MỤC TIÊU (KILLS)',
    mpModeCoop: 'Co-op Chiến dịch (Chung màn)',
    mpModePvp: 'PvP Tử chiến (Clone vs Bảo vệ)',
    mpFaction0: 'NHÂN BẢN (CLONE)',
    mpFaction0Sub: 'Phe Nổi Dậy',
    mpFaction1: 'BẢO VỆ (GUARD)',
    mpFaction1Sub: 'An Ninh Tập Đoàn',
    mpLeave: 'RỜI PHÒNG',
    mpReady: 'SẴN SÀNG',
    mpUnready: 'CHỜ...',
    mpStartWait: 'Bắt đầu sau',
    mpToolbarMp: 'Chơi Mạng',
    mpToolbarLang: 'VI',
    mpToolbarSound: 'Âm thanh',
    mpToolbarFull: 'Toàn màn hình',
    recordsEmpty: 'Chưa có kỷ lục cục bộ',
    scoreLabel: 'ĐIỂM',
    killsLabel: 'HẠ GỤC',
    hpLabel: 'MÁU',
    armorLabel: 'GIÁP',
    winTitle: 'CHIẾN THẮNG!',
    loseTitle: 'THẤT BẠI!',
    drawTitle: 'HÒA TRẬN!',
    invadersTitle: 'BẮN TÀU VŨ TRỤ',
    invadersScore: 'ĐIỂM:',
    invadersWin: 'HOÀN THÀNH!',
    invadersOver: 'THUA CUỘC',
  },
  en: {
    mpTitle: 'CLONE 3D MULTIPLAYER',
    mpSubtitle: '2–4 Players · Co-op Campaign or PvP Arena',
    mpNameLabel: 'CALLSIGN',
    mpCreate: 'CREATE ROOM',
    mpOr: 'OR JOIN EXISTING',
    mpJoin: 'JOIN ROOM',
    mpJoinPlaceholder: 'CODE (e.g. C31234)',
    mpCodeLabel: 'ROOM:',
    mpCopy: 'Copy Link',
    mpCopied: 'Copied!',
    mpTab2: 'Open Tab 2',
    mpModeLabel: 'GAME MODE',
    mpLevelLabel: 'ARENA / LEVEL',
    mpLimitLabel: 'FRAG LIMIT',
    mpModeCoop: 'Co-op Campaign (Shared Map)',
    mpModePvp: 'PvP Deathmatch (Clone vs Guard)',
    mpFaction0: 'CLONE REBEL',
    mpFaction0Sub: 'Uprising Team',
    mpFaction1: 'CORP GUARD',
    mpFaction1Sub: 'Security Force',
    mpLeave: 'LEAVE ROOM',
    mpReady: 'READY',
    mpUnready: 'READY UP',
    mpStartWait: 'Starting in',
    mpToolbarMp: 'Multiplayer',
    mpToolbarLang: 'EN',
    mpToolbarSound: 'Audio',
    mpToolbarFull: 'Fullscreen',
    recordsEmpty: 'No local records yet',
    scoreLabel: 'SCORE',
    killsLabel: 'FRAGS',
    hpLabel: 'HP',
    armorLabel: 'ARMOR',
    winTitle: 'VICTORY!',
    loseTitle: 'DEFEAT!',
    drawTitle: 'DRAW!',
    invadersTitle: 'SPACE INVADERS',
    invadersScore: 'SCORE:',
    invadersWin: 'STAGE CLEAR!',
    invadersOver: 'GAME OVER',
  },
  ru: {
    mpTitle: 'КЛОН 3D СЕТЕВАЯ ИГРА',
    mpSubtitle: '2–4 игрока · Кооператив или Бой PvP',
    mpNameLabel: 'ИМЯ ИГРОКА',
    mpCreate: 'СОЗДАТЬ КОМНАТУ',
    mpOr: 'ИЛИ ВОЙТИ В КОМНАТУ',
    mpJoin: 'ВОЙТИ',
    mpJoinPlaceholder: 'КОД (C31234)',
    mpCodeLabel: 'КОД:',
    mpCopy: 'Ссылка',
    mpCopied: 'Скопировано!',
    mpTab2: 'Открыть 2 вкладку',
    mpModeLabel: 'РЕЖИМ',
    mpLevelLabel: 'УРОВЕНЬ',
    mpLimitLabel: 'ЛИМИТ ФРАГОВ',
    mpModeCoop: 'Кооператив (Прохождение)',
    mpModePvp: 'PvP Бой (Клоны vs Охрана)',
    mpFaction0: 'КЛОН-ПОВСТАНЕЦ',
    mpFaction0Sub: 'Сторона Клонов',
    mpFaction1: 'ОХРАННИК',
    mpFaction1Sub: 'Служба Охраны',
    mpLeave: 'ВЫЙТИ',
    mpReady: 'ГОТОВ',
    mpUnready: 'ГОТОВ?',
    mpStartWait: 'Старт через',
    mpToolbarMp: 'Сеть',
    mpToolbarLang: 'RU',
    mpToolbarSound: 'Звук',
    mpToolbarFull: 'Экран',
    recordsEmpty: 'Рекордов пока нет',
    scoreLabel: 'ОЧКИ',
    killsLabel: 'ФРАГИ',
    hpLabel: 'ЗДР',
    armorLabel: 'БРН',
    winTitle: 'ПОБЕДА!',
    loseTitle: 'ПОРАЖЕНИЕ!',
    drawTitle: 'НИЧЬЯ!',
    invadersTitle: 'ЗАХВАТЧИКИ',
    invadersScore: 'ОЧКИ:',
    invadersWin: 'ПОБЕДА!',
    invadersOver: 'КОНЕЦ ИГРЫ',
  },
};

export function createTextPack(rawAssets = {}) {
  const tmRu = rawAssets.tm
    ? wrapText(decodeEncryptedText(rawAssets.tm), null, 240, false, false)
    : [...TM_EN];
  const hhRuRaw = rawAssets.hh
    ? wrapText(decodeEncryptedText(rawAssets.hh), null, 240, false, false).filter((s) => s && s !== '*')
    : [...HH_EN];
  const heRu = rawAssets.he ? decodeEncryptedText(rawAssets.he) : HE_EN;
  const abRu = rawAssets.ab ? `${decodeEncryptedText(rawAssets.ab)}\n\n#2225 — открыть все уровни\n#7775 — бессмертие\n#8885 — все оружие` : AB_HEADER;
  const tgRu = rawAssets.tg ? splitEqualsTable(decodeEncryptedText(rawAssets.tg)) : [];

  const getG = (lang) => {
    if (lang === 'vi') return TM_VI;
    if (lang === 'ru') return tmRu;
    return TM_EN;
  };

  const getHints = (lang) => {
    if (lang === 'vi') return HH_VI;
    if (lang === 'ru') return hhRuRaw;
    return HH_EN;
  };

  const getHelp = (lang) => {
    if (lang === 'vi') return HE_VI;
    if (lang === 'ru') return heRu;
    return HE_EN;
  };

  const getAbout = (lang) => {
    if (lang === 'ru') return abRu;
    return AB_HEADER;
  };

  const getTgRow = (lang, idx) => {
    if (lang === 'vi' && TG_VI[idx]) return TG_VI[idx];
    if (lang === 'en' && TG_EN[idx]) return TG_EN[idx];
    if (tgRu[idx]) return tgRu[idx];
    return TG_EN[idx] || ['...'];
  };

  const getUi = (lang) => UI_EXTRAS[lang] || UI_EXTRAS.vi;

  return { getG, getHints, getHelp, getAbout, getTgRow, getUi };
}

export function createDefaultSaveBytes() {
  const a = new Uint8Array(SAVE_LEN);
  a[0] = 60; // music/sfx volume
  a[1] = 1;  // sound enabled
  a[2] = 0;  // invert Vibro -> on
  a[3] = 0;  // sensor
  a[11] = 10; // sensitivity (r.E)
  a[12] = 0; // control layout
  a[13] = 1; // aim assist off/on
  a[15] = 0; // inertia
  a[16] = 1; // music on
  a[17] = 1; // has save
  a[18] = 1; // normal difficulty (q.a)
  a[19] = 11; // unlock all 11 levels by default in Web Port while tracking progression
  a[20] = 1;  // current level
  a[21] = 1;  // demo/paid bypass active
  return a;
}

export function loadPersistentData() {
  const def = {
    lang: 'vi',
    saveBytes: Array.from(createDefaultSaveBytes()),
    records: [
      { name: 'CLONE-01', score: 4200, level: 11 },
      { name: 'NEO-SEC', score: 3150, level: 8 },
      { name: 'SECTOR-8', score: 1950, level: 5 },
    ],
  };
  if (typeof localStorage === 'undefined') return def;
  try {
    const raw = localStorage.getItem(SAVE_STORAGE_KEY);
    if (!raw) return def;
    const parsed = JSON.parse(raw);
    const saveBytes = createDefaultSaveBytes();
    if (Array.isArray(parsed.saveBytes)) {
      for (let i = 0; i < Math.min(SAVE_LEN, parsed.saveBytes.length); i += 1) {
        saveBytes[i] = parsed.saveBytes[i] & 0xff;
      }
    }
    return {
      lang: LANG_ORDER.includes(parsed.lang) ? parsed.lang : 'vi',
      saveBytes: Array.from(saveBytes),
      records: Array.isArray(parsed.records) ? parsed.records.slice(0, 10) : def.records,
    };
  } catch {
    return def;
  }
}

export function savePersistentData(data) {
  if (typeof localStorage === 'undefined') return;
  try {
    localStorage.setItem(SAVE_STORAGE_KEY, JSON.stringify({
      lang: data.lang || 'vi',
      saveBytes: Array.from(data.saveBytes || createDefaultSaveBytes()).slice(0, SAVE_LEN),
      records: (data.records || []).slice(0, 10),
    }));
  } catch {}
}
