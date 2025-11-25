import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import PartnerView from '@/views/PartnerView.vue'
import TeamView from '@/views/TeamView.vue'
import MineView from '@/views/MineView.vue'
import SearchView from '@/views/SearchView.vue'
import UserEditView from '@/views/UserEditView.vue'
import SearchResultView from '@/views/SearchResultView.vue'
import UserLoginView from '@/views/UserLoginView.vue'
import TeamAddView from '@/views/TeamAddView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView,
    },
    {
      path: '/partner',
      name: 'partner',
      component: PartnerView,
    },
    {
      path: '/team',
      name: 'team',
      component: TeamView,
    },
    {
      path: '/team/add',
      name: 'teamadd',
      component: TeamAddView,
    },
    {
      path: '/mine',
      name: 'mine',
      component: MineView,
    },
    {
      path: '/mine/edit',
      name: 'useredit',
      component: UserEditView,
    },
    {
      path: '/search',
      name: 'search',
      component: SearchView
    },
    {
      path: '/user/list',
      name: 'userlist',
      component: SearchResultView
    },
    {
      path: '/login',
      name: 'userlogin',
      component: UserLoginView
    }
  ],
})

export default router
