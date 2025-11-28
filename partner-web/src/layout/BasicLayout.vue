<script setup lang="ts">
import { ref } from 'vue'

const active = ref('伙伴推荐')

</script>

<template>
  <div class="layout-container" style="height: 100vh; display: flex; flex-direction: column">
    <van-nav-bar
      :title="active"
    >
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
