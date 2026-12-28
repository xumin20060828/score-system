<template>
  <div class="page">
    <div class="card">
      <div class="toolbar">
        <input v-model="keyword" placeholder="课程编号 / 名称" @keyup.enter="load" />
        <button class="btn" @click="load">查询</button>
        <button class="btn secondary" @click="openAdd">新增课程</button>
      </div>
      <table>
        <thead>
          <tr><th>ID</th><th>课程编号</th><th>课程名称</th><th>学分</th><th>学时</th><th>授课教师</th><th>学期</th><th>操作</th></tr>
        </thead>
        <tbody>
          <tr v-for="c in list" :key="c.id">
            <td>{{ c.id }}</td>
            <td>{{ c.courseCode }}</td>
            <td>{{ c.courseName }}</td>
            <td>{{ c.credit }}</td>
            <td>{{ c.hours }}</td>
            <td>{{ c.teacherName || '-' }}</td>
            <td>{{ c.term }}</td>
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
        <input v-model="form.courseCode" placeholder="课程编号" />
        <input v-model="form.courseName" placeholder="课程名称" />
        <input v-model.number="form.credit" placeholder="学分" />
        <input v-model.number="form.hours" placeholder="学时" />
        <select v-model="form.teacherId">
          <option v-for="t in teachers" :key="t.id" :value="t.id">{{ t.realName }}</option>
        </select>
        <input v-model="form.term" placeholder="学期" />
      </div>
      <div class="toolbar">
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
const teachers = ref([])
const keyword = ref('')
const dialog = ref(false)
const form = ref({ id: null, courseCode: '', courseName: '', credit: 4, hours: 64, teacherId: null, term: '2026-2027-1' })

const load = async () => {
  const res = await request.get('/courses', { params: { keyword: keyword.value, page: 1, size: 50 } })
  list.value = res.data.records
}
const loadTeachers = async () => {
  const res = await request.get('/users/teachers')
  teachers.value = res.data
}
const openAdd = () => {
  form.value = { id: null, courseCode: '', courseName: '', credit: 4, hours: 64, teacherId: teachers.value[0]?.id, term: '2026-2027-1' }
  dialog.value = true
}
const openEdit = c => {
  form.value = { ...c }
  dialog.value = true
}
const onSave = async () => {
  if (form.value.id) await request.put('/courses', form.value)
  else await request.post('/courses', form.value)
  dialog.value = false
  load()
}
const onDelete = async id => {
  if (confirm('确认删除该课程？')) {
    await request.delete('/courses/' + id)
    load()
  }
}
onMounted(() => { loadTeachers(); load() })
</script>
