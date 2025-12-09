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
  currentValue: route.query.currentValue,
})

const userId = ref(null)
const user = ref(null)
const isLoading = ref(false)
const tagOptions = ref([
  { text: 'java', id: 'java' },
  { text: 'python', id: 'python' },
  { text: 'c++', id: 'c++' },
  { text: 'javascript', id: 'javascript' },
  { text: 'vue', id: 'vue' },
  { text: 'react', id: 'react' },
  { text: 'spring', id: 'spring' },
  { text: 'mysql', id: 'mysql' },
  { text: 'redis', id: 'redis' },
])

onMounted(async () => {
  isLoading.value = true
  const res = await myAxios.get('/user/current')
  if (res.code === 0) {
    user.value = res.data
    // 确保标签是数组格式
    if (typeof user.value.tags === 'string') {
      user.value.tags = JSON.parse(user.value.tags)
    }
    userId.value = user.value.id
    // 如果是标签编辑，使用当前用户的标签
    if (editUser.value.editKey === 'tags') {
      editUser.value.currentValue = [...user.value.tags]
    }
  } else {
    console.log('获取用户信息失败')
    router.back()
  }
  isLoading.value = false
})

const onSubmit = async (values) => {
  if (isLoading.value) return
  console.log('onSubmit', values)

  let submitData = {
    id: userId.value,
  }

  // 处理不同类型的字段
  if (editUser.value.editKey === 'tags') {
    // 标签需要转换为 JSON 字符串
    submitData[editUser.value.editKey] = JSON.stringify(editUser.value.currentValue)
  } else if (editUser.value.editKey === 'gender') {
    // 性别需要转换为数字
    submitData[editUser.value.editKey] = parseInt(editUser.value.currentValue)
  } else {
    // 其他字段直接使用当前值
    submitData[editUser.value.editKey] = editUser.value.currentValue
  }

  console.log('提交数据:', submitData)

  const res = await myAxios.post('/user/update', submitData)

  if (res.code === 0 && res.data === true) {
    showSuccessToast('修改成功！')
    router.back()
  } else {
    showFailToast('修改失败')
  }
}

// 标签选择相关方法
const onTagToggle = (tag) => {
  if (!editUser.value.currentValue) {
    editUser.value.currentValue = []
  }

  const index = editUser.value.currentValue.indexOf(tag.id)
  if (index > -1) {
    // 移除标签
    editUser.value.currentValue.splice(index, 1)
  } else {
    // 添加标签
    editUser.value.currentValue.push(tag.id)
  }
}
</script>
<template>
  <div v-if="isLoading" style="text-align: center; padding: 20px">
    <van-loading size="24px">加载中...</van-loading>
  </div>
  <van-form v-else @submit="onSubmit">
    <van-cell-group inset>
      <!-- 性别编辑使用单选按钮 -->
      <van-field
        v-if="editUser.editKey === 'gender'"
        :name="editUser.editKey"
        :label="editUser.editName"
      >
        <template #input>
          <van-radio-group v-model="editUser.currentValue" direction="horizontal">
            <van-radio name="0">男</van-radio>
            <van-radio name="1">女</van-radio>
          </van-radio-group>
        </template>
      </van-field>
      <!-- 标签编辑 -->
      <van-field
        v-else-if="editUser.editKey === 'tags'"
        :name="editUser.editKey"
        :label="editUser.editName"
      >
        <template #input>
          <div style="width: 100%">
            <van-space wrap style="margin-bottom: 10px;">
              <van-tag
                v-for="tag in editUser.currentValue"
                :key="tag"
                closeable
                type="primary"
                @close="onTagToggle({ id: tag })"
                style="margin-bottom: 5px"
              >
                {{ tag }}
              </van-tag>
            </van-space>

            <van-divider>可选标签</van-divider>

            <van-space wrap>
              <van-tag
                v-for="tag in tagOptions"
                :key="tag.id"
                :type="
                  editUser.currentValue && editUser.currentValue.includes(tag.id)
                    ? 'primary'
                    : 'default'
                "
                :plain="!(editUser.currentValue && editUser.currentValue.includes(tag.id))"
                @click="onTagToggle(tag)"
                style="margin-bottom: 5px; cursor: pointer"
              >
                {{ tag.text }}
              </van-tag>
            </van-space>
          </div>
        </template>
      </van-field>
      <van-field
        v-else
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
