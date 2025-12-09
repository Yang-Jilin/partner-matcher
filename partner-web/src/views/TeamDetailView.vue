<script setup>
import { onMounted, ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import { useRoute, useRouter } from 'vue-router'
import { showFailToast, showSuccessToast } from 'vant'

const route = useRoute()
const router = useRouter()

const teamId = route.params.id
const team = ref({})
const currentUser = ref({})
const isMember = ref(false)

onMounted(async () => {
  const res = await myAxios.get('/team/detail', {
    params: {
      teamId: teamId,
    },
  })
  if (res?.code === 0) {
    team.value = res.data
  }
  let resUser = await myAxios.get('/user/current')
  if (resUser?.code === 0) {
    currentUser.value = resUser.data
    checkIsTeamMember()
  } else {
    console.log('用户未登录')
    showFailToast('请先登录')
  }
})

const joinTeam = async () => {
  const res = await myAxios.post('/team/join', {
    password: '',
    teamId: teamId,
  })
  if (res?.code === 0) {
    showSuccessToast('加入成功')
    isMember.value = true
  } else {
    showFailToast(`加入失败, ${res.description}`)
  }
}

const editTeam = () => {
  router.push({
    name: 'teamedit',
    params: {
      id: teamId,
    },
  })
}

const quitTeam = async () => {
  const res = await myAxios.post('/team/quit', {
    teamId: teamId,
  })
  if (res?.code === 0) {
    showSuccessToast('退出队伍成功')
    isMember.value = false
    router.back()
  } else {
    showFailToast('退出队伍失败')
  }
}

const disbandTeam = async () => {
  const res = await myAxios.post('/team/disband', {
    teamId: teamId 
  })
  if (res?.code === 0) {
    showSuccessToast('解散队伍成功')
    router.back()
  } else {
    showFailToast('解散队伍失败')
  }
}

const checkIsTeamMember = () => {
  if (!team.value.userList || !Array.isArray(team.value.userList) || team.value.userList.length === 0 || !currentUser.value.id) {
    isMember.value = false
    return
  }
  const userList = team.value.userList
  for (let i = 0; i < userList.length; i++) {
    if (userList[i].id === currentUser.value.id) {
      isMember.value = true
      return
    }
  }
  isMember.value = false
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
      </van-cell-group>
      <div
        v-if="currentUser.id === team.createUser?.id"
        style="max-width: 100vw; padding-left: 10px; padding-right: 10px"
      >
        <van-button block type="primary" size="normal" @click="editTeam" style="margin-bottom: 10px"
          >编辑队伍</van-button
        >
        <van-button block type="primary" size="normal" @click="quitTeam" style="margin-bottom: 10px"
          >退出队伍</van-button
        >
        <van-button block type="primary" size="normal" @click="disbandTeam">解散队伍</van-button>
      </div>
      <div
        v-else-if="isMember"
        style="max-width: 100vw; padding-left: 10px; padding-right: 10px"
      >
        <van-button block type="primary" size="normal" @click="quitTeam" style="margin-bottom: 10px"
          >退出队伍</van-button
        >
      </div>
      <div v-else style="max-width: 100vw; padding-left: 10px; padding-right: 10px">
        <van-button block type="primary" size="normal" @click="joinTeam">加入队伍</van-button>
      </div>
    </div>
    <div v-else>
      <van-empty description="队伍不在啦..." />
    </div>
  </div>
</template>
