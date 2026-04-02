import { createRouter, createWebHistory } from 'vue-router'
import AuthView from '@/views/AuthView.vue'
import AreaView from '@/views/AreaView.vue'

const routes = [
  { path: '/', component: AuthView },
  { path: '/area', component: AreaView }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router