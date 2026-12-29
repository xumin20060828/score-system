<template>
  <div class="page">
    <div class="welcome-banner">
      <h2>欢迎回来，{{ realName }}</h2>
      <p>这里是我的教学概览，查看本人授课课程的成绩概况与分布。</p>
    </div>

    <div class="stat-grid">
      <div class="stat-item"><div class="num">{{ courseCount }}</div><div class="label">授课课程</div></div>
      <div class="stat-item"><div class="num">{{ summary.count }}</div><div class="label">录入成绩</div></div>
      <div class="stat-item"><div class="num">{{ summary.avg ?? '-' }}</div><div class="label">平均分</div></div>
      <div class="stat-item"><div class="num">{{ summary.passRate != null ? summary.passRate + '%' : '-' }}</div><div class="label">及格率</div></div>
      <div class="stat-item"><div class="num">{{ summary.fail }}</div><div class="label">不及格人数</div></div>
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
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../../api/request'
import { summarize, distribution, avgByCourse } from '../../utils/score'

const realName = ref(localStorage.getItem('realName'))
const courseCount = ref(0)
const summary = ref({ count: 0, avg: null, passRate: null, fail: 0 })
const dist = ref({ bands: [], total: 0 })
const courseAvg = ref([])

const barPct = v => Math.max(0, Math.min(100, Number(v) || 0)) + '%'
const bandPct = c => dist.value.total ? Math.round((c / dist.value.total) * 100) + '%' : '0%'
const bandCls = k => ({ excellent: 'fill-green', good: 'fill-green', mid: 'fill-amber', pass: '', fail: 'fill-red' })[k] || ''

const load = async () => {
  const [courseRes, scoreRes] = await Promise.all([
    request.get('/courses', { params: { size: 100 } }),
    request.get('/scores', { params: { size: 500 } })
  ])
  courseCount.value = courseRes.data.records?.length || 0
  const scores = scoreRes.data.records || []
  summary.value = summarize(scores)
  dist.value = distribution(scores)
  courseAvg.value = avgByCourse(scores)
}
onMounted(load)
</script>
