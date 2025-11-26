<script setup>
import { useRouter } from 'vue-router';

const router = useRouter()
const createTeam = () => {
  router.push('/team/add')
}

</script>
<template>
  <div>
    <div style="margin: 16px">
      <van-button round block type="primary" @click="createTeam"> 新建队伍 </van-button>
    </div>
  </div>
</template>
