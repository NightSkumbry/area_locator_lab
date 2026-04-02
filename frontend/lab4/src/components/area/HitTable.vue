
<template>
  <div class="table-container">
    <table>
      <thead>
        <tr>
          <th>X</th>
          <th>Y</th>
          <th>R</th>
          <th>Результат</th>
          <th>Время</th>
          <th>
            <button @click="onDeleteAll" title="Удалить всё">🗑️</button>
          </th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="hit in hits" :key="hit.id">
          <td>{{ parseFloat(hit.x.toFixed(4)) }}</td>
          <td>{{ parseFloat(hit.y.toFixed(4)) }}</td>
          <td>{{ hit.r }}</td>
          <td>{{ hit.hit ? 'Попадание' : 'Промах' }}</td>
          <td>{{ formatTime(hit.creationTime) }}</td>
          <td>
            <button @click="onDelete(hit.id)" title="Удалить">🗑️</button>
          </td>
        </tr>
      </tbody>
    </table>
    <div v-if="hits.length === 0" class="empty-table">
      Нет результатов
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  hits: Array
})
const emit = defineEmits(['select', 'delete', 'delete-all'])

const formatTime = (creationTime) => {
  if (!creationTime) return ''
  const date = new Date(creationTime)
  return date.toLocaleString()
}

const onDelete = (id) => emit('delete', id)
const onDeleteAll = () => emit('delete-all')
</script>

<style scoped>
.table-container {
  padding: 1rem;
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
}

th, td {
  padding: 0.5rem;
  text-align: center;
}

.empty-table {
  text-align: center;
  padding: 1rem;
  color: gray;
}
</style>