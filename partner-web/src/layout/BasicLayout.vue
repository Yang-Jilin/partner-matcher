<script setup lang="ts">
import { ref } from 'vue'

const value = ref('')
const active = ref('首页')
</script>

<template>
  <van-nav-bar :title="active">
    <template #right>
      <van-icon name="search" size="18" />
    </template>
  </van-nav-bar>

  <div>
    <router-view />
  </div>
  
  <van-tabbar v-model="active" route>
    <van-tabbar-item to="/" name="首页" icon="home-o">首页</van-tabbar-item>
    <van-tabbar-item to="/partner" name="伙伴" icon="search">伙伴</van-tabbar-item>
    <van-tabbar-item to="/team" name="队伍" icon="friends-o">队伍</van-tabbar-item>
    <van-tabbar-item to="/mine" name="个人" icon="setting-o">个人</van-tabbar-item>
  </van-tabbar>
</template>

<style scoped></style>
