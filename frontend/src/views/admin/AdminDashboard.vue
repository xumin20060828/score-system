<template>
  <div class="page">
    <div class="welcome-banner">
      <h2>欢迎回来，{{ realName }}</h2>
      <p>这里是管理员数据概览，集中查看学生、教师、课程与成绩的整体情况。</p>
    </div>

    <div class="stat-grid">
      <div class="stat-item"><div class="num">{{ counts.student }}</div><div class="label">学生总数</div></div>
      <div class="stat-item"><div class="num">{{ counts.teacher }}</div><div class="label">教师总数</div></div>
      <div class="stat-item"><div class="num">{{ counts.course }}</div><div class="label">课程总数</div></div>
      <div class="stat-item"><div class="num">{{ counts.major }}</div><div class="label">专业数量</div></div>
      <div class="stat-item"><div class="num">{{ counts.clazz }}</div><div class="label">班级数量</div></div>
      <div class="stat-item"><div class="num">{{ summary.count }}</div><div class="label">成绩记录</div></div>
      <div class="stat-item"><div class="num">{{ summary.avg ?? '-' }}</div><div class="label">全体平均分</div></div>
      <div class="stat-item"><div class="num">{{ summary.passRate != null ? summary.passRate + '%' : '-' }}</div><div class="label">及格率</div></div>
    </div>

    <div class="two-col" style="margin-top:16px">
      <div class="card">
        <div class="section-title">各课程平均分排行</div>
        <div class="bar-chart" v-if="courseAvg.length">
          <div class="bar-row" v-for="c in courseAvg" :key="c.name">
            <div class="bar-label" :title="c.name">{{ c.name }}</div>
            <div class="bar-track"><div class="bar-fill" :style="{ width: barPct(c.avg) }"></div></div>
            <div class="bar-value">{{ c.avg }}</div>
          </div>
        </div>
        <p v-else class="empty">暂无成绩数据</p>
      </div>

      <div class="card">
        <div class="section-title">成绩分段分布</div>
        <div class="bar-chart" v-if="dist.total">
          <div class="bar-row" v-for="b in dist.bands" :key="b.key">
            <div class="bar-label" :title="b.label">{{ b.label }}</div>
            <div class="bar-track"><div class="bar-fill" :class="bandCls(b.key)" :style="{ width: bandPct(b.count) }"></div></div>
            <div class="bar-value">{{ b.count }} 人</div>
          </div>
        </div>
        <p v-else class="empty">暂无成绩数据</p>
      </div>
    </div>

    <div class="card">
      <div class="section-title">不及格名单（成绩 &lt; 60）</div>
      <table v-if="failList.length">
        <thead>
          <tr><th>学号</th><th>姓名</th><th>班级</th><th>课程</th><th>成绩</th></tr>
        </thead>
        <tbody>
          <tr v-for="s in failList" :key="s.id">
            <td>{{ s.studentNo }}</td>
            <td>{{ s.studentName }}</td>
            <td>{{ s.className || '-' }}</td>
            <td>{{ s.courseName }}</td>
            <td><span class="badge g-fail">{{ s.score }}</span></td>
          </tr>
        </tbody>
      </table>
      <p v-else class="empty">暂无不及格记录</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../../api/request'
import { summarize, distribution, avgByCourse } from '../../utils/score'

const realName = ref(localStorage.getItem('realName'))
const counts = ref({ student: 0, teacher: 0, course: 0, major: 0, clazz: 0 })
const summary = ref({ count: 0, avg: null, passRate: null, fail: 0 })
const dist = ref({ bands: [], total: 0 })
const courseAvg = ref([])
const failList = ref([])

const barPct = v => Math.max(0, Math.min(100, Number(v) || 0)) + '%'
const bandPct = c => dist.value.total ? Math.round((c / dist.value.total) * 100) + '%' : '0%'
const bandCls = k => ({ excellent: 'fill-green', good: 'fill-green', mid: 'fill-amber', pass: '', fail: 'fill-red' })[k] || ''

const load = async () => {
  const [stu, tea, course, major, clazz, scoreRes] = await Promise.all([
    request.get('/users', { params: { role: 'STUDENT', size: 1 } }),
    request.get('/users', { params: { role: 'TEACHER', size: 1 } }),
    request.get('/courses', { params: { size: 1 } }),
    request.get('/majors'),
    request.get('/classes'),
    request.get('/scores', { params: { size: 500 } })
  ])
  counts.value = {
    student: stu.data.total,
    teacher: tea.data.total,
    course: course.data.total,
    major: major.data.length,
    clazz: clazz.data.length
  }
  const scores = scoreRes.data.records || []
  summary.value = summarize(scores)
  dist.value = distribution(scores)
  courseAvg.value = avgByCourse(scores)
  failList.value = scores.filter(s => Number(s.score) < 60)
}
onMounted(load)
</script>
