<template>
  <div class="login-page">
    <!-- 左栏：品牌 + 动画角色 -->
    <div class="login-page__left">
      <div class="login-page__stage">
        <AnimatedCharacters
          :is-typing="loginAnimState.isTyping"
          :show-password="loginAnimState.showPassword"
          :password-length="loginAnimState.passwordLength"
        />
      </div>
      <div class="login-page__legal">
        <span>隐私政策</span>
        <span>服务条款</span>
      </div>
      <div class="login-page__grid"></div>
      <div class="login-page__blob login-page__blob--1"></div>
      <div class="login-page__blob login-page__blob--2"></div>
    </div>
    <!-- 右栏：登录表单 -->
    <div class="login-page__right">
      <div class="login-page__center">
        <div class="login-page__form-wrap">
          <!-- 账号登录 -->
          <LoginForm />
          <!-- 邮箱登录 -->
          <EmailForm />
          <!-- 三方登录 -->
          <SSOLoginVue />
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { LoginForm, EmailForm, SSOLoginVue } from './components'
import AnimatedCharacters from './components/AnimatedCharacters.vue'
import { loginAnimState } from './components/useLogin'

defineOptions({ name: 'Login' })
</script>

<style lang="scss" scoped>
.login-page {
  // 登录页固定浅色 + 黑灰主色，覆盖 Element Plus 变量
  --el-color-primary: #18181b;
  --el-color-primary-light-3: #52525b;
  --el-color-primary-light-5: #a1a1aa;
  --el-color-primary-light-7: #d4d4d8;
  --el-color-primary-light-8: #e4e4e7;
  --el-color-primary-light-9: #f4f4f5;
  --el-color-primary-dark-2: #09090b;
  --el-bg-color: #ffffff;
  --el-bg-color-overlay: #ffffff;
  --el-fill-color-blank: #ffffff;
  --el-fill-color-light: #f4f4f5;
  --el-text-color-primary: #18181b;
  --el-text-color-regular: #3f3f46;
  --el-text-color-secondary: #71717a;
  --el-text-color-placeholder: #a1a1aa;
  --el-border-color: #e4e4e7;
  --el-border-color-light: #e4e4e7;
  --el-border-color-lighter: #f4f4f5;

  display: flex;
  height: 100vh;
  overflow: hidden;
  background: #fff;

  &__left {
    position: relative;
    display: none;
    flex-direction: column;
    justify-content: space-between;
    width: 50%;
    padding: 48px;
    overflow: hidden;
    color: #fff;
    background: linear-gradient(to bottom right, #9ca3af, #6b7280, #4b5563);

    @media (min-width: 1024px) {
      display: flex;
    }
  }

  &__stage {
    position: relative;
    z-index: 20;
    display: flex;
    flex: 1;
    align-items: flex-end;
    justify-content: center;
    min-height: 0;

    @media (max-width: 1440px) {
      :deep(.animated-characters) {
        transform: scale(0.9);
        transform-origin: bottom center;
      }
    }

    @media (max-width: 1200px) {
      :deep(.animated-characters) {
        transform: scale(0.78);
        transform-origin: bottom center;
      }
    }
  }

  &__legal {
    position: relative;
    z-index: 20;
    display: flex;
    gap: 32px;
    font-size: 13px;
    color: rgb(255 255 255 / 60%);
  }

  &__grid {
    position: absolute;
    inset: 0;
    background-image:
      linear-gradient(rgb(255 255 255 / 5%) 1px, transparent 1px),
      linear-gradient(90deg, rgb(255 255 255 / 5%) 1px, transparent 1px);
    background-size: 20px 20px;
    pointer-events: none;
  }

  &__blob {
    position: absolute;
    border-radius: 50%;
    filter: blur(60px);
    pointer-events: none;

    &--1 {
      top: 25%;
      right: 25%;
      width: 256px;
      height: 256px;
      background: rgb(255 255 255 / 10%);
    }

    &--2 {
      bottom: 25%;
      left: 25%;
      width: 384px;
      height: 384px;
      background: rgb(255 255 255 / 8%);
    }
  }

  &__right {
    display: flex;
    flex: 1;
    padding: 32px;
    overflow-x: hidden;
    overflow-y: auto;
    background: #fff;
  }

  &__center {
    width: 100%;
    max-width: 420px;
    margin: auto;
  }

  &__form-wrap {
    width: 100%;
  }

  // 输入框：48px 高、圆角、浅灰描边，聚焦黑描边
  :deep(.el-input__wrapper) {
    height: 48px;
    padding: 0 12px;
    background: #fff;
    border-radius: 10px;
    box-shadow: 0 0 0 1px var(--el-border-color) inset;

    &.is-focus {
      box-shadow: 0 0 0 1px #18181b inset;
    }
  }

  :deep(.el-input__inner) {
    height: 46px;
    color: #18181b;

    &::placeholder {
      color: #a1a1aa;
    }
  }

  // 主按钮：黑色圆角
  :deep(.el-button--primary) {
    height: 48px;
    font-size: 15px;
    font-weight: 500;
    background: #18181b;
    border-color: #18181b;
    border-radius: 10px;

    &:hover,
    &:focus {
      background: #3f3f46;
      border-color: #3f3f46;
    }
  }

  :deep(.el-form-item__label) {
    padding-bottom: 6px;
    font-size: 13px;
    font-weight: 500;
    color: #3f3f46;
  }

  :deep(.el-checkbox__label) {
    font-size: 13px;
    color: #3f3f46;
  }
}
</style>
