<script setup>
import { onMounted, ref } from 'vue'
import myAxios from '@/plugins/myAxios'

const teamList = ref([
  // 示例（信息有点多，应该得过滤一下）
  {
    createTime: '2025-11-26',
    createUser: {
      avatarUrl:
        'https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTIB2IBicgK28cfshpaxkWQAcjWAdH6ic5OFQJw3YzjkjE4eibwmE3kkDvf3HIg6EUFRgnjrWBqAHtNUg/132',
      createTime: '2025-11-24',
      email: '30805011111@qq.com',
      gender: 0,
      id: 1,
      invitedCode: '000000',
      tags: '',
      telephone: '',
      updateTime: '',
      userAccount: '12345678',
      userRole: 0,
      userStatus: 0,
      username: 'hhh',
    },
    description: 'testTeam',
    expireTime: '',
    id: 1,
    maxNum: 2,
    name: 'testTeam',
    status: 0,
    updateTime: '',
    userId: 0,
    userList: [
      {
        avatarUrl:
          'https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTIB2IBicgK28cfshpaxkWQAcjWAdH6ic5OFQJw3YzjkjE4eibwmE3kkDvf3HIg6EUFRgnjrWBqAHtNUg/132',
        createTime: '2025-11-24',
        email: '30805011111@qq.com',
        gender: 0,
        id: 1,
        invitedCode: '000000',
        tags: '',
        telephone: '',
        updateTime: '',
        userAccount: '12345678',
        userRole: 0,
        userStatus: 0,
        username: 'hhh',
      },
    ],
  },
])

onMounted(async () => {
  const res = await myAxios.get('/team/list')
  if (res?.code === 0) {
    teamList.value = res.data
  }
})
</script>
<template>
  <van-cell v-for='team in teamList' center is-link :title="team.name" :value="team.description" :label="`队长: ${team.createUser.username}`" />
  <van-empty v-if="!teamList || teamList.length < 1" description="暂无推荐队伍" />
</template>
