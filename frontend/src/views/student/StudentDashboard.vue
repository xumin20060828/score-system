<template>
  <div class="page">
    <div class="welcome-banner">
      <h2>你好，{{ realName }}</h2>
      <p>这里是我的成绩概览，查看加权平均分、班级排名与各门课程的成绩情况。</p>
    </div>

    <div class="stat-grid">
      <div class="stat-item"><div class="num">{{ rank.weightedAvg ?? '-' }}</div><div class="label">加权平均分</div></div>
      <div class="stat-item"><div class="num">{{ rank.rankNo ?? '-' }}</div><div class="label">班级排名</div></div>
      <div class="stat-item"><div class="num">{{ list.length }}</div><div class="label">已修课程</div></div>
      <div class="stat-item"><div class="num">{{ summary.fail }}</div><div class="label">不及格门数</div></div>
    </div>

    <div class="two-col" style="margin-top:16px">
      <div class="card">
        <div class="section-title">各课程成绩</div>
        <div class="bar-chart" v-if="list.length">
          <div class="bar-row" v-for="s in list" :key="s.id">
            <div class="bar-label" :title="s.courseName">{{ s.courseName }}</div>
            <div class="bar-track"><div class="bar-fill" :class="scoreFill(s.score)" :style="{ width: barPct(s.score) }"></div></div>
            <div class="bar-value">{{ s.score }}</div>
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
            <div class="bar-value">{{ b.count }} 门</div>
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
import { summarize, distribution } from '../../utils/score'

const realName = ref(localStorage.getItem('realName'))
const list = ref([])
const rank = ref({})
const summary = ref({ fail: 0 })
const dist = ref({ bands: [], total: 0 })

const barPct = v => Math.max(0, Math.min(100, Number(v) || 0)) + '%'
const bandPct = c => dist.value.total ? Math.round((c / dist.value.total) * 100) + '%' : '0%'
const bandCls = k => ({ excellent: 'fill-green', good: 'fill-green', mid: 'fill-amber', pass: '', fail: 'fill-red' })[k] || ''
const scoreFill = v => Number(v) < 60 ? 'fill-red' : ''

const load = async () => {
  const [scoreRes, rankRes] = await Promise.all([
    request.get('/scores/my'),
    request.get('/scores/my-rank')
  ])
  list.value = scoreRes.data || []
  rank.value = rankRes.data || {}
  summary.value = summarize(list.value)
  dist.value = distribution(list.value)
}
onMounted(load)
</script>
