<template>
  <div class="page">
    <div class="card">
      <div class="toolbar">
        <input v-model="keyword" placeholder="班级 / 专业" @keyup.enter="load" />
        <button class="btn" @click="load">查询</button>
        <button class="btn secondary" @click="openAdd">新增班级</button>
      </div>
      <table>
        <thead>
          <tr><th>ID</th><th>班级名称</th><th>所属专业</th><th>年级</th><th>操作</th></tr>
        </thead>
        <tbody>
          <tr v-for="c in list" :key="c.id">
            <td>{{ c.id }}</td>
            <td>{{ c.className }}</td>
            <td>{{ c.majorName }}</td>
            <td>{{ c.grade }}</td>
            <td>
              <button class="btn secondary" @click="openEdit(c)">编辑</button>
              <button class="btn danger" @click="onDelete(c.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="card" v-if="dialog">
      <div class="toolbar">
        <input v-model="form.className" placeholder="班级名称" />
        <select v-model="form.majorId">
          <option v-for="m in majors" :key="m.id" :value="m.id">{{ m.majorName }}</option>
        </select>
        <input v-model.number="form.grade" placeholder="年级" />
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
const majors = ref([])
const keyword = ref('')
const dialog = ref(false)
const form = ref({ id: null, className: '', majorId: null, grade: 2024 })

const load = async () => {
  const res = await request.get('/classes', { params: { keyword: keyword.value } })
  list.value = res.data
}
const loadMajors = async () => {
  const res = await request.get('/majors')
  majors.value = res.data
}
const openAdd = () => {
  form.value = { id: null, className: '', majorId: majors.value[0]?.id, grade: 2024 }
  dialog.value = true
}
const openEdit = c => {
  form.value = { ...c }
  dialog.value = true
}
const onSave = async () => {
  if (form.value.id) await request.put('/classes', form.value)
  else await request.post('/classes', form.value)
  dialog.value = false
  load()
}
const onDelete = async id => {
  if (confirm('确认删除该班级？')) {
    await request.delete('/classes/' + id)
    load()
  }
}
onMounted(() => { loadMajors(); load() })
</script>
