<script setup>
import { onMounted, ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import { showFailToast } from 'vant'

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
  },
])
const searchText = ref()

onMounted(async () => {
  const res = await myAxios.get('/team/list')
  if (res?.code === 0) {
    teamList.value = res.data
  }
})

const onSearch = async () => {
  const res = await myAxios.get('/team/list', {
    params: {
      searchText: searchText.value,
    },
  })
  if (res?.code === 0) {
    teamList.value = res.data
  } else {
    showFailToast('没有找到相关队伍')
  }
}

const doClear = async () => {
  const res = await myAxios.get('/team/list')
  if (res?.code === 0) {
    teamList.value = res.data
  }
}
</script>
<template>
  <van-search
    v-model="searchText"
    placeholder="请输入队伍关键字"
    wrap-with-form
    show-action
    action-text="清空"
    @search="onSearch"
    @cancel="doClear"
  />
  <van-cell
    v-for="team in teamList"
    center
    is-link
    :to="`/team/detail/${team.id}`"
    :title="team.name"
    :value="team.description"
    :label="`队长: ${team.createUser.username}`"
  />
  <van-empty v-if="!teamList || teamList.length < 1" description="暂无推荐队伍" />
</template>
