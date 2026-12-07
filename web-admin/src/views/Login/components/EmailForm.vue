<template>
  <div v-show="getShow" class="email-form">
    <div class="email-form__header">
      <h1>邮箱登录</h1>
      <p>输入邮箱地址，我们将发送验证码给您</p>
    </div>
    <el-form
      ref="formRef"
      :model="formData"
      :rules="rules"
      label-position="top"
      size="large"
      @submit.prevent
    >
      <el-form-item label="邮箱地址" prop="email">
        <el-input
          v-model="formData.email"
          placeholder="请输入邮箱地址"
          @focus="handleTypingFocus"
          @blur="handleTypingBlur"
          @keyup.enter="handleLogin"
        />
      </el-form-item>
      <el-form-item label="验证码" prop="code">
        <div class="email-form__code-row">
          <el-input
            v-model="formData.code"
            placeholder="请输入验证码"
            @focus="handleTypingFocus"
            @blur="handleTypingBlur"
            @keyup.enter="handleLogin"
          />
          <el-button
            class="email-form__send"
            :loading="sendLoading"
            :disabled="codeTimer > 0"
            @click="sendCode"
          >
            {{ codeTimer > 0 ? `${codeTimer}s 后重发` : '发送验证码' }}
          </el-button>
        </div>
      </el-form-item>
      <el-button
        :loading="loginLoading"
        class="email-form__submit"
        type="primary"
        @click="handleLogin"
      >
        {{ loginLoading ? '登录中...' : '使用验证码登录' }}
      </el-button>
    </el-form>
    <div class="email-form__back">
      <el-link :underline="false" @click="handleBackLogin">返回登录</el-link>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ElLoading } from 'element-plus'
import type { RouteLocationNormalizedLoaded } from 'vue-router'

import * as authUtil from '@/utils/auth'
import { usePermissionStore } from '@/store/modules/permission'
import * as LoginApi from '@/api/login'
import { LoginStateEnum, useFormValid, useLoginState, loginAnimState } from './useLogin'

defineOptions({ name: 'EmailForm' })

const message = useMessage()
const formRef = ref()
const { validForm } = useFormValid(formRef)
const { handleBackLogin, getLoginState } = useLoginState()
const { currentRoute, push } = useRouter()
const permissionStore = usePermissionStore()
const redirect = ref<string>('')
const loginLoading = ref(false)
const sendLoading = ref(false)
const codeTimer = ref(0)
let codeInterval: ReturnType<typeof setInterval> | undefined

const getShow = computed(() => unref(getLoginState) === LoginStateEnum.EMAIL)

const rules = {
  email: [required, { type: 'email', message: '邮箱格式不正确', trigger: 'blur' }],
  code: [required]
}
const formData = reactive({
  email: '',
  code: ''
})
const tenantEnable = import.meta.env.VITE_APP_TENANT_ENABLE
const tenantName = import.meta.env.VITE_APP_DEFAULT_LOGIN_TENANT || ''

// 角色动画联动：输入状态
const handleTypingFocus = () => {
  loginAnimState.isTyping = true
}
const handleTypingBlur = () => {
  loginAnimState.isTyping = false
}
watch(getShow, (val) => {
  if (!val) {
    loginAnimState.isTyping = false
  }
})
onUnmounted(() => {
  loginAnimState.isTyping = false
  if (codeInterval) {
    clearInterval(codeInterval)
  }
})

// 获取租户 ID
const getTenantId = async () => {
  if (tenantEnable === 'true') {
    const res = await LoginApi.getTenantIdByName(tenantName)
    authUtil.setTenantId(res)
  }
}

// 发送验证码
const sendCode = async () => {
  try {
    await formRef.value.validateField('email')
  } catch {
    return
  }
  sendLoading.value = true
  try {
    await getTenantId()
    await LoginApi.sendEmailCode({ email: formData.email })
    message.success('验证码已发送，请查收邮箱')
    // 设置倒计时
    codeTimer.value = 60
    codeInterval = setInterval(() => {
      codeTimer.value -= 1
      if (codeTimer.value <= 0) {
        clearInterval(codeInterval)
      }
    }, 1000)
  } finally {
    sendLoading.value = false
  }
}

// 登录
const loading = ref() // ElLoading.service 返回的实例
const handleLogin = async () => {
  const data = await validForm().catch(() => null)
  if (!data) {
    return
  }
  loginLoading.value = true
  try {
    await getTenantId()
    const res = await LoginApi.emailLogin({ email: formData.email, code: formData.code })
    if (!res) {
      return
    }
    loading.value = ElLoading.service({
      lock: true,
      text: '正在加载系统中...',
      background: 'rgba(0, 0, 0, 0.7)'
    })
    authUtil.setToken(res)
    if (!redirect.value) {
      redirect.value = '/'
    }
    await push({ path: redirect.value || permissionStore.addRouters[0].path })
  } finally {
    loginLoading.value = false
    loading.value?.close()
  }
}

watch(
  () => currentRoute.value,
  (route: RouteLocationNormalizedLoaded) => {
    redirect.value = route?.query?.redirect as string
  },
  {
    immediate: true
  }
)
</script>

<style lang="scss" scoped>
.email-form {
  &__header {
    margin-bottom: 40px;
    text-align: center;

    h1 {
      margin-bottom: 8px;
      font-size: 30px;
      font-weight: 700;
      letter-spacing: -0.02em;
      color: #18181b;
    }

    p {
      font-size: 14px;
      color: #71717a;
    }
  }

  :deep(.el-form-item) {
    margin-bottom: 20px;
  }

  &__code-row {
    display: flex;
    gap: 12px;
    width: 100%;

    .el-input {
      flex: 1;
    }
  }

  &__send {
    height: 48px;
    padding: 0 20px;
    font-size: 14px;
    color: #3f3f46;
    background: #f4f4f5;
    border: 1px solid #e4e4e7;
    border-radius: 10px;

    &:hover,
    &:focus {
      color: #18181b;
      background: #e4e4e7;
      border-color: #e4e4e7;
    }

    &.is-disabled {
      color: #a1a1aa;
      background: #f4f4f5;
      border-color: #e4e4e7;
    }
  }

  &__submit {
    width: 100%;
  }

  &__back {
    margin-top: 24px;
    text-align: center;

    :deep(.el-link) {
      font-size: 13px;
      color: #71717a;

      &:hover {
        color: #18181b;
      }
    }
  }
}
</style>
