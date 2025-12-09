<script setup>
import { computed, onMounted, ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import { showFailToast, showSuccessToast } from 'vant'
import qs from 'qs'
import { useRouter } from 'vue-router'

const router = useRouter()
const userList = ref([])
const userMatchList = ref([])
const tags = []
const searchText = ref()
const checked = ref(false)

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
      return response.data
    })
    .catch(function (error) {
      console.log('/user/recommend error', error)
    })
  console.log(userListData)

  if (userListData) {
    userListData.forEach((user) => {
      user.tags = JSON.parse(user.tags)
    })
    userList.value = userListData
  }
})

const matchUsers = async () => {
  const res = await myAxios.get('/user/match', {
    params: {
      num: 5,
    },
  })
  if (res.code === 0) {
    console.log('匹配成功', res.data)
    userMatchList.value = res.data
    userMatchList.value.forEach((user) => {
      user.tags = JSON.parse(user.tags)
    })
  } else {
    console.log('匹配失败')
  }
}
</script>
<template>
  <div>
    <van-search
      v-model="searchText"
      placeholder="请输入伙伴关键字"
      wrap-with-form
      @click-input="router.push('/search/partners')"
    />
    <van-cell center title="开启最佳匹配模式">
      <template #right-icon>
        <van-switch v-model="checked" @change="matchUsers" size="18px" />
      </template>
    </van-cell>
    <div v-if="checked === false">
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
    </div>
    <div v-else>
      <van-cell v-for="user in userMatchList" size="normal" center>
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
    </div>
    <div>
      <van-empty v-if="!userList || userList.length < 1" description="暂无推荐" />
    </div>
  </div>
</template>
