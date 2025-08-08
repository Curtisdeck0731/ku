import { createWebHistory, createRouter } from 'vue-router'

import Home from '../components/Home.vue'
import Service from '../components/Service.vue'
import Hr from '../components/Hr.vue'
import Ai from '../components/Ai.vue'
import EhrIntro from '../components/EhrIntro.vue'
import Contact from '../components/Contact.vue'
import Hire from '../components/Hire.vue'
import AboutIntro from '../components/AboutIntro.vue'
import News from '../components/News.vue'
import ContactUs from '../components/ContactUs.vue'
import JobSeek from '../components/JobSeek.vue'
import JobList from '../components/JobList.vue'
import JobDetail from '../components/JobDetail.vue'
import NewsDetail from '../components/NewsDetail.vue'

const routes = [
  { path: '/', name: 'home', component: Home },
  { path: '/service', name: 'service', component: Service },
  { path: '/hr', name: 'hr', component: Hr },
  { path: '/ai', name: 'ai', component: Ai },
  { path: '/ehr-intro', name: 'ehrIntro', component: EhrIntro },
  { path: '/contact', name: 'contact', component: Contact },
  { path: '/hire', name: 'hire', component: Hire },
  { path: '/about-intro', name: 'aboutIntro', component: AboutIntro },
  { path: '/news', name: 'news', component: News },
  { path: '/contact-us', name: 'contactUs', component: ContactUs },
  { path: '/job-seek', name: 'jobSeek', component: JobSeek },
  { path: '/job-list', name: 'jobList', component: JobList },
  { path: '/job-detail/:id', name: 'jobDetail', component: JobDetail },
  { path: '/news-detail/:id', name: 'newsDetail', component: NewsDetail },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

export default router
