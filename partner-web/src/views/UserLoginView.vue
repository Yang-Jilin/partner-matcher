<script setup>
import { ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import { showFailToast, showSuccessToast } from 'vant'
import router from '@/router'

const userAccount = ref('')
const userPassword = ref('')
const user = ref({})

const onLogin = async (values) => {
  console.log('login', values)
  user.value = await myAxios.post('/user/login', {
    userAccount: userAccount.value  ,
    userPassword: userPassword.value
  })
  .then(function (response) {
    console.log('login success', response);  
    return response.data
  })
  .catch(function (error) {
    console.log('login error', error);
    showFailToast('登录失败')
  });
  if (user) {
    console.log(user.value);
    showSuccessToast(`登录成功! ${user.value.username}`)
    router.replace('/')
  }
}

</script>
<template>
  <van-form @submit="onLogin">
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
    </van-cell-group>
    <div style="margin: 16px">
      <van-button round block type="primary" native-type="submit"> 登录 </van-button>
    </div>
  </van-form>
</template>
