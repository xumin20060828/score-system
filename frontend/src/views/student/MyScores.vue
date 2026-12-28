<template>
  <div class="page">
    <div class="card">
      <div class="stat-grid">
        <div class="stat-item"><div class="num">{{ rank.weightedAvg ?? '-' }}</div><div class="label">加权平均分</div></div>
        <div class="stat-item"><div class="num">{{ rank.rankNo ?? '-' }}</div><div class="label">班级排名</div></div>
        <div class="stat-item"><div class="num">{{ list.length }}</div><div class="label">已修课程</div></div>
      </div>
    </div>

    <div class="card">
      <table>
        <thead>
          <tr><th>课程编号</th><th>课程名称</th><th>学期</th><th>成绩</th><th>考核类型</th><th>备注</th></tr>
        </thead>
        <tbody>
          <tr v-for="s in list" :key="s.id">
            <td>{{ s.courseCode }}</td>
            <td>{{ s.courseName }}</td>
            <td>{{ s.term }}</td>
            <td :class="scoreClass(s.score)">{{ s.score }}</td>
            <td>{{ s.examType }}</td>
            <td>{{ s.remark || '-' }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../../api/request'

const list = ref([])
const rank = ref({})

const scoreClass = score => score < 60 ? 'fail' : ''

const load = async () => {
  const [scoreRes, rankRes] = await Promise.all([
    request.get('/scores/my'),
    request.get('/scores/my-rank')
  ])
  list.value = scoreRes.data
  rank.value = rankRes.data
}
onMounted(load)
</script>

<style scoped>
.fail { color: #dc2626; font-weight: 600; }
</style>
