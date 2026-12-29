<template>
  <div class="layout">
    <aside class="sidebar">
      <h3 class="logo">成绩管理系统</h3>
      <nav>
        <router-link to="/teacher/dashboard">数据概览</router-link>
        <router-link to="/teacher/courses">我的课程</router-link>
        <router-link to="/teacher/scores">成绩录入与查询</router-link>
      </nav>
    </aside>
    <div class="main">
      <header class="topbar">
        <span>教师：{{ realName }}</span>
        <button class="btn secondary" @click="logout">退出登录</button>
      </header>
      <div class="content">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import request from '../../api/request'

const router = useRouter()
const realName = ref(localStorage.getItem('realName'))

const logout = async () => {
  await request.post('/auth/logout')
  localStorage.clear()
  router.push('/login')
}
</script>

<style scoped>
.layout { display: flex; min-height: 100vh; }
.sidebar { width: 210px; background: #065f46; color: #fff; }
.logo { padding: 22px 18px; font-size: 17px; border-bottom: 1px solid rgba(255,255,255,0.15); }
nav a { display: block; padding: 14px 22px; color: #d1fae5; text-decoration: none; font-size: 14px; }
nav a.router-link-active { background: #059669; color: #fff; }
.main { flex: 1; display: flex; flex-direction: column; }
.topbar { height: 56px; background: #fff; display: flex; align-items: center; justify-content: space-between; padding: 0 24px; box-shadow: 0 1px 4px rgba(0,0,0,0.08); }
.content { padding: 20px; }
</style>
