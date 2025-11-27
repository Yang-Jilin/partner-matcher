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
    showFailToast('用户未登录')
  }
  let resPublic = await myAxios.get('/team/list', {
    params: {
      userId: user.value.id,
    },
  })
  if (resPublic?.code === 0) {
    publicTeamList.value = resPublic.data
  } else {
    showFailToast('获取我的公共队伍信息失败')
  }
  let resPrivate = await myAxios.get('/team/list', {
    params: {
      userId: user.value.id,
      status: 1
    },
  })
  if (resPrivate?.code === 0) {
    privateTeamList.value = resPrivate.data
  } else {
    showFailToast('获取我的私有队伍信息失败')
  }
  let resSecret = await myAxios.get('/team/list', {
    params: {
      userId: user.value.id,
      status: 2
    },
  })
  if (resSecret?.code === 0) {
    secretTeamList.value = resSecret.data
  } else {
    showFailToast('获取我的私有队伍信息失败')
  }

  console.log(publicTeamList);
  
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
          <van-empty v-else description="暂无公共队伍" />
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
          <van-empty v-else description="暂无公共队伍" />
        </van-tab>
      </van-tabs>
    </div>
    <div style="margin: 16px">
      <van-button round block type="primary" @click="createTeam"> 新建队伍 </van-button>
    </div>
  </div>
</template>
