
<template>
  <form @submit.prevent="submit" class="hit-form">
    <div>
      <label>X:</label>
      <div class="radio-group">
        <label v-for="x in xValues" :key="x">
          <input type="radio" :value="x" v-model="formData.x" />
          {{ x }}
        </label>
      </div>
      <div v-if="fieldErrors.x" class="error">{{ fieldErrors.x }}</div>
    </div>

    <div>
      <label>Y:</label>
      <input v-model="formData.y" type="text" placeholder="от -3 до 3" />
      <div v-if="fieldErrors.y" class="error">{{ fieldErrors.y }}</div>
    </div>

    <div>
      <label>R:</label>
      <div class="radio-group">
        <label v-for="r in rValues" :key="r">
          <input
            type="radio"
            :value="r"
            v-model="formData.r"
            @change="onRChange(r)"
          />
          {{ r }}
        </label>
      </div>
      <div v-if="fieldErrors.r" class="error">{{ fieldErrors.r }}</div>
    </div>

    <button type="submit">Проверить</button>
  </form>
</template>

<script setup>
import { ref, reactive, watch } from 'vue'

const props = defineProps({
  errors: { type: Object, default: () => ({}) },
  currentR: { type: Number, default: 1 }
})

const emit = defineEmits(['submit', 'update:r'])

const xValues = [-3, -2, -1, 0, 1, 2, 3, 4, 5]
const rValues = [-3, -2, -1, 0, 1, 2, 3, 4, 5]

const formData = reactive({
  x: null,
  y: '',
  r: null
})


const localErrors = ref({})
const fieldErrors = ref({})

watch(() => [props.errors, localErrors.value], () => {
  fieldErrors.value = {
    ...localErrors.value,
    ...props.errors
  }
}, { immediate: true, deep: true })

const onRChange = (r) => {
  emit('update:r', r)
}

const clearLocalErrors = () => {
  localErrors.value = {}
}

const submit = () => {
  clearLocalErrors()

  let yNum = null
  if (formData.y === '' || formData.y === null) {
    localErrors.value.y = 'Y не может быть пустым'
    return
  } else {
    yNum = parseFloat(formData.y)
    if (isNaN(yNum)) {
      localErrors.value.y = 'Y должно быть числом'
      return
    }
  }

  if (formData.x === null) {
    localErrors.value.x = 'Выберите X'
    return
  }
  if (formData.r === null) {
    localErrors.value.r = 'Выберите R'
    return
  }

  const payload = {
    x: formData.x,
    y: yNum,
    r: formData.r
  }
  emit('submit', payload)
}
</script>

<style scoped>
.hit-form {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  padding: 1rem;
  max-width: 300px;
}

.radio-group {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
}

.error {
  color: red;
  font-size: 0.875rem;
  margin-top: 0.25rem;
}
</style>