<!-- src/views/AreaView.vue -->
<template>
  <main class="area-view">
    <div class="top-bar">
      <button @click="goHome">На главную</button>
    </div>

    <div class="content">
      <HitForm
        :errors="formErrors"
        :current-r="currentR"
        @update:r="handleRChange"
        @submit="submitHit"
      />
      <CanvasWrapper :hits="hits" :current-r="currentR" @point-click="handleCanvasClick" />
      <HitTable
        :hits="hits"
        @delete="deleteHit"
        @delete-all="deleteAllHits"
      />
    </div>
  </main>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import HitForm from '@/components/area/HitForm.vue'
import CanvasWrapper from '@/components/area/CanvasWrapper.vue'
import HitTable from '@/components/area/HitTable.vue'

const router = useRouter()

const hits = ref([])
const currentR = ref(0)
const formErrors = ref({})

const goHome = () => router.push('/')

const loadAllHits = async () => {
  try {
    const res = await axios.get('/api/hits', { withCredentials: true })
    hits.value = res.data
    if (hits.value.length > 0) {
      currentR.value = hits.value[0].r
    }
  } catch (err) {
    if (!err.response?.status || err.response.status < 200 || err.response.status >= 300) {
      router.push('/')
    }
  }
}

const handleRChange = (newR) => {
  currentR.value = newR
}


const submitHit = async (data) => {
  formErrors.value = {}
  try {
    const response = await axios.post('/api/hits', data, { withCredentials: true })
    hits.value.push(response.data)
  } catch (err) {
    if (err.response?.status === 400 && err.response.data?.errors) {
      const errMap = {}
      err.response.data.errors.forEach(e => {
        errMap[e.field] = e.message
      })
      formErrors.value = errMap
    } else {
      console.error('Неизвестная ошибка:', err)
    }
  }
}

const deleteHit = async (id) => {
  try {
    await axios.delete(`/api/hits/${id}`, { withCredentials: true })
    const index = hits.value.findIndex(hit => hit.id === id)
    if (index !== -1) {
      hits.value.splice(index, 1)
    }
  } catch (err) {
    console.error('Ошибка удаления:', err)
  }
}

const handleCanvasClick = async ({ x, y, r }) => {
  formErrors.value = {}
  try {
    const payload = { x, y, r }
    const response = await axios.post('/api/hits/click', payload, { withCredentials: true })
    hits.value.push(response.data)
  } catch (err) {
    if (err.response?.status === 400 && err.response.data?.errors) {
      const errMap = {}
      err.response.data.errors.forEach(e => {
        errMap[e.field] = e.message
      })
      formErrors.value = errMap
    } else {
      console.error('Неизвестная ошибка:', err)
    }
  }
}

const deleteAllHits = async () => {
  try {
    await axios.delete('/api/hits', { withCredentials: true })
    hits.value = []
  } catch (err) {
    console.error('Ошибка массового удаления:', err)
  }
}

// onMounted(() => loadAllHits())
loadAllHits()
</script>

<style scoped>
.area-view {
  padding: 1rem;
}

.top-bar {
  margin-bottom: 1rem;
}

.content {
  display: grid;
  grid-template-columns: 300px 620px 1fr;
  gap: 2rem;
  align-items: start;
}

/* Планшетный режим: 886px - 1278px */
@media (max-width: 1279px) and (min-width: 886px) {
  .content {
    grid-template-columns: 1fr 1fr;
    grid-template-rows: auto auto;
    gap: 1.5rem;
  }

  /* Форма в первой колонке */
  :deep(.hit-form) {
    grid-column: 1;
    grid-row: 1;
  }

  /* Канвас во второй колонке */
  :deep(.canvas-container) {
    grid-column: 2;
    grid-row: 1;
  }

  /* Таблица под формой (первая колонка, второй ряд) */
  :deep(.table-container) {
    grid-column: 1;
    grid-row: 2;
  }
}

/* Мобильный режим: < 886px */
@media (max-width: 885px) {
  .content {
    grid-template-columns: 1fr;
    gap: 1rem;
  }

  :deep(.hit-form) {
    max-width: 100%;
  }
}
</style>