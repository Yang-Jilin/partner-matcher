<script setup>
import { onMounted, ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import { showFailToast, showSuccessToast } from 'vant'
import qs from 'qs'
import { useRouter } from 'vue-router'

const router = useRouter()
const userList = ref([])
const tags = []

onMounted(async () => {
  const userListData = await myAxios
    .get('/user/recommend', {
      params: {
        tagNameList: tags,
      },
      paramsSerializer: (params) => {
        return qs.stringify(params, { arrayFormat: 'repeat' })
      },
    })
    .then(function (response) {
      console.log('/user/recommend succeed', response)
      showSuccessToast('请求成功')
      return response.data
    })
    .catch(function (error) {
      console.log('/user/recommend error', error)
      showFailToast('请求失败')
    })
  console.log(userListData)

  if (userListData) {
    userListData.forEach((user) => {
      user.tags = JSON.parse(user.tags)
    })
    userList.value = userListData
  }
})
</script>
<template>
  <div>
    <van-search
      v-model="searchText"
      placeholder="请输入伙伴关键字"
      wrap-with-form
      @click-input="router.push('/search/partners')"
    />
    <van-cell v-for="user in userList" size="normal" center>
      <template #icon>
        <img :src="user.avatarUrl" width="48px" height="48px" />
      </template>
      <template #value>
        <span>用户名：{{ user.username }}</span>
        <br />
        <span>用户简介</span>
        <br />
        <van-tag type="primary" v-for="tag in user.tags" style="margin-right: 4px">{{
          tag
        }}</van-tag>
      </template>
    </van-cell>
    <div>
      <van-empty v-if="!userList || userList.length < 1" description="暂无推荐" />
    </div>
  </div>
</template>
