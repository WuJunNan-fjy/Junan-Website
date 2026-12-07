<template>
  <div v-show="getShow" class="login-form">
    <div class="login-form__header">
      <h1>欢迎回来！</h1>
      <p>请输入您的账号信息</p>
    </div>
    <el-form
      ref="formLogin"
      :model="loginData.loginForm"
      :rules="LoginRules"
      label-position="top"
      size="large"
      @submit.prevent
    >
      <el-form-item label="用户名" prop="username">
        <el-input
          v-model="loginData.loginForm.username"
          placeholder="请输入用户名"
          @focus="handleTypingFocus"
          @blur="handleTypingBlur"
          @keyup.enter="getCode()"
        />
      </el-form-item>
      <el-form-item label="密码" prop="password">
        <el-input
          v-model="loginData.loginForm.password"
          :type="showPassword ? 'text' : 'password'"
          placeholder="••••••••"
          @keyup.enter="getCode()"
        >
          <template #suffix>
            <Icon
              :icon="showPassword ? 'ep:hide' : 'ep:view'"
              :size="18"
              class="login-form__eye"
              @click="showPassword = !showPassword"
            />
          </template>
        </el-input>
      </el-form-item>
      <div class="login-form__row">
        <el-checkbox v-model="loginData.loginForm.rememberMe">记住我</el-checkbox>
      </div>
      <el-button
        :loading="loginLoading"
        class="login-form__submit"
        type="primary"
        @click="getCode()"
      >
        {{ loginLoading ? '登录中...' : '登录' }}
      </el-button>
      <Verify
        v-if="loginData.captchaEnable === 'true'"
        ref="verify"
        :captchaType="captchaType"
        :imgSize="{ width: '400px', height: '200px' }"
        mode="pop"
        @success="handleLogin"
      />
    </el-form>
    <div class="login-form__alt">
      <el-link :underline="false" @click="setLoginState(LoginStateEnum.EMAIL)">邮箱登录</el-link>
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

defineOptions({ name: 'LoginForm' })

const formLogin = ref()
const { validForm } = useFormValid(formLogin)
const { setLoginState, getLoginState } = useLoginState()
const { currentRoute, push } = useRouter()
const permissionStore = usePermissionStore()
const redirect = ref<string>('')
const loginLoading = ref(false)
const verify = ref()
const captchaType = ref('blockPuzzle') // blockPuzzle 滑块 clickWord 点击文字 pictureWord 文字验证码
const showPassword = ref(false)

const getShow = computed(() => unref(getLoginState) === LoginStateEnum.LOGIN)

const LoginRules = {
  username: [required],
  password: [required]
}
const loginData = reactive({
  captchaEnable: import.meta.env.VITE_APP_CAPTCHA_ENABLE,
  tenantEnable: import.meta.env.VITE_APP_TENANT_ENABLE,
  loginForm: {
    tenantName: import.meta.env.VITE_APP_DEFAULT_LOGIN_TENANT || '',
    username: import.meta.env.VITE_APP_DEFAULT_LOGIN_USERNAME || '',
    password: import.meta.env.VITE_APP_DEFAULT_LOGIN_PASSWORD || '',
    captchaVerification: '',
    rememberMe: true // 默认记录我。如果不需要，可手动修改
  }
})

// 角色动画联动：输入状态 / 密码可见 / 密码长度
const handleTypingFocus = () => {
  loginAnimState.isTyping = true
}
const handleTypingBlur = () => {
  loginAnimState.isTyping = false
}
watch(
  () => loginData.loginForm.password,
  (val) => {
    loginAnimState.passwordLength = val ? val.length : 0
  },
  { immediate: true }
)
watch(showPassword, (val) => {
  loginAnimState.showPassword = val
})
watch(getShow, (val) => {
  if (!val) {
    showPassword.value = false
    loginAnimState.isTyping = false
    loginAnimState.showPassword = false
    loginAnimState.passwordLength = 0
  }
})
onUnmounted(() => {
  loginAnimState.isTyping = false
  loginAnimState.showPassword = false
  loginAnimState.passwordLength = 0
})

// 获取验证码
const getCode = async () => {
  // 情况一，未开启：则直接登录
  if (loginData.captchaEnable === 'false') {
    await handleLogin({})
  } else {
    // 情况二，已开启：则展示验证码；只有完成验证码的情况，才进行登录
    // 弹出验证码
    verify.value.show()
  }
}
// 获取租户 ID
const getTenantId = async () => {
  if (loginData.tenantEnable === 'true') {
    const res = await LoginApi.getTenantIdByName(loginData.loginForm.tenantName)
    authUtil.setTenantId(res)
  }
}
// 记住我
const getLoginFormCache = () => {
  const loginForm = authUtil.getLoginForm()
  if (loginForm) {
    loginData.loginForm = {
      ...loginData.loginForm,
      username: loginForm.username ? loginForm.username : loginData.loginForm.username,
      password: loginForm.password ? loginForm.password : loginData.loginForm.password,
      rememberMe: loginForm.rememberMe,
      tenantName: loginForm.tenantName ? loginForm.tenantName : loginData.loginForm.tenantName
    }
  }
}
// 根据域名，获得租户信息
const getTenantByWebsite = async () => {
  if (loginData.tenantEnable === 'true') {
    const website = location.host
    const res = await LoginApi.getTenantByWebsite(website)
    if (res) {
      loginData.loginForm.tenantName = res.name
      authUtil.setTenantId(res.id)
    }
  }
}
const loading = ref() // ElLoading.service 返回的实例
// 登录
const handleLogin = async (params: any) => {
  loginLoading.value = true
  try {
    await getTenantId()
    const data = await validForm()
    if (!data) {
      return
    }
    const loginDataLoginForm = { ...loginData.loginForm }
    loginDataLoginForm.captchaVerification = params.captchaVerification
    const res = await LoginApi.login(loginDataLoginForm)
    if (!res) {
      return
    }
    loading.value = ElLoading.service({
      lock: true,
      text: '正在加载系统中...',
      background: 'rgba(0, 0, 0, 0.7)'
    })
    if (loginDataLoginForm.rememberMe) {
      authUtil.setLoginForm(loginDataLoginForm)
    } else {
      authUtil.removeLoginForm()
    }
    authUtil.setToken(res)
    if (!redirect.value) {
      redirect.value = '/'
    }
    // 判断是否为SSO登录
    if (redirect.value.indexOf('sso') !== -1) {
      window.location.href = window.location.href.replace('/login?redirect=', '')
    } else {
      await push({ path: redirect.value || permissionStore.addRouters[0].path })
    }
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
onMounted(() => {
  getLoginFormCache()
  getTenantByWebsite()
  loginAnimState.passwordLength = loginData.loginForm.password ? loginData.loginForm.password.length : 0
  loginAnimState.showPassword = showPassword.value
})
</script>

<style lang="scss" scoped>
.login-form {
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

  &__eye {
    cursor: pointer;
    color: #a1a1aa;

    &:hover {
      color: #18181b;
    }
  }

  &__row {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 20px;

    :deep(.el-link) {
      font-size: 13px;
      font-weight: 500;
    }
  }

  &__submit {
    width: 100%;
  }

  &__alt {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 16px;
    margin-top: 24px;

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
