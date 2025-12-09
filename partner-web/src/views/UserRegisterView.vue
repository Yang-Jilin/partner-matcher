<script setup>
import { ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import { showFailToast, showSuccessToast } from 'vant'
import router from '@/router'

const userAccount = ref('')
const userPassword = ref('')
const checkPassword = ref('')
const invitedCode = ref('')
const userId = ref()

const onRegister = async (values) => {
  console.log('register', values)
  const res = await myAxios.post('/user/register', {
    userAccount: userAccount.value,
    userPassword: userPassword.value,
    checkPassword: checkPassword.value,
    invitedCode: invitedCode.value,
  })
  if (res.code === 0) {
    console.log('register success', res)
    userId.value = res.data
    if (userId) {
      console.log(userId.value)
      setTimeout(() => {
        router.replace('/login')
      }, 1000)
      showSuccessToast('注册成功!即将跳转到登录页')
    }
  } else {
    console.log('register error')
    showFailToast('注册失败')
  }
}
</script>
<template>
  <van-form @submit="onRegister">
    <van-cell-group inset>
      <van-field
        v-model="userAccount"
        name="userAccount"
        label="账号"
        placeholder="账号"
        :rules="[{ required: true, message: '请输入账号' }]"
      />
      <van-field
        v-model="userPassword"
        type="password"
        name="userPassword"
        label="密码"
        placeholder="密码"
        :rules="[{ required: true, message: '请输入密码' }]"
      />
      <van-field
        v-model="checkPassword"
        type="password"
        name="checkPassword"
        label="密码"
        placeholder="确认密码"
        :rules="[{ required: true, message: '请确认密码' }]"
      />
      <van-field v-model="invitedCode" name="checkPassword" label="邀请码" />
    </van-cell-group>
    <div style="margin: 16px">
      <van-button round block type="primary" native-type="submit"> 注册 </van-button>
    </div>
  </van-form>
</template>
