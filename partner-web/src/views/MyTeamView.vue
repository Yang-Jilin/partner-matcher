<script setup>
import { useRouter } from 'vue-router'
import { onMounted, ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import { showFailToast } from 'vant'

const router = useRouter()
const publicTeamList = ref([])
const privateTeamList = ref([])
const secretTeamList = ref([])
const user = ref({})
const active = ref('public')

onMounted(async () => {
  let res = await myAxios.get('/user/current')
  if (res.code === 0) {
    user.value = res.data
  } else {
    showFailToast('请先登录')
  }
  res = await myAxios.get('/team/list/my-teams')
  if (res?.code === 0) {
    for (let i = 0; i < res.data.length; i++) {
      let team = res.data[i]
      if (team.status === 0) publicTeamList.value.push(team)
      else if (team.status === 1) privateTeamList.value.push(team)
      else if (team.status === 2) secretTeamList.value.push(team)
    }
  } else {
    console.log('获取我的队伍信息失败')
  }

})

const createTeam = () => {
  router.push('/team/add')
}
</script>
<template>
  <div style="height: 100%; display: flex; flex-direction: column">
    <div>
      <van-tabs v-model:active="active">
        <van-tab title="公开" name="public">
          <van-cell v-if="publicTeamList && publicTeamList.length > 0"
            v-for="team in publicTeamList"
            center
            is-link
            :to="`/team/detail/${team.id}`"
            :title="team.name"
            :value="team.description"
            :label="`队长: ${team.createUser.username}`"
          />
          <van-empty v-else description="暂无公共队伍" />
        </van-tab>
        <van-tab title="私有" name="private">
          <van-cell v-if="privateTeamList && privateTeamList.length > 0"
            v-for="team in privateTeamList"
            center
            is-link
            :to="`/team/detail/${team.id}`"
            :title="team.name"
            :value="team.description"
            :label="`队长: ${team.createUser.username}`"
          />
          <van-empty v-else description="暂无私有队伍" />
        </van-tab>
        <van-tab title="加密" name="secret">
          <van-cell v-if="secretTeamList && secretTeamList.length > 0"
            v-for="team in secretTeamList"
            center
            is-link
            :to="`/team/detail/${team.id}`"
            :title="team.name"
            :value="team.description"
            :label="`队长: ${team.createUser.username}`"
          />
          <van-empty v-else description="暂无加密队伍" />
        </van-tab>
      </van-tabs>
    </div>
    <div style="margin: 16px; display: flex; flex-direction: column-reverse; height: 100%;">
      <van-button round block type="primary" @click="createTeam" > 新建队伍 </van-button>
    </div>
  </div>
</template>
