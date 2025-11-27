<script setup>
import { onMounted, ref } from 'vue'
import myAxios from '@/plugins/myAxios'
import dayjs from 'dayjs'
import { showSuccessToast } from 'vant'
import { useRoute, useRouter } from 'vue-router'

const show = ref(false)
const currentDate = ref([])
const currentTime = ref([])
const minDate = ref(new Date())
const router = useRouter()
const route = useRoute()
const teamId = route.params.id

const teamData = ref({
  description: '',
  expireTime: '',
  id: 0,
  maxNum: 0,
  name: '',
  password: '', 
  status: 0,
})

onMounted(async () => {
  // 获取本地时间
  const currentDateTime = dayjs().format('YYYY-MM-DD HH:mm:ss')
  const currentDateList = currentDateTime.split(' ')[0].split('-')
  const currentTimeList = currentDateTime.split(' ')[1].split(':')

  // 时间选择器需要的格式
  currentDate.value = [currentDateList[0], currentDateList[1] - 1, currentDateList[2]]
  currentTime.value = [currentTimeList[0], currentTimeList[1]]
  minDate.value = new Date(currentDateTime)

  const res = await myAxios.get('/team/detail', {
    params: {
      teamId: teamId,
    },
  })
  if (res?.code === 0) {
    teamData.value = res.data
  } else {
    teamData.value.expireTime = new Date(currentDateTime)
  }
})

const onConfirm = () => {
  let expireTimeStr = `${currentDate.value.join('-')} ${currentTime.value.join(':') + ':00'}`
  teamData.value.expireTime = expireTimeStr
  show.value = false
}

const onSubmit = async () => {
  const res = await myAxios.post('/team/update', teamData.value)
  if (res?.code === 0) {
    showSuccessToast('更新队伍成功')
    router.push({
      path: '/myteams',
      replace: true,
    })
  }
}
</script>
<template>
  <div>
    <van-form @submit="onSubmit">
      <van-cell-group inset>
        <van-field
          v-model="teamData.name"
          name="name"
          label="队伍名"
          placeholder="请输入队伍名"
          :rules="[{ required: true, message: '请填写队伍名' }]"
        />
        <van-field
          v-model="teamData.description"
          type="textarea"
          rows="4"
          autosize
          name="description"
          label="描述"
          placeholder="请输入队伍描述"
        />
        <van-field name="maxnum" label="队伍最大人数">
          <template #input>
            <van-stepper v-model="teamData.maxNum" min="2" max="20" />
          </template>
        </van-field>
        <van-field name="status" label="队伍状态">
          <template #input>
            <van-radio-group v-model="teamData.status" direction="horizontal">
              <van-radio :name="0">公开</van-radio>
              <van-radio :name="1">私密</van-radio>
              <van-radio :name="2">加密</van-radio>
            </van-radio-group>
          </template>
        </van-field>
        <van-field
          v-if="teamData.status === 2"
          v-model="teamData.password"
          name="password"
          label="密码"
          placeholder="请输入密码"
          :rules="[{ required: true, message: '请填写修改的密码' }]"
        />
        <!-- TODO 截止时间格式调整 -->
        <van-cell title="加入截止时间" :value="teamData.expireTime" @click="show = true" />
        <van-popup v-model:show="show" round position="bottom">
          <van-picker-group
            title="截止时间"
            :tabs="['选择日期', '选择时间']"
            @confirm="onConfirm"
            @cancel="show = false"
          >
            <van-date-picker v-model="currentDate" :min-date="minDate" />
            <van-time-picker v-model="currentTime" />
          </van-picker-group>
        </van-popup>
      </van-cell-group>
      <div style="margin: 16px">
        <van-button round block type="primary" native-type="submit"> 完成编辑 </van-button>
      </div>
    </van-form>
  </div>
</template>
