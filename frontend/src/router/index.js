import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/login', component: () => import('../views/Login.vue') },
  {
    path: '/admin',
    component: () => import('../views/admin/AdminLayout.vue'),
    meta: { role: 'ADMIN' },
    children: [
      { path: '', redirect: 'dashboard' },
      { path: 'dashboard', component: () => import('../views/admin/AdminDashboard.vue') },
      { path: 'users', component: () => import('../views/admin/Users.vue') },
      { path: 'majors', component: () => import('../views/admin/Majors.vue') },
      { path: 'classes', component: () => import('../views/admin/Classes.vue') },
      { path: 'courses', component: () => import('../views/admin/Courses.vue') },
      { path: 'scores', component: () => import('../views/admin/Scores.vue') }
    ]
  },
  {
    path: '/teacher',
    component: () => import('../views/teacher/TeacherLayout.vue'),
    meta: { role: 'TEACHER' },
    children: [
      { path: '', redirect: 'dashboard' },
      { path: 'dashboard', component: () => import('../views/teacher/TeacherDashboard.vue') },
      { path: 'courses', component: () => import('../views/teacher/Courses.vue') },
      { path: 'scores', component: () => import('../views/teacher/Scores.vue') }
    ]
  },
  {
    path: '/student',
    component: () => import('../views/student/StudentLayout.vue'),
    meta: { role: 'STUDENT' },
    children: [
      { path: '', redirect: 'dashboard' },
      { path: 'dashboard', component: () => import('../views/student/StudentDashboard.vue') },
      { path: 'my', component: () => import('../views/student/MyScores.vue') }
    ]
  },
  { path: '/:pathMatch(.*)*', redirect: '/login' }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 登录与角色守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const role = localStorage.getItem('role')
  if (to.path !== '/login' && !token) {
    next('/login')
    return
  }
  if (to.meta.role && role !== to.meta.role) {
    next('/login')
    return
  }
  next()
})

export default router
