<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()

const searchText = ref()

const activeIds = ref([])
const activeIndex = ref(0)

// 标签列表
const originTagList = [
  {
    text: '性别',
    children: [
      { text: '男', id: '男' },
      { text: '女', id: '女' },
    ],
  },
  {
    text: '年级',
    children: [
      { text: '大一', id: '大一' },
      { text: '大二', id: '大二' },
      { text: '大三', id: '大三' },
      { text: '大四', id: '大四' },
    ],
  },
  {
    text: '语言',
    children: [
      { text: 'java', id: 'java' },
      { text: 'c', id: 'c' },
      { text: 'python', id: 'python' },
      { text: 'c++', id: 'c++' },
    ],
  },
]

let tagList = ref(originTagList)

const doClose = (tag) => {
  activeIds.value = activeIds.value.filter((item) => {
    return item !== tag
  })
}

const onSearch = () => {
  console.log('search' + searchText.value)
  tagList.value = originTagList.map((parentTag) => {
    const tempChildren = [...parentTag.children]
    const tempParentTag = { ...parentTag }
    tempParentTag.children = tempChildren.filter((item) => item.text.includes(searchText.value))
    return tempParentTag
  })

  // 更新activeIndex
  const firstNonEmptyIndex = tagList.value.findIndex((parentTag) => parentTag.children.length > 0)
  if (firstNonEmptyIndex !== -1) {
    activeIndex.value = firstNonEmptyIndex
  }
}

const onCancel = () => {
  console.log('cancel')
  activeIds.value = []
  searchText.value = ''
  tagList.value = originTagList
}

const doSearchResult = () => {
  router.push({
    path: '/user/list',
    query: {
      tags: activeIds.value,
    },
  })
}
</script>

<template>
  <van-search
    v-model="searchText"
    placeholder="请输入搜索标签"
    wrap-with-form
    show-action
    action-text="清空"
    
    @search="onSearch"
    @cancel="onCancel"
  />

  <van-divider>已选</van-divider>

  <div v-if="activeIds.length !== 0">
    <van-tag v-for="tag in activeIds" type="primary" size="large" closeable @close="doClose(tag)">{{
      tag
    }}</van-tag>
  </div>
  <div v-else>请选择标签</div>

  <van-divider>未选</van-divider>

  <van-tree-select
    v-model:main-active-index="activeIndex"
    v-model:active-id="activeIds"
    :items="tagList"
  />

  <div style="max-width: 100vw; padding-left: 10px; padding-right: 10px">
    <van-button block type="primary" size="normal" @click="doSearchResult">搜索伙伴</van-button>
  </div>
</template>
