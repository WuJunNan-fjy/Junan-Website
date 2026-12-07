<template>
  <div class="animated-characters">
    <!-- 紫色高矩形角色 - 后层 -->
    <div ref="purpleRef" class="ac-body ac-purple" :style="purpleBodyStyle">
      <div ref="purpleEyesRef" class="ac-eyes" :style="purpleEyesStyle" style="gap: 32px">
        <div
          v-for="i in 2"
          :key="i"
          class="ac-eye"
          :style="{ width: '18px', height: isPurpleBlinking ? '2px' : '18px' }"
        >
          <div v-if="!isPurpleBlinking" class="ac-pupil" :style="purplePupilStyle"></div>
        </div>
      </div>
    </div>
    <!-- 黑色高矩形角色 - 中层 -->
    <div ref="blackRef" class="ac-body ac-black" :style="blackBodyStyle">
      <div ref="blackEyesRef" class="ac-eyes" :style="blackEyesStyle" style="gap: 24px">
        <div
          v-for="i in 2"
          :key="i"
          class="ac-eye"
          :style="{ width: '16px', height: isBlackBlinking ? '2px' : '16px' }"
        >
          <div v-if="!isBlackBlinking" class="ac-pupil" :style="blackPupilStyle"></div>
        </div>
      </div>
    </div>
    <!-- 橙色半圆角色 - 前左 -->
    <div ref="orangeRef" class="ac-body ac-orange" :style="orangeBodyStyle">
      <div ref="orangeEyesRef" class="ac-eyes ac-eyes--fast" :style="orangeEyesStyle" style="gap: 32px">
        <div v-for="i in 2" :key="i" class="ac-pupil" :style="orangePupilStyle"></div>
      </div>
    </div>
    <!-- 黄色圆角角色 - 前右 -->
    <div ref="yellowRef" class="ac-body ac-yellow" :style="yellowBodyStyle">
      <div ref="yellowEyesRef" class="ac-eyes ac-eyes--fast" :style="yellowEyesStyle" style="gap: 24px">
        <div v-for="i in 2" :key="i" class="ac-pupil" :style="yellowPupilStyle"></div>
      </div>
      <div class="ac-mouth" :style="yellowMouthStyle"></div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import type { Ref } from 'vue'

const props = defineProps<{
  isTyping?: boolean
  showPassword?: boolean
  passwordLength?: number
}>()

const mouse = reactive({ x: 0, y: 0 })
const onMove = (e: MouseEvent) => {
  mouse.x = e.clientX
  mouse.y = e.clientY
}

const purpleRef = ref<HTMLElement | null>(null)
const blackRef = ref<HTMLElement | null>(null)
const orangeRef = ref<HTMLElement | null>(null)
const yellowRef = ref<HTMLElement | null>(null)
const purpleEyesRef = ref<HTMLElement | null>(null)
const blackEyesRef = ref<HTMLElement | null>(null)
const orangeEyesRef = ref<HTMLElement | null>(null)
const yellowEyesRef = ref<HTMLElement | null>(null)

const isPurpleBlinking = ref(false)
const isBlackBlinking = ref(false)
const isLookingAtEachOther = ref(false)
const isPurplePeeking = ref(false)

const showing = computed(() => (props.passwordLength || 0) > 0 && props.showPassword)
const hiding = computed(() => (props.passwordLength || 0) > 0 && !props.showPassword)

// 身体随鼠标轻微倾斜、脸部偏移
function bodyPos(el: HTMLElement | null) {
  if (!el) return { faceX: 0, faceY: 0, bodySkew: 0 }
  const rect = el.getBoundingClientRect()
  const deltaX = mouse.x - (rect.left + rect.width / 2)
  const deltaY = mouse.y - (rect.top + rect.height / 3)
  return {
    faceX: Math.max(-15, Math.min(15, deltaX / 20)),
    faceY: Math.max(-10, Math.min(10, deltaY / 30)),
    bodySkew: Math.max(-6, Math.min(6, -deltaX / 120))
  }
}
const purplePos = computed(() => bodyPos(purpleRef.value))
const blackPos = computed(() => bodyPos(blackRef.value))
const orangePos = computed(() => bodyPos(orangeRef.value))
const yellowPos = computed(() => bodyPos(yellowRef.value))

