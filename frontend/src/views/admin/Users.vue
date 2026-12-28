<template>
  <div class="page">
    <div class="card">
      <div class="toolbar">
        <select v-model="role">
          <option value="">全部角色</option>
          <option value="ADMIN">管理员</option>
          <option value="TEACHER">教师</option>
          <option value="STUDENT">学生</option>
        </select>
        <input v-model="keyword" placeholder="姓名 / 学号 / 账号" @keyup.enter="load" />
        <button class="btn" @click="load">查询</button>
        <button class="btn secondary" @click="openAdd">新增用户</button>
      </div>

      <table>
        <thead>
          <tr>
            <th>ID</th><th>账号</th><th>姓名</th><th>角色</th><th>学号</th><th>邮箱</th><th>手机号</th><th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="u in list" :key="u.id">
            <td>{{ u.id }}</td>
            <td>{{ u.username }}</td>
            <td>{{ u.realName }}</td>
            <td>{{ roleText(u.role) }}</td>
            <td>{{ u.studentNo || '-' }}</td>
            <td>{{ u.email || '-' }}</td>
            <td>{{ u.phone || '-' }}</td>
            <td>
              <button class="btn secondary" @click="openEdit(u)">编辑</button>
              <button class="btn danger" @click="onDelete(u.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="card" v-if="dialog">
      <h3>{{ form.id ? '编辑用户' : '新增用户' }}</h3>
      <div class="toolbar">
        <input v-model="form.username" placeholder="登录账号" :disabled="!!form.id" />
        <input v-model="form.realName" placeholder="姓名" />
        <select v-model="form.role">
          <option value="STUDENT">学生</option>
          <option value="TEACHER">教师</option>
          <option value="ADMIN">管理员</option>
        </select>
        <input v-model="form.studentNo" placeholder="学号（学生）" />
        <input v-model="form.email" placeholder="邮箱" />
        <input v-model="form.phone" placeholder="手机号" />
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
const role = ref('')
const keyword = ref('')
const dialog = ref(false)
const form = ref({ id: null, username: '', realName: '', role: 'STUDENT', studentNo: '', email: '', phone: '' })

const roleText = r => ({ ADMIN: '管理员', TEACHER: '教师', STUDENT: '学生' }[r] || r)

const load = async () => {
  const res = await request.get('/users', { params: { role: role.value, keyword: keyword.value, page: 1, size: 50 } })
  list.value = res.data.records
}

const openAdd = () => {
  form.value = { id: null, username: '', realName: '', role: 'STUDENT', studentNo: '', email: '', phone: '' }
  dialog.value = true
}

const openEdit = u => {
  form.value = { ...u }
  dialog.value = true
}

const onSave = async () => {
  if (form.value.id) {
    await request.put('/users', form.value)
  } else {
    await request.post('/users', form.value)
  }
  dialog.value = false
  load()
}

const onDelete = async id => {
  if (confirm('确认删除该用户？')) {
    await request.delete('/users/' + id)
    load()
  }
}

onMounted(load)
</script>
