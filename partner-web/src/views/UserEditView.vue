<script setup>
import { onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import myAxios from '@/plugins/myAxios'
import { showFailToast, showSuccessToast } from 'vant'
import qs from 'qs'

const route = useRoute()
const router = useRouter()

const editUser = ref({
  editKey: route.query.editKey,
  editName: route.query.editName,
  currentValue: route.query.currentValue
}) 

const userId = ref()

onMounted(async () => {
  const res = await myAxios.get('/user/current')
  if (res.code === 0) {
    const user = res.data
    userId.value = user.id
  }
})

const onSubmit = async (values) => {
  console.log('onSubmit', values)

  const res = await myAxios.post('/user/update', {
    'id': userId.value,
    [editUser.value.editKey]: editUser.value.currentValue
  })
  
  if (res.code === 0 && res.data === true) {
    showSuccessToast('修改成功！')
    router.back()
  } else {
    showFailToast('修改失败')
  }
}

</script>
<template>
  <van-form @submit="onSubmit">
    <van-cell-group inset>
      <van-field
        v-model="editUser.currentValue"
        :name="editUser.editKey"
        :label="editUser.editName"
        :placeholder="`请输入${editUser.editName}`"
      />
    </van-cell-group>
    <div style="margin: 16px">
      <van-button round block type="primary" native-type="submit"> 提交 </van-button>
    </div>
  </van-form>
</template>
