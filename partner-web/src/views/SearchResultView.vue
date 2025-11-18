<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import myAxios from '@/plugins/myAxios'
import { showFailToast, showSuccessToast } from 'vant'
import qs from 'qs'

const route = useRoute()

const { tags } = route.query
const userList = ref([])

onMounted(async () => {
  const userListData = await myAxios
    .get('/user/search/tags', {
      params: {
        tagNameList: tags,
      },
      paramsSerializer: (params) => {
        return qs.stringify(params, { arrayFormat: 'repeat' })
      },
    })
    .then(function (response) {
      console.log('/user/search/tags succeed', response)
      showSuccessToast('请求成功')
      return response.data?.data
    })
    .catch(function (error) {
      console.log('/user/search/tags error', error)
      showFailToast('请求失败')
    })
  console.log(userListData)

  if (userListData) {
    userListData.forEach((user) => {
      if (user.tags) {
        user.tags = JSON.parse(user.tags)
      }
    })
    userList.value = userListData
  }
})

const mockUser = {
  id: 12345,
  username: 'yjl',
  userAccount: '333000',
  gender: 0,
  telephone: '13234567890',
  email: '2030403440@qq.com',
  invitedCode: '250218',
  avatarURL:
    'https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTIB2IBicgK28cfshpaxkWQAcjWAdH6ic5OFQJw3YzjkjE4eibwmE3kkDvf3HIg6EUFRgnjrWBqAHtNUg/132',
  tags: ['java', 'python', '打工人'],
  createTime: new Date(),
}
</script>
<template>
  <van-cell v-for="user in userList" size="normal" center>
    <template #icon>
      <img :src="user.avatarURL" width="48px" height="48px" />
    </template>
    <template #value>
      <span>用户名：{{ user.username }}</span>
      <br />
      <span>用户简介</span>
      <br />
      <van-tag type="primary" v-for="tag in user.tags" style="margin-right: 4px">{{ tag }}</van-tag>
    </template>
  </van-cell>
  <van-empty v-if="!userList || userList.length < 1" description="搜索伙伴不存在"/>
</template>
<style></style>