// 瞳孔跟随鼠标（强制方向优先）
function pupilStyle(
  eyesRef: Ref<HTMLElement | null>,
  size: number,
  maxDistance: number,
  force: { x: number; y: number } | null
) {
  let x = 0
  let y = 0
  if (force) {
    x = force.x
    y = force.y
  } else if (eyesRef.value) {
    const rect = eyesRef.value.getBoundingClientRect()
    const deltaX = mouse.x - (rect.left + rect.width / 2)
    const deltaY = mouse.y - (rect.top + rect.height / 2)
    const distance = Math.min(Math.sqrt(deltaX ** 2 + deltaY ** 2), maxDistance)
    const angle = Math.atan2(deltaY, deltaX)
    x = Math.cos(angle) * distance
    y = Math.sin(angle) * distance
  }
  return {
    width: `${size}px`,
    height: `${size}px`,
    transform: `translate(${x}px, ${y}px)`
  }
}

const purpleForce = computed(() =>
  showing.value
    ? isPurplePeeking.value
      ? { x: 4, y: 5 }
      : { x: -4, y: -4 }
    : isLookingAtEachOther.value
      ? { x: 3, y: 4 }
      : null
)
const blackForce = computed(() =>
  showing.value ? { x: -4, y: -4 } : isLookingAtEachOther.value ? { x: 0, y: -4 } : null
)
const sideForce = computed(() => (showing.value ? { x: -5, y: -4 } : null))

const purplePupilStyle = computed(() => pupilStyle(purpleEyesRef, 7, 5, purpleForce.value))
const blackPupilStyle = computed(() => pupilStyle(blackEyesRef, 6, 4, blackForce.value))
const orangePupilStyle = computed(() => pupilStyle(orangeEyesRef, 12, 5, sideForce.value))
const yellowPupilStyle = computed(() => pupilStyle(yellowEyesRef, 12, 5, sideForce.value))

const purpleBodyStyle = computed(() => ({
  height: props.isTyping || hiding.value ? '440px' : '400px',
  transform: showing.value
    ? 'skewX(0deg)'
    : props.isTyping || hiding.value
      ? `skewX(${purplePos.value.bodySkew - 12}deg) translateX(40px)`
      : `skewX(${purplePos.value.bodySkew}deg)`
}))
const purpleEyesStyle = computed(() => ({
  left: `${showing.value ? 20 : isLookingAtEachOther.value ? 55 : 45 + purplePos.value.faceX}px`,
  top: `${showing.value ? 35 : isLookingAtEachOther.value ? 65 : 40 + purplePos.value.faceY}px`
}))

const blackBodyStyle = computed(() => ({
  transform: showing.value
    ? 'skewX(0deg)'
    : isLookingAtEachOther.value
      ? `skewX(${blackPos.value.bodySkew * 1.5 + 10}deg) translateX(20px)`
      : props.isTyping || hiding.value
        ? `skewX(${blackPos.value.bodySkew * 1.5}deg)`
        : `skewX(${blackPos.value.bodySkew}deg)`
}))
const blackEyesStyle = computed(() => ({
  left: `${showing.value ? 10 : isLookingAtEachOther.value ? 32 : 26 + blackPos.value.faceX}px`,
  top: `${showing.value ? 28 : isLookingAtEachOther.value ? 12 : 32 + blackPos.value.faceY}px`
}))

const orangeBodyStyle = computed(() => ({
  transform: showing.value ? 'skewX(0deg)' : `skewX(${orangePos.value.bodySkew}deg)`
}))
const orangeEyesStyle = computed(() => ({
  left: `${showing.value ? 50 : 82 + orangePos.value.faceX}px`,
  top: `${showing.value ? 85 : 90 + orangePos.value.faceY}px`
}))

