import { createRouter, createWebHistory } from 'vue-router'
import PartnerRecommendView from '@/views/PartnerRecommendView.vue'
import TeamRecommendView from '@/views/TeamRecommendView.vue'
import MyTeamView from '@/views/MyTeamView.vue'
import MineView from '@/views/MineView.vue'
import PartnerSearchView from '@/views/PartnerSearchView.vue'
import UserEditView from '@/views/UserEditView.vue'
import SearchResultView from '@/views/SearchResultView.vue'
import UserLoginView from '@/views/UserLoginView.vue'
import TeamAddView from '@/views/TeamAddView.vue'
import TeamDetailView from '@/views/TeamDetailView.vue'
import TeamEditView from '@/views/TeamEditView.vue'
import UserRegisterView from '@/views/UserRegisterView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      redirect: '/recommend/partners',
    },
    {
      path: '/recommend/partners',
      name: 'partners-recommend',
      component: PartnerRecommendView,
    },
    {
      path: '/recommend/teams',
      name: 'teams-recommend',
      component: TeamRecommendView,
    },
    {
      path: '/team/detail/:id',
      name: '',
      component: TeamDetailView,
    },
    {
      path: '/myteams',
      name: 'myteams',
      component: MyTeamView,
    },
    {
      path: '/team/add',
      name: 'teamadd',
      component: TeamAddView,
    },
    {
      path: '/team/edit/:id',
      name: 'teamedit',
      component: TeamEditView,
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
      path: '/search/partners',
      component: PartnerSearchView,
    },
    {
      path: '/user/list',
      name: 'userlist',
      component: SearchResultView,
    },
    {
      path: '/login',
      name: 'userlogin',
      component: UserLoginView,
    },
    {
      path: '/register',
      name: 'userRegister',
      component: UserRegisterView,
    },
  ],
})

export default router
