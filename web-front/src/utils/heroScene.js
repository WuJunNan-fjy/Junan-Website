/* ============ 场景动画：在 384x216 的像素画布上叠加会动的像素元素 ============
   规则：所有元素都画在「美术像素」整数坐标上，帧率压到 15fps，
        保证硬边、无抗锯齿，和静态像素图风格一致。 */

const HERO_W = 384
const HERO_H = 216
const HERO_TICK = 1000 / 15

const HERO_PAL = {
  day: { cloud: '#FFFFFF', cloudShade: '#CBEAFB', bird: '#1B2233', bfA: '#FF79B4', bfB: '#FFE25A' },
  night: { cloud: '#3B579A', cloudShade: '#254394', bird: '#B0C5E2', bfA: null, bfB: null }
}

/* 可复现的伪随机，保证每次打开云的位置一致 */
function mulberry32(a) {
  return function () {
    a |= 0
    a = (a + 0x6d2b79f5) | 0
    let t = Math.imul(a ^ (a >>> 15), 1 | a)
    t = (t + Math.imul(t ^ (t >>> 7), 61 | t)) ^ t
    return ((t ^ (t >>> 14)) >>> 0) / 4294967296
  }
}

/* 用几个圆叠出一朵积云：白色主体 + 底部浅色阴影 + 边缘棋盘格抖动 */
function makeCloud(w, h, rnd) {
  const inside = Array.from({ length: h }, () => new Array(w).fill(false))
  const n = 3 + Math.floor(rnd() * 2)
  const cxs = []
  for (let i = 0; i < n; i++) {
    const r = Math.max(3, Math.floor(h * (0.26 + rnd() * 0.2)))
    const cx = Math.floor(r + (w - 2 * r) * (n === 1 ? 0.5 : i / (n - 1)))
    const cy = h - 2 - r
    cxs.push(cx)
    for (let y = 0; y < h; y++) {
      for (let x = 0; x < w; x++) {
        const dx = x - cx
        const dy = y - cy
        if (dx * dx + dy * dy <= r * r) inside[y][x] = true
      }
    }
  }
  const minX = Math.min(...cxs)
  const maxX = Math.max(...cxs)
  for (let y = h - 3; y < h; y++) for (let x = minX; x <= maxX; x++) inside[y][x] = true

  const px = []
  for (let y = 0; y < h; y++) {
    for (let x = 0; x < w; x++) {
      if (!inside[y][x]) continue
      const edge = !inside[y - 1]?.[x] || !inside[y + 1]?.[x] || !inside[y][x - 1] || !inside[y][x + 1]
      if (edge && (x + y) % 2 === 1) continue // 边缘抖动
      px.push({ x, y, shade: y >= h - 4 })
    }
  }
  return { w, h, px }
}

const BIRD_FRAMES = [
  ['#...#', '.#.#.', '..#..'],
  ['.....', '##.##', '..#..']
]
const BFLY_FRAMES = [
  ['#..#', '.##.', '#..#'],
  ['....', '#..#', '.##.']
]

/* 四季粒子：春落花 / 夏蝴蝶 / 秋落叶 / 冬飘雪 */
const HERO_FX = {
  petals: { n: 16, colors: ['#FFB1D0', '#FF79B4', '#FFFFFF'], vy: [0.22, 0.55], vx: [-0.5, -0.1], size: 2, sway: 0.25 },
  leaves: { n: 14, colors: ['#E8823A', '#D1402B', '#F2B23C'], vy: [0.3, 0.65], vx: [-0.6, -0.15], size: 2, sway: 0.3 },
  snow: { n: 42, colors: ['#FFFFFF', '#EAF7FE'], vy: [0.28, 0.75], vx: [-0.2, 0.2], size: 1, sway: 0.12 },
  butterflies: null,
  none: null
}