const yellowBodyStyle = computed(() => ({
  transform: showing.value ? 'skewX(0deg)' : `skewX(${yellowPos.value.bodySkew}deg)`
}))
const yellowEyesStyle = computed(() => ({
  left: `${showing.value ? 20 : 52 + yellowPos.value.faceX}px`,
  top: `${showing.value ? 35 : 40 + yellowPos.value.faceY}px`
}))
const yellowMouthStyle = computed(() => ({
  left: `${showing.value ? 10 : 40 + yellowPos.value.faceX}px`,
  top: `${showing.value ? 88 : 88 + yellowPos.value.faceY}px`
}))

// 随机眨眼
const timers: number[] = []
function scheduleBlink(setter: (v: boolean) => void) {
  timers.push(
    window.setTimeout(() => {
      setter(true)
      timers.push(
        window.setTimeout(() => {
          setter(false)
          scheduleBlink(setter)
        }, 150)
      )
    }, Math.random() * 4000 + 3000)
  )
}

// 开始输入时互相看一眼
let lookTimer: number | undefined
watch(
  () => props.isTyping,
  (val) => {
    if (lookTimer) window.clearTimeout(lookTimer)
    if (val) {
      isLookingAtEachOther.value = true
      lookTimer = window.setTimeout(() => {
        isLookingAtEachOther.value = false
      }, 800)
    } else {
      isLookingAtEachOther.value = false
    }
  },
  { immediate: true }
)

// 密码可见时紫色角色偷偷瞟
let peekTimer: number | undefined
function schedulePeek() {
  peekTimer = window.setTimeout(() => {
    isPurplePeeking.value = true
    peekTimer = window.setTimeout(() => {
      isPurplePeeking.value = false
      if (showing.value) schedulePeek()
    }, 800)
  }, Math.random() * 3000 + 2000)
}
watch(
  showing,
  (val) => {
    if (peekTimer) window.clearTimeout(peekTimer)
    if (val) {
      schedulePeek()
    } else {
      isPurplePeeking.value = false
    }
  },
  { immediate: true }
)

onMounted(() => {
  window.addEventListener('mousemove', onMove)
  scheduleBlink((v) => (isPurpleBlinking.value = v))
  scheduleBlink((v) => (isBlackBlinking.value = v))
})
onUnmounted(() => {
  window.removeEventListener('mousemove', onMove)
  timers.forEach((t) => window.clearTimeout(t))
  if (lookTimer) window.clearTimeout(lookTimer)
  if (peekTimer) window.clearTimeout(peekTimer)
})
</script>

<style lang="scss" scoped>
.animated-characters {
  position: relative;
  width: 550px;
  height: 400px;
}

.ac-body {
  position: absolute;
  bottom: 0;
  transition: all 0.7s ease-in-out;
  transform-origin: bottom center;
}

.ac-purple {
  left: 70px;
  width: 180px;
  background-color: #6c3ff5;
  border-radius: 10px 10px 0 0;
  z-index: 1;
}

.ac-black {
  left: 240px;
  width: 120px;
  height: 310px;
  background-color: #2d2d2d;
  border-radius: 8px 8px 0 0;
  z-index: 2;
}

.ac-orange {
  left: 0;
  width: 240px;
  height: 200px;
  background-color: #ff9b6b;
  border-radius: 120px 120px 0 0;
  z-index: 3;
}

.ac-yellow {
  left: 310px;
  width: 140px;
  height: 230px;
  background-color: #e8d754;
  border-radius: 70px 70px 0 0;
  z-index: 4;
}

.ac-eyes {
  position: absolute;
  display: flex;
  transition: all 0.7s ease-in-out;

  &--fast {
    transition: all 0.2s ease-out;
  }
}

.ac-eye {
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  background-color: #fff;
  border-radius: 50%;
  transition: all 0.15s;
}

.ac-pupil {
  background-color: #2d2d2d;
  border-radius: 50%;
  transition: transform 0.1s ease-out;
}

.ac-mouth {
  position: absolute;
  width: 80px;
  height: 4px;
  background-color: #2d2d2d;
  border-radius: 9999px;
  transition: all 0.2s ease-out;
}
</style>
