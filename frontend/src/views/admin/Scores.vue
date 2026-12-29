<template>
  <div class="page">
    <div class="card">
      <div class="toolbar">
        <select v-model="courseId" @change="load">
          <option value="">全部课程</option>
          <option v-for="c in courses" :key="c.id" :value="c.id">{{ c.courseName }}</option>
        </select>
        <select v-model="classId" @change="load">
          <option value="">全部班级</option>
          <option v-for="cl in classes" :key="cl.id" :value="cl.id">{{ cl.className }}</option>
        </select>
        <input v-model="keyword" placeholder="姓名 / 学号" @keyup.enter="load" />
        <button class="btn" @click="load">查询</button>
        <button class="btn secondary" @click="onExport">导出 CSV</button>
      </div>

      <div class="stat-grid" v-if="courseId && stat.total">
        <div class="stat-item"><div class="num">{{ stat.total }}</div><div class="label">参评人数</div></div>
        <div class="stat-item"><div class="num">{{ stat.avgScore }}</div><div class="label">平均分</div></div>
        <div class="stat-item"><div class="num">{{ stat.maxScore }}</div><div class="label">最高分</div></div>
        <div class="stat-item"><div class="num">{{ stat.minScore }}</div><div class="label">最低分</div></div>
        <div class="stat-item"><div class="num">{{ stat.passRate }}%</div><div class="label">及格率</div></div>
      </div>
    </div>

    <div class="card" v-if="dist.total">
      <div class="section-title">当前成绩分段分布</div>
      <div class="bar-chart">
        <div class="bar-row" v-for="b in dist.bands" :key="b.key">
          <div class="bar-label" :title="b.label">{{ b.label }}</div>
          <div class="bar-track"><div class="bar-fill" :class="bandCls(b.key)" :style="{ width: bandPct(b.count) }"></div></div>
          <div class="bar-value">{{ b.count }} 人</div>
        </div>
      </div>
    </div>

    <div class="card">
      <div class="toolbar">
        <button class="btn secondary" @click="openAdd">录入成绩</button>
      </div>
      <table>
        <thead>
          <tr><th>学号</th><th>姓名</th><th>班级</th><th>课程</th><th>学期</th><th class="sortable" @click="toggleSort">成绩 {{ sortMark }}</th><th>考核类型</th><th>备注</th><th>操作</th></tr>
        </thead>
        <tbody>
          <tr v-for="s in displayList" :key="s.id">
            <td>{{ s.studentNo }}</td>
            <td>{{ s.studentName }}</td>
            <td>{{ s.className }}</td>
            <td>{{ s.courseName }}</td>
            <td>{{ s.term }}</td>
            <td><span class="badge" :class="gradeOf(s.score).cls">{{ s.score }}</span></td>
            <td>{{ s.examType }}</td>
            <td>{{ s.remark || '-' }}</td>
            <td>
              <button class="btn secondary" @click="openEdit(s)">编辑</button>
              <button class="btn danger" @click="onDelete(s.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="card" v-if="dialog" ref="dialogCard">
      <h3 class="dialog-title">{{ form.id ? '修改成绩' : '录入成绩' }}</h3>
      <div class="toolbar">
        <select v-model="form.courseId">
          <option v-for="c in courses" :key="c.id" :value="c.id">{{ c.courseName }}</option>
        </select>
        <select v-model="form.studentId">
          <option v-for="u in students" :key="u.id" :value="u.id">{{ u.realName }}（{{ u.studentNo }}）</option>
        </select>
        <input v-model.number="form.score" placeholder="成绩 0~100" />
        <input v-model="form.examType" placeholder="考核类型" />
        <input v-model="form.remark" placeholder="备注" />
      </div>
      <div class="toolbar">
        <button class="btn" @click="onSave">保存</button>
        <button class="btn secondary" @click="dialog = false">取消</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, nextTick } from 'vue'
import request from '../../api/request'
import { gradeOf, distribution, exportCsv } from '../../utils/score'

const list = ref([])
const courses = ref([])
const classes = ref([])
const students = ref([])
const courseId = ref('')
const classId = ref('')
const keyword = ref('')
const stat = ref({})
const dialog = ref(false)
const dialogCard = ref(null)
const form = ref({ id: null, courseId: null, studentId: null, score: null, examType: '期末考试', remark: '' })
const sortDir = ref('')

const sortMark = computed(() => (sortDir.value === 'desc' ? '▼' : sortDir.value === 'asc' ? '▲' : ''))

const displayList = computed(() => {
  if (!sortDir.value) return list.value
  const arr = [...list.value]
  arr.sort((a, b) => sortDir.value === 'asc' ? a.score - b.score : b.score - a.score)
  return arr
})

const dist = computed(() => distribution(displayList.value))
const bandPct = c => dist.value.total ? Math.round((c / dist.value.total) * 100) + '%' : '0%'
const bandCls = k => ({ excellent: 'fill-green', good: 'fill-green', mid: 'fill-amber', pass: '', fail: 'fill-red' })[k] || ''

const toggleSort = () => {
  sortDir.value = sortDir.value === '' ? 'desc' : sortDir.value === 'desc' ? 'asc' : ''
}

const load = async () => {
  const params = { courseId: courseId.value || null, classId: classId.value || null, keyword: keyword.value, page: 1, size: 100 }
  const res = await request.get('/scores', { params })
  list.value = res.data.records
  if (courseId.value) {
    const s = await request.get('/scores/stat/' + courseId.value)
    stat.value = s.data
  } else {
    stat.value = {}
  }
}

const loadBase = async () => {
  const [c, cl, st] = await Promise.all([
    request.get('/courses', { params: { page: 1, size: 100 } }),
    request.get('/classes'),
    request.get('/users', { params: { role: 'STUDENT', page: 1, size: 200 } })
  ])
  courses.value = c.data.records
  classes.value = cl.data
  students.value = st.data.records
}

const focusDialog = async () => {
  await nextTick()
  dialogCard.value?.scrollIntoView({ behavior: 'smooth', block: 'nearest' })
}
const openAdd = () => {
  form.value = { id: null, courseId: courses.value[0]?.id, studentId: students.value[0]?.id, score: null, examType: '期末考试', remark: '' }
  dialog.value = true
  focusDialog()
}
const openEdit = s => {
  form.value = { id: s.id, courseId: s.courseId, studentId: s.studentId, score: s.score, examType: s.examType, remark: s.remark }
  dialog.value = true
  focusDialog()
}
const onSave = async () => {
  if (form.value.id) await request.put('/scores', form.value)
  else await request.post('/scores', form.value)
  dialog.value = false
  load()
}
const onDelete = async id => {
  if (confirm('确认删除该成绩记录？')) {
    await request.delete('/scores/' + id)
    load()
  }
}
const onExport = () => {
  const rows = displayList.value.map(s => [s.studentNo, s.studentName, s.className || '', s.courseName, s.term || '', s.score, s.examType, s.remark || ''])
  exportCsv(rows, ['学号', '姓名', '班级', '课程', '学期', '成绩', '考核类型', '备注'], '管理员成绩表.csv')
}
onMounted(() => { loadBase(); load() })
</script>

<style scoped>
.dialog-title { margin-bottom: 12px; font-size: 16px; color: #1f2937; }
</style>