function createHeroState(mode, fx) {
  const rnd = mulberry32(mode === 'day' ? 20260607 : 977)
  const clouds = [
    { m: makeCloud(52, 17, rnd), x: 24, y: 64, v: 0.18 },
    { m: makeCloud(34, 12, rnd), x: 168, y: 78, v: 0.3 },
    { m: makeCloud(60, 19, rnd), x: 258, y: 62, v: 0.13 },
    { m: makeCloud(28, 10, rnd), x: -44, y: 74, v: 0.38 }
  ]
  const birds = [
    { x: 420, y: 62, v: -1.4, f: 0 },
    { x: 452, y: 76, v: -1.2, f: 1 }
  ]
  const bfs =
    fx === 'butterflies'
      ? [
          { x: 252, y: 172, vx: 0.4, vy: -0.2, f: 0, t: 0 },
          { x: 322, y: 192, vx: -0.3, vy: 0.25, f: 1, t: 20 }
        ]
      : []
  const conf = HERO_FX[fx]
  const parts = conf
    ? Array.from({ length: conf.n }, () => ({
        x: Math.floor(rnd() * HERO_W),
        y: 44 + Math.floor(rnd() * (HERO_H - 44)),
        vx: conf.vx[0] + rnd() * (conf.vx[1] - conf.vx[0]),
        vy: conf.vy[0] + rnd() * (conf.vy[1] - conf.vy[0]),
        c: conf.colors[Math.floor(rnd() * conf.colors.length)],
        ph: Math.floor(rnd() * 40)
      }))
    : []
  const stars =
    mode === 'night'
      ? Array.from({ length: 46 }, () => ({
          x: Math.floor(rnd() * HERO_W),
          y: 50 + Math.floor(rnd() * 90),
          p: Math.floor(rnd() * 46),
          big: rnd() < 0.22
        }))
      : []
  return { clouds, birds, bfs, parts, conf, stars, shoot: null, tick: 0, rnd }
}

const HERO_STATES = {}
function getHeroState(mode, fx) {
  const key = `${mode}:${fx}`
  return HERO_STATES[key] || (HERO_STATES[key] = createHeroState(mode, fx))
}

function tickHeroState(st) {
  st.tick++
  st.clouds.forEach(c => {
    c.x += c.v
    if (c.x > HERO_W + 4) c.x = -c.m.w - 4
  })
  st.birds.forEach(b => {
    b.x += b.v
    if (b.x < -12) {
      b.x = HERO_W + 20 + Math.floor(st.rnd() * 140)
      b.y = 58 + Math.floor(st.rnd() * 26)
    }
    b.f = (st.tick >> 2) & 1
  })
  st.bfs.forEach(b => {
    b.t++
    if (b.t % 24 === 0) {
      b.vx = (st.rnd() - 0.5) * 0.9
      b.vy = (st.rnd() - 0.5) * 0.6
    }
    b.x += b.vx
    b.y += b.vy
    if (b.x < 190) b.vx = Math.abs(b.vx)
    if (b.x > 372) b.vx = -Math.abs(b.vx)
    if (b.y < 140) b.vy = Math.abs(b.vy)
    if (b.y > 208) b.vy = -Math.abs(b.vy)
    b.f = (st.tick >> 1) & 1
  })
  st.parts.forEach(p => {
    const sway = st.conf.sway ? Math.sin((st.tick + p.ph) / 9) * st.conf.sway : 0
    p.x += p.vx + sway
    p.y += p.vy
    if (p.y > HERO_H + 2) {
      p.y = 42 + Math.floor(st.rnd() * 16)
      p.x = Math.floor(st.rnd() * HERO_W)
    }
    if (p.x < -2) p.x = HERO_W + 1
    if (p.x > HERO_W + 2) p.x = -1
  })
  if (st.stars.length) {
    if (!st.shoot && st.tick % 260 === 0) {
      st.shoot = { x: 200 + Math.floor(st.rnd() * 140), y: 58 + Math.floor(st.rnd() * 30) }
    } else if (st.shoot) {
      st.shoot.x -= 3
      st.shoot.y += 2
      if (st.shoot.y > 150 || st.shoot.x < 0) st.shoot = null
    }
  }
}

