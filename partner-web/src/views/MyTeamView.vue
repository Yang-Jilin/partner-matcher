<script setup>
import { useRouter } from 'vue-router';
import { ref } from 'vue';

const router = useRouter()
const teamList = ref([])

const createTeam = () => {
  router.push('/team/add')
}

</script>
<template>
  <div style="height: 100%; display: flex; flex-direction: column;">
    <div style="flex: 1; display: flex; justify-content: center; align-items: center;">
      <van-empty v-if="!teamList || teamList.length < 1" description="暂无推荐"/>
    </div>
    <div style="margin: 16px;">
      <van-button round block type="primary" @click="createTeam"> 新建队伍 </van-button>
    </div>
  </div>
</template>
