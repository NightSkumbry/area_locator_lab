<template>
  <PageHeader />
  <main class="auth-container">
    <div v-if="loading">
      Загрузка...
    </div>
    <div v-else-if="authenticated">
      <h2>User, {{ username }}</h2>
      <button @click="goToArea">Перейти в приложение</button>
      <button @click="logout">Выйти</button>
    </div>
    <div v-else>
      <LoginForm
        v-if="mode === 'login'"
        :initial-data="loginForm"
        :errors="errors"
        @submit="login"
        @switch="switchToRegister"
      />
      <RegisterForm
        v-else
        :initial-data="registerForm"
        :errors="errors"
        @submit="register"
        @switch="switchToLogin"
      />
    </div>
  </main>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import PageHeader from '@/components/layout/PageHeader.vue'
import LoginForm from '@/components/auth/LoginForm.vue'
import RegisterForm from '@/components/auth/RegisterForm.vue'

const router = useRouter()

const loading = ref(true)
const authenticated = ref(false)
const username = ref('')
const mode = ref('login')
const loginForm = ref({ username: '', password: '' })
const registerForm = ref({ username: '', password: '' })
const errors = ref({})

const clearErrors = () => {
  errors.value = {}
}

const switchToLogin = () => {
  mode.value = 'login'
  clearErrors()
}

const switchToRegister = () => {
  mode.value = 'register'
  clearErrors()
}

const handleErrors = (error) => {
  clearErrors()
  if (error.response?.data?.errors) {
    const errMap = {}
    error.response.data.errors.forEach(e => {
      errMap[e.field] = e.message
    })
    errors.value = errMap
  }
}

const login = async (data) => {
  try {
    const res = await axios.post('/api/auth/login', data, { withCredentials: true })
    checkAuth(res, data.username)
  } catch (err) {
    handleErrors(err)
  }
}

const register = async (data) => {
  try {
    const res = await axios.post('/api/auth/register', data, { withCredentials: true })
    checkAuth(res, data.username)
  } catch (err) {
    handleErrors(err)
  }
}

const logout = async () => {
  try {
    await axios.post('/api/auth/logout', {}, { withCredentials: true })
  } finally {
    authenticated.value = false
    username.value = ''
    mode.value = 'login'
    clearErrors()
  }
}

const goToArea = () => {
  router.push('/area')
}

const checkAuth = async (res, us) => {
  try {
    if (res.status === 200) {
      authenticated.value = true
      username.value = us
    } else {
      authenticated.value = false
    }
  } catch {
    authenticated.value = false
  } finally {
    loading.value = false
  }
}

const checkAuthOnLoad = async () => {
  try {
    const res = await axios.get('/api/auth/status', { withCredentials: true })
    if (res.status === 200 && res.data.authenticated) {
      authenticated.value = true
      username.value = res.data.username
    } else {
      authenticated.value = false
    }
  } catch {
    authenticated.value = false
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  checkAuthOnLoad()
})
</script>

<style scoped>
.auth-container {
  padding: 2rem;
  max-width: 400px;
  margin: 2rem auto;
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

button {
  padding: 0.5rem 1rem;
}
</style>