import { createApp } from 'vue'
import { createPinia } from 'pinia'

import App from './App.vue'
import router from './router'
import { Search } from 'vant'
import 'vant/lib/index.css'
import { Tabbar, TabbarItem, NavBar, Icon } from 'vant'

const app = createApp(App)

app.use(createPinia())
app.use(router)
app.use(Search)
app.use(Tabbar)
app.use(TabbarItem)
app.use(NavBar)
app.use(Icon)

app.mount('#app')