function drawHeroScene(ctx, img, mode, st) {
  const pal = HERO_PAL[mode]
  ctx.drawImage(img, 0, 0, HERO_W, HERO_H)

  // 星星（夜间）
  st.stars.forEach(s => {
    if ((st.tick + s.p) % 46 >= 30) return
    ctx.fillStyle = '#FFFFFF'
    ctx.fillRect(s.x, s.y, 1, 1)
    if (s.big) {
      ctx.fillRect(s.x - 1, s.y, 3, 1)
      ctx.fillRect(s.x, s.y - 1, 1, 3)
    }
  })
  if (st.shoot) {
    ctx.fillStyle = '#FFFFFF'
    for (let i = 0; i < 7; i++) ctx.fillRect(st.shoot.x + i, st.shoot.y - i, 1, 1)
  }

  // 云
  st.clouds.forEach(c => {
    const ox = Math.round(c.x)
    c.m.px.forEach(p => {
      ctx.fillStyle = p.shade ? pal.cloudShade : pal.cloud
      ctx.fillRect(ox + p.x, c.y + p.y, 1, 1)
    })
  })

  // 鸟
  st.birds.forEach(b => {
    const m = BIRD_FRAMES[b.f]
    ctx.fillStyle = pal.bird
    const ox = Math.round(b.x)
    for (let y = 0; y < m.length; y++) {
      for (let x = 0; x < m[y].length; x++) {
        if (m[y][x] === '#') ctx.fillRect(ox + x, b.y + y, 1, 1)
      }
    }
  })

  // 蝴蝶（白天）
  if (pal.bfA) {
    st.bfs.forEach(b => {
      const m = BFLY_FRAMES[b.f]
      ctx.fillStyle = b.f ? pal.bfB : pal.bfA
      const ox = Math.round(b.x)
      const oy = Math.round(b.y)
      for (let y = 0; y < m.length; y++) {
        for (let x = 0; x < m[y].length; x++) {
          if (m[y][x] === '#') ctx.fillRect(ox + x, oy + y, 1, 1)
        }
      }
    })
  }

  // 四季粒子（花瓣 / 落叶 / 雪）
  st.parts.forEach(p => {
    const flutter = st.conf.size > 1 && (st.tick + p.ph) % 6 < 3
    ctx.fillStyle = p.c
    ctx.fillRect(Math.round(p.x), Math.round(p.y), flutter ? 1 : st.conf.size, flutter ? st.conf.size : 1)
  })
}

/** 创建一个场景动画实例，返回 { stop, setPaused } */
export function createHeroScene(canvas, img, mode, opts = {}) {
  const ctx = canvas.getContext('2d')
  ctx.imageSmoothingEnabled = false
  const fx = opts.fx || 'none'
  const st = getHeroState(mode, fx)
  const reduce = window.matchMedia && window.matchMedia('(prefers-reduced-motion: reduce)').matches
  let paused = !!opts.paused || reduce
  let raf = 0
  let last = 0
  let acc = 0

  function frame(ts) {
    if (!paused) {
      if (!last) last = ts
      acc += ts - last
      last = ts
      while (acc >= HERO_TICK) {
        tickHeroState(st)
        acc -= HERO_TICK
      }
      drawHeroScene(ctx, img, mode, st)
    }
    raf = requestAnimationFrame(frame)
  }

  drawHeroScene(ctx, img, mode, st)
  raf = requestAnimationFrame(frame)

  return {
    stop() {
      cancelAnimationFrame(raf)
    },
    setPaused(v) {
      paused = v
      if (!v) last = 0
    }
  }
}

export const HERO_SIZE = { w: HERO_W, h: HERO_H }
