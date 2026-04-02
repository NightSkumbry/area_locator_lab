<template>
  <form @submit.prevent="onSubmit">
    <div>
      <input v-model="local.username" type="text" placeholder="Имя пользователя" />
      <div v-if="errors.username" class="error">{{ errors.username }}</div>
    </div>
    <div>
      <input v-model="local.password" type="password" placeholder="Пароль" />
      <div v-if="errors.password" class="error">{{ errors.password }}</div>
    </div>
    <button type="submit">Войти</button>
    <p>
      Нет аккаунта? <button type="button" @click="switchToRegister">Зарегистрироваться</button>
    </p>
  </form>
</template>

<script setup>
import { reactive } from 'vue'

const props = defineProps({
  initialData: Object,
  errors: Object
})
const emit = defineEmits(['submit', 'switch'])

const local = reactive({ ...props.initialData })

const onSubmit = () => {
  emit('submit', { ...local })
}

const switchToRegister = () => {
  emit('switch')
}
</script>

<style scoped>
.error {
  color: red;
  font-size: 0.875rem;
}

button {
  margin: 0.25rem;
}
</style>