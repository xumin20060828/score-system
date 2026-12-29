<template>
  <div class="login-wrap">
    <div class="login-box">
      <h2>大学成绩管理系统</h2>
      <p class="sub">Java Web 应用课程设计</p>
      <div class="form-item">
        <label>账号</label>
        <input v-model="username" placeholder="请输入账号" />
      </div>
      <div class="form-item">
        <label>密码</label>
        <input v-model="password" type="password" placeholder="请输入密码" @keyup.enter="onLogin" />
      </div>
      <button class="btn login-btn" @click="onLogin">登 录</button>
      <div class="tips">
        <p>演示账号：管理员 admin / 123456</p>
        <p>教师 t01 / 123456　学生 s2401 / 123456</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import request from '../api/request'

const router = useRouter()
const username = ref('')
const password = ref('')

const onLogin = async () => {
  if (!username.value || !password.value) {
    alert('请输入账号和密码')
    return
  }
  const res = await request.post('/auth/login', {
    username: username.value,
    password: password.value
  })
  const data = res.data
  localStorage.setItem('token', data.token)
  localStorage.setItem('role', data.role)
  localStorage.setItem('realName', data.realName)
  localStorage.setItem('userId', data.id)
  if (data.role === 'ADMIN') router.push('/admin/dashboard')
  else if (data.role === 'TEACHER') router.push('/teacher/dashboard')
  else router.push('/student/dashboard')
}
</script>

<style scoped>
.login-wrap {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #1e3a8a, #2563eb);
}
.login-box {
  background: #fff;
  border-radius: 12px;
  padding: 36px 34px;
  width: 360px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
}
.login-box h2 {
  text-align: center;
  color: #1e3a8a;
}
.sub {
  text-align: center;
  color: #888;
  margin: 8px 0 24px;
  font-size: 13px;
}
.form-item {
  margin-bottom: 18px;
}
.form-item label {
  display: block;
  margin-bottom: 6px;
  font-size: 14px;
}
.form-item input {
  width: 100%;
}
.login-btn {
  width: 100%;
  padding: 10px;
  font-size: 16px;
}
.tips {
  margin-top: 18px;
  font-size: 12px;
  color: #999;
  text-align: center;
  line-height: 1.8;
}
</style>
