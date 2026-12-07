import { defineStore } from 'pinia'
import { ref, watch } from 'vue'

/* 白天（浅色主题）时段：6:00 ~ 18:00，其余时间走深色主题 */
const DAY_START = 6
const DAY_END = 18

const isDaytime = (d = new Date()) => {
  const h = d.getHours()
  return h >= DAY_START && h < DAY_END
}

export const useThemeStore = defineStore(
  'theme',
  () => {
    // 'auto'（按真实时间自动昼夜）| 'light' | 'dark'
    const mode = ref('auto')
    const isDark = ref(false)
    let clock = null

    const applyTheme = () => {
      const dark = mode.value === 'dark' || (mode.value === 'auto' && !isDaytime())
      isDark.value = dark
      const root = document.documentElement
      root.classList.toggle('dark', dark)
      root.dataset.dark = dark ? '1' : '0'
    }

    /* 自动模式下每分钟复查一次，跨过 6 点 / 18 点时自动换肤 */
    const startClock = () => {
      if (clock) return
      clock = setInterval(() => {
        if (mode.value === 'auto') applyTheme()
      }, 60_000)
    }

    const toggle = () => {
      mode.value = isDark.value ? 'light' : 'dark'
    }

    const setAuto = () => {
      mode.value = 'auto'
    }

    watch(mode, applyTheme, { immediate: true })

    return { mode, isDark, applyTheme, startClock, toggle, setAuto }
  },
  {
    persist: {
      pick: ['mode']
    }
  }
)
