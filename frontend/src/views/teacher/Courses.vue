<template>
  <div class="page">
    <div class="card">
      <h3>我的授课课程</h3>
      <table>
        <thead>
          <tr><th>课程编号</th><th>课程名称</th><th>学分</th><th>学时</th><th>学期</th></tr>
        </thead>
        <tbody>
          <tr v-for="c in list" :key="c.id">
            <td>{{ c.courseCode }}</td>
            <td>{{ c.courseName }}</td>
            <td>{{ c.credit }}</td>
            <td>{{ c.hours }}</td>
            <td>{{ c.term }}</td>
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
const load = async () => {
  const res = await request.get('/courses', { params: { page: 1, size: 100 } })
  list.value = res.data.records
}
onMounted(load)
</script>
