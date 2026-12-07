import { defineStore } from 'pinia'
import { ref, computed, watch } from 'vue'
import { useThemeStore } from './theme'

/* 背景版本：四季 + 原始晴空（day/night 两套图） */
export const BACKGROUNDS = [
  { id: 'spring', label: '春', fx: 'petals', day: '/pixel/hero-spring.png', night: '/pixel/hero-spring-night.png' },
  { id: 'summer', label: '夏', fx: 'butterflies', day: '/pixel/hero-summer.png', night: '/pixel/hero-summer-night.png' },
  { id: 'autumn', label: '秋', fx: 'leaves', day: '/pixel/hero-autumn.png', night: '/pixel/hero-autumn-night.png' },
  { id: 'winter', label: '冬', fx: 'snow', day: '/pixel/hero-winter.png', night: '/pixel/hero-winter-night.png' },
  { id: 'day', label: '晴空', fx: 'butterflies', day: '/pixel/hero-day.png', night: '/pixel/hero-night.png' }
]

/* 自动轮播只在四季之间循环 */
const ROTATE_IDS = ['spring', 'summer', 'autumn', 'winter']

/** 轮播间隔（毫秒） */
export const ROTATE_INTERVAL = 8000

export const useSceneStore = defineStore(
  'scene',
  () => {
    const bgId = ref('spring')
    /** 是否自动轮播背景 */
    const auto = ref(true)
    /** 场景动画（云、鸟、粒子）是否开启 */
    const anim = ref(true)

    const themeStore = useThemeStore()

    const current = computed(() => BACKGROUNDS.find(b => b.id === bgId.value) || BACKGROUNDS[0])
    const src = computed(() => (themeStore.isDark ? current.value.night : current.value.day))
    const mode = computed(() => (themeStore.isDark ? 'night' : 'day'))
    const fx = computed(() => current.value.fx)

    let timer = null

    const next = () => {
      const i = ROTATE_IDS.indexOf(bgId.value)
      bgId.value = ROTATE_IDS[(i + 1) % ROTATE_IDS.length]
    }

    const stop = () => {
      if (timer) {
        clearInterval(timer)
        timer = null
      }
    }

    const start = () => {
      stop()
      if (!auto.value) return
      timer = setInterval(next, ROTATE_INTERVAL)
    }

    /** 手动选择背景：切换后重新计时，避免刚选完就被轮播顶掉 */
    const pick = id => {
      if (!BACKGROUNDS.some(b => b.id === id)) return
      bgId.value = id
      start()
    }

    const toggleAuto = () => {
      auto.value = !auto.value
    }

    const toggleAnim = () => {
      anim.value = !anim.value
    }

    watch(auto, start)

    return { bgId, auto, anim, current, src, mode, fx, next, pick, start, stop, toggleAuto, toggleAnim }
  },
  {
    persist: {
      pick: ['bgId', 'auto', 'anim']
    }
  }
)
