// 成绩等级判定
export function gradeOf(score) {
  if (score == null || score === '') return { label: '-', cls: 'g-unknown' }
  const v = Number(score)
  if (Number.isNaN(v)) return { label: '-', cls: 'g-unknown' }
  if (v >= 90) return { label: '优秀', cls: 'g-excellent' }
  if (v >= 80) return { label: '良好', cls: 'g-good' }
  if (v >= 70) return { label: '中等', cls: 'g-mid' }
  if (v >= 60) return { label: '及格', cls: 'g-pass' }
  return { label: '不及格', cls: 'g-fail' }
}

function round1(v) {
  return Math.round(v * 100) / 100
}

// 成绩分段统计：优秀 / 良好 / 中等 / 及格 / 不及格
export function distribution(list) {
  const bands = [
    { key: 'excellent', label: '优秀 90-100', min: 90, max: 100, count: 0 },
    { key: 'good', label: '良好 80-89', min: 80, max: 89, count: 0 },
    { key: 'mid', label: '中等 70-79', min: 70, max: 79, count: 0 },
    { key: 'pass', label: '及格 60-69', min: 60, max: 69, count: 0 },
    { key: 'fail', label: '不及格 <60', min: 0, max: 59, count: 0 }
  ]
  let total = 0
  list.forEach(s => {
    const v = Number(s.score)
    if (Number.isNaN(v)) return
    total++
    const band = bands.find(b => v >= b.min && v <= b.max)
    if (band) band.count++
  })
  return { bands, total }
}

// 汇总：平均分、及格率、最高分、最低分、不及格人数
export function summarize(list) {
  const scores = list.map(s => Number(s.score)).filter(v => !Number.isNaN(v))
  if (!scores.length) {
    return { count: 0, avg: null, passRate: null, max: null, min: null, fail: 0 }
  }
  const avg = scores.reduce((a, b) => a + b, 0) / scores.length
  const pass = scores.filter(v => v >= 60).length
  return {
    count: scores.length,
    avg: round1(avg),
    passRate: Math.round((pass / scores.length) * 100),
    max: Math.max(...scores),
    min: Math.min(...scores),
    fail: scores.filter(v => v < 60).length
  }
}

// 按课程分组求平均分，从高到低排序
export function avgByCourse(list) {
  const map = {}
  list.forEach(s => {
    const name = s.courseName || '未命名课程'
    if (!map[name]) map[name] = { name, sum: 0, count: 0 }
    map[name].sum += Number(s.score) || 0
    map[name].count++
  })
  return Object.values(map)
    .map(c => ({ name: c.name, avg: round1(c.sum / c.count), count: c.count }))
    .sort((a, b) => b.avg - a.avg)
}

// 导出 CSV（带 BOM，Excel 可直接打开中文）
export function exportCsv(rows, headers, filename) {
  const escape = v => {
    const s = v == null ? '' : String(v)
    return /[",\n]/.test(s) ? '"' + s.replace(/"/g, '""') + '"' : s
  }
  const lines = [headers.map(escape).join(',')]
  rows.forEach(r => lines.push(r.map(escape).join(',')))
  const blob = new Blob(['\uFEFF' + lines.join('\n')], { type: 'text/csv;charset=utf-8;' })
  const url = URL.createObjectURL(blob)
  const a = document.createElement('a')
  a.href = url
  a.download = filename
  document.body.appendChild(a)
  a.click()
  document.body.removeChild(a)
  URL.revokeObjectURL(url)
}
