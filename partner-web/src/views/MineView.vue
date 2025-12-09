<script setup>
import { showFailToast, showSuccessToast } from 'vant'
import { computed, onMounted, ref } from 'vue'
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
//   avatarUrl: 'https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTIB2IBicgK28cfshpaxkWQAcjWAdH6ic5OFQJw3YzjkjE4eibwmE3kkDvf3HIg6EUFRgnjrWBqAHtNUg/132',
//   createTime: new Date(),
// }

const user = ref()

onMounted(async () => {
  const res = await myAxios.get('/user/current')
  if (res.code === 0) {
    user.value = res.data
    user.value.tags = JSON.parse(user.value.tags)
  } else {
    console.log('用户未登录')
  }
})

const genderDisplay = computed(() => {
  if (user.value.gender === 0) {
    return '男'
  } else if (user.value.gender === 1) {
    return '女'
  } else {
    return '未设置'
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

const toLogin = () => {
  router.push('/login')
}

const toRegister = () => {
  router.push('/register')
}

const logout = async () => {
  // 发送登出请求
  const res = await myAxios
    .post('/user/logout')
    .then(function (response) {
      console.log(response)
      return response
    })
    .catch(function (error) {
      console.log(error)
      showFailToast('退出登录失败')
    })
  // 登出成功重定向到首页
  if (res.code === 0) {
    showSuccessToast('成功退出登录')
    setTimeout(() => {
      router.replace('/')
    }, 500)
  }
}
</script>
<template>
  <div v-if="user" style="height: 100%; display: flex; flex-direction: column">
    <van-cell-group>
      <van-cell
        title="头像"
        :value="user.avatarUrl"
        is-link
        @click="toEdit('avatarUrl', '头像', user.avatarUrl)"
      >
        <img :src="user.avatarUrl" width="48px" />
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
        :value="genderDisplay"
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
      <van-cell title="标签" is-link @click="toEdit('tags', '标签', user.tags)"
        ><van-tag v-for="tag in user.tags" type="primary" style="margin-left: 5px;">{{ tag }}</van-tag></van-cell
      >
      <van-cell title="邀请码" :value="user.invitedCode" />
      <van-cell title="注册时间" :value="user.createTime" />
    </van-cell-group>

    <div style="max-width: 100vw; padding-left: 10px; padding-right: 10px">
      <van-button round block type="primary" size="normal" @click="logout">退出登录</van-button>
    </div>
  </div>
  <div v-else style="height: 100%; display: flex; flex-direction: column">
    <div style="flex: 1; display: flex; justify-content: center; align-items: center">
      <van-empty description="请先登录..." />
    </div>
    <div style="margin: 16px">
      <van-button round block type="primary" size="normal" @click="toLogin">去登录</van-button>
      <van-button
        round
        block
        type="primary"
        size="normal"
        @click="toRegister"
        style="margin-top: 16px"
        >去注册</van-button
      >
    </div>
  </div>
</template>
<style scope></style>
