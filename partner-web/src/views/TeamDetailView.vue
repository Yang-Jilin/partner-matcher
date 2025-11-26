<script setup>
import { onMounted, ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import { useRoute } from 'vue-router'
import { showFailToast, showSuccessToast } from 'vant'

const route = useRoute()

const teamId = route.params.id
const team = ref({})

onMounted(async () => {
  const res = await myAxios.get('/team/detail', {
    params: {
      teamId: teamId,
    },
  })
  if (res?.code === 0) {
    team.value = res.data
  }
})

const joinTeam = async () => {
  const res = await myAxios.post('/team/join', {
    password: '',
    teamId: teamId,
  })
  if (res?.code === 0) {
    showSuccessToast('加入成功')
  } else {
    showFailToast(`加入失败, ${res.description}`)
  }
}
</script>
<template>
  <div>
    <div v-if="team">
      <van-cell-group>
        <van-cell title="队伍名" :value="team.name" />
        <van-cell title="描述" :value="team.description" />
        <van-cell title="最大人数" :value="team.maxNum" />
        <van-cell title="状态" :value="team.status" />
        <van-cell title="过期时间" :value="team.expireTime" />
        <van-cell title="队长" :value="team.createUser?.username" />
        <van-cell v-for="user in team.userList" title="队伍成员" :value="user.username" />
        
        <van-field v-model="password" type="password" label="密码" v-if="team.status === 2" :rules="[{ required: true, message: '加密队伍请填写密码' }]"/>
      </van-cell-group>
      <div style="max-width: 100vw; padding-left: 10px; padding-right: 10px">
        <van-button block type="primary" size="normal" @click="joinTeam">加入队伍</van-button>
      </div>
    </div>
    <div v-else>
      <van-empty description="队伍不在啦..." />
    </div>
  </div>
</template>
