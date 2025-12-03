import { createRouter, createWebHistory } from 'vue-router'
import ChatView from '../views/ChatView.vue'
import ImageView from '../views/ImageView.vue'

const routes = [
  {
    path: '/',
    name: 'Chat',
    component: ChatView
  },
  {
    path: '/images',
    name: 'Images',
    component: ImageView
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router