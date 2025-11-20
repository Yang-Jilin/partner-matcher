<script setup>
import { showFailToast, showSuccessToast } from 'vant'
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import myAxios from '@/plugins/myAxios'

// const user = {
//   id: 1,
//   username: 'YangJilin',
//   userAccount: 'yjl',
//   gender: '男',
//   telephone: '15312345678',
//   email: '3030303440@qq.com',
//   invitedCode: '250218',
//   avatarURL: 'https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTIB2IBicgK28cfshpaxkWQAcjWAdH6ic5OFQJw3YzjkjE4eibwmE3kkDvf3HIg6EUFRgnjrWBqAHtNUg/132',
//   createTime: new Date(),
// }

const user = ref()

onMounted(async () => {
  const res = await myAxios.get('/user/current')
  if (res.code === 0) {
    user.value = res.data
    showSuccessToast('获取用户信息成功')
  } else {
    showFailToast('获取用户信息失败')
  }
})

const router = useRouter()

const toEdit = (editKey, editName, currentValue) => {
  router.push({
    path: '/mine/edit',
    query: {
      editKey,
      editName,
      currentValue,
    },
  })
}
</script>
<template>
  <div v-if="user">
    <van-cell-group>
      <van-cell
        title="头像"
        :value="user.avatarUrl"
        is-link
        @click="toEdit('avatarUrl', '头像', user.avatarUrl)"
      >
        <img :src="user.avatarURL" width="48px" />
      </van-cell>
      <van-cell
        title="用户名"
        :value="user.username"
        is-link
        @click="toEdit('username', '用户名', user.username)"
      />
      <van-cell title="账号" :value="user.userAccount" />
      <van-cell
        title="性别"
        :value="user.gender"
        is-link
        @click="toEdit('gender', '性别', user.gender)"
      />
      <van-cell
        title="电话"
        :value="user.telephone"
        is-link
        @click="toEdit('telephone', '电话', user.telephone)"
      />
      <van-cell
        title="邮箱"
        :value="user.email"
        is-link
        @click="toEdit('email', '邮箱', user.email)"
      />
      <van-cell title="邀请码" :value="user.invitedCode" />
      <van-cell title="注册时间" :value="user.createTime" />
    </van-cell-group>
  </div>
  <div v-else>
    <van-empty description="请先登录..." />
  </div>
</template>
<style scope></style>
