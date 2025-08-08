<template>
  <div class="news">
    <h1>资讯动态</h1>
    <div class="news-list">
      <div class="news-item" v-for="(item, index) in newsList" :key="index">
        <div class="news-date">{{ item.date }}</div>
        <div class="news-content">
          <h3>{{ item.title }}</h3>
          <p>{{ item.summary }}</p>
          <div class="news-more" @click="goToDetail(item.id)">查看详情</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'News',
  data() {
    return {
      newsList: [
        {
          id: '1',
          title: '睿才2023年度人力资源管理研讨会成功举办',
          summary: '2023年10月15日，睿才在荆门举办了年度人力资源管理研讨会，来自各行业的HR专家齐聚一堂，共同探讨人力资源管理的未来趋势与挑战。',
          date: '2023-10-15'
        },
        {
          id: '2',
          title: '睿才推出全新AI智能招聘解决方案',
          summary: '睿才正式推出AI智能招聘解决方案，通过人工智能技术优化招聘流程，提高招聘效率，降低企业招聘成本。',
          date: '2023-09-28'
        },
        {
          id: '3',
          title: '睿才与多家知名企业达成战略合作',
          summary: '近日，睿才与多家知名企业签署了战略合作协议，将在人才招聘、HR管理咨询等多个领域展开深度合作。',
          date: '2023-08-12'
        }
      ]
    }
  },
  methods: {
    goToDetail(id) {
      this.$router.push({ name: 'newsDetail', params: { id } });
    }
  }
}
</script>

<style scoped>
.news {
  padding: 40px;
  max-width: 1200px;
  margin: 0 auto;
}

.news h1 {
  text-align: center;
  margin-bottom: 30px;
  color: #333;
}

.news-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.news-item {
  display: flex;
  border-bottom: 1px solid #eee;
  padding-bottom: 20px;
}

.news-date {
  min-width: 100px;
  font-size: 14px;
  color: #666;
  padding-top: 5px;
}

.news-content {
  flex-grow: 1;
}

.news-content h3 {
  margin: 0 0 10px 0;
  font-size: 18px;
  color: #333;
}

.news-content p {
  margin: 0 0 10px 0;
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.news-more {
  text-align: right;
  font-size: 14px;
  color: #1890ff;
  cursor: pointer;
}

.news-more:hover {
  text-decoration: underline;
}
</style>