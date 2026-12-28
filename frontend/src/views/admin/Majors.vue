<template>
  <div class="page">
    <div class="card">
      <div class="toolbar">
        <button class="btn secondary" @click="openAdd">新增专业</button>
      </div>
      <table>
        <thead>
          <tr><th>ID</th><th>专业名称</th><th>所属院系</th><th>操作</th></tr>
        </thead>
        <tbody>
          <tr v-for="m in list" :key="m.id">
            <td>{{ m.id }}</td>
            <td>{{ m.majorName }}</td>
            <td>{{ m.department }}</td>
            <td>
              <button class="btn secondary" @click="openEdit(m)">编辑</button>
              <button class="btn danger" @click="onDelete(m.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="card" v-if="dialog">
      <div class="toolbar">
        <input v-model="form.majorName" placeholder="专业名称" />
        <input v-model="form.department" placeholder="所属院系" />
        <button class="btn" @click="onSave">保存</button>
        <button class="btn secondary" @click="dialog = false">取消</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../../api/request'

const list = ref([])
const dialog = ref(false)
const form = ref({ id: null, majorName: '', department: '' })

const load = async () => {
  const res = await request.get('/majors')
  list.value = res.data
}

const openAdd = () => {
  form.value = { id: null, majorName: '', department: '' }
  dialog.value = true
}
const openEdit = m => {
  form.value = { ...m }
  dialog.value = true
}
const onSave = async () => {
  if (form.value.id) await request.put('/majors', form.value)
  else await request.post('/majors', form.value)
  dialog.value = false
  load()
}
const onDelete = async id => {
  if (confirm('确认删除该专业？')) {
    await request.delete('/majors/' + id)
    load()
  }
}
onMounted(load)
</script>
