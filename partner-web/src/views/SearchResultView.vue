<script setup>
import { ref } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()

const { tags } = route.query

const mockUser = {
  id: 12345,
  username: 'yjl',
  userAccount: '333000',
  gender: 0,
  telephone: '13234567890',
  email: '2030403440@qq.com',
  invitedCode: '250218',
  avatarUrl: 'https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTIB2IBicgK28cfshpaxkWQAcjWAdH6ic5OFQJw3YzjkjE4eibwmE3kkDvf3HIg6EUFRgnjrWBqAHtNUg/132',
  tags: ['java', 'python', '打工人'],
  createTime: new Date(),
}

const userList = ref([mockUser, mockUser, mockUser])

</script>
<template>
  <van-cell v-for="user in userList" size="normal" center>
    <template #icon>
      <img :src="user.avatarUrl" width="48px" height="48px">
    </template>
    <template #value>
      <span>用户名：{{ user.username }}</span>
      <br/>
      <span>用户简介</span>
      <br/>
      <van-tag type="primary" v-for="tag in user.tags" style="margin-right: 4px;">{{tag}}</van-tag>
    </template>
  </van-cell>
  
</template>
<style></style>