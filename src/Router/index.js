import { createWebHashHistory, createRouter } from 'vue-router'

import Home from '../components/Home.vue'
import Service from '../components/Service.vue'
import About from '../components/About.vue'
import Hr from '../components/Hr.vue'
import Ai from '../components/Ai.vue'
import EhrIntro from '../components/EhrIntro.vue'
import Contact from '../components/Contact.vue'
import Hire from '../components/Hire.vue'
import AboutIntro from '../components/AboutIntro.vue'
import News from '../components/News.vue'
import ContactUs from '../components/ContactUs.vue'

const routes = [
  { path: '/', name: 'home', component: Home },
  { path: '/service', name: 'service', component: Service },
  { path: '/about', name: 'about', component: About },
  { path: '/hr', name: 'hr', component: Hr },
  { path: '/ai', name: 'ai', component: Ai },
  { path: '/ehr-intro', name: 'ehrIntro', component: EhrIntro },
  { path: '/contact', name: 'contact', component: Contact },
  { path: '/hire', name: 'hire', component: Hire },
  { path: '/about-intro', name: 'aboutIntro', component: AboutIntro },
  { path: '/news', name: 'news', component: News },
  { path: '/contact-us', name: 'contactUs', component: ContactUs },
]

const router = createRouter({
  history: createWebHashHistory(),
  routes,
})

export default router
