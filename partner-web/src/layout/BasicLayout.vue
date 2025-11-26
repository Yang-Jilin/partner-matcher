<script setup lang="ts">
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const active = ref('伙伴推荐')

const onClickLeft = () => {
  router.back()
}
const onClickRight = () => {
  router.push('/search/partners')
}
</script>

<template>
  <div class="layout-container" style="height: 100vh; display: flex; flex-direction: column">
    <van-nav-bar
      :title="active"
      left-text="返回"
      left-arrow
      @click-left="onClickLeft"
      @click-right="onClickRight"
    >
      <template #right>
        <van-icon name="search" size="18" />
      </template>
    </van-nav-bar>

    <div class="content" style="padding-bottom: 50px">
      <router-view />
    </div>

    <van-tabbar v-model="active" route>
      <van-tabbar-item to="/recommend/partners" name="伙伴推荐" icon="home-o"
        >伙伴推荐</van-tabbar-item
      >
      <van-tabbar-item to="/recommend/teams" name="队伍推荐" icon="search"
        >队伍推荐</van-tabbar-item
      >
      <van-tabbar-item to="/myteams" name="我的队伍" icon="friends-o">我的队伍</van-tabbar-item>
      <van-tabbar-item to="/mine" name="个人中心" icon="setting-o">个人中心</van-tabbar-item>
    </van-tabbar>
  </div>
</template>
<style scoped>
.content {
  flex: 1;
  overflow-y: auto;
  padding-bottom: 50px;
}
</style>
