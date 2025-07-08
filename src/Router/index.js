import { createWebHashHistory, createRouter } from 'vue-router'

import Home from '../components/Home.vue'
import Service from '../components/Service.vue'
import About from '../components/About.vue'
import News from '../components/News.vue'
import Ai from '../components/Ai.vue'
import Ehr from '../components/Ehr.vue'
import Contact from '../components/Contact.vue'

const routes = [
  { path: '/', name: 'home', component: Home },
  { path: '/service', name: 'service', component: Service },
  { path: '/about', name: 'about', component: About },
  { path: '/news', name: 'news', component: News },
  { path: '/ai', name: 'ai', component: Ai },
  { path: '/ehr', name: 'ehr', component: Ehr },
  { path: '/contact', name: 'contact', component: Contact },
]

const router = createRouter({
  history: createWebHashHistory(),
  routes,
})

export default router
