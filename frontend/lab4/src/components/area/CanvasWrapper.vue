
<template>
  <div class="canvas-container" ref="containerRef">
    <canvas ref="backgroundRef" id="background" width="600" height="600"></canvas>
    <canvas
      ref="foregroundRef"
      id="foreground"
      width="600"
      height="600"
      style="position: absolute; top: 0; left: 0;"
      @click="handleCanvasClick"
    ></canvas>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { drawArea, init, getScale } from '@/assets/area.js'

const props = defineProps({
  hits: Array,
  currentR: Number
})
const emit = defineEmits(['point-click'])

const backgroundRef = ref(null)
const foregroundRef = ref(null)

const draw = () => {
  if (typeof drawArea === 'function') {
    drawArea(
      props.hits,
      props.currentR
    )
  }
}

const handleCanvasClick = (event) => {
  const canvas = foregroundRef.value
  if (!canvas) return

  const rect = canvas.getBoundingClientRect()
  const x = event.clientX - rect.left
  const y = event.clientY - rect.top

  const R = props.currentR
  const canvasSize = 600
  const scale = getScale()

  const dx = x - canvasSize/2
  const dy = canvasSize/2 - y

  const localX = dx / scale
  const localY = dy / scale
  console.log({ x: localX, y: localY, r: R })

  emit('point-click', { x: localX, y: localY, r: R })
}

onMounted(() => {
  init(backgroundRef.value, foregroundRef.value)
  draw()
})

watch(() => [props.hits, props.currentR], draw, { deep: true })
</script>

<style scoped>
.canvas-container {
  position: relative;
  width: 600px;
  height: 600px;
}
</style>