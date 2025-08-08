<template>
  <div class="news-detail">
    <h1>{{ newsItem.title }}</h1>
    <div class="news-date">{{ newsItem.date }}</div>
    <div class="news-content">
      <div v-if="newsItem.image" class="news-image-container">
        <img :src="newsItem.image" alt="{{ newsItem.title }}" class="news-image">
      </div>
      <p>{{ newsItem.summary }}</p>
      <p>{{ newsItem.detail }}</p>
    </div>
    <button @click="goBack" class="back-btn">返回列表</button>
  </div>
</template>

<script>
export default {
  name: 'NewsDetail',
  data() {
    return {
      newsItem: {}
    }
  },
  created() {
    // 获取路由参数中的新闻ID
    const id = this.$route.params.id;
    // 在实际应用中，这里应该通过API获取新闻详情
    // 这里使用模拟数据
    const newsList = [
      {
        id: '1',
        title: '睿才2023年度人力资源管理研讨会成功举办',
        summary: '2023年10月15日，睿才在荆门举办了年度人力资源管理研讨会，来自各行业的HR专家齐聚一堂，共同探讨人力资源管理的未来趋势与挑战。',
        detail: '本次研讨会邀请了多位行业专家，围绕数字化转型、人才留存、绩效管理等热点话题展开深入讨论。与会者表示，通过本次研讨会，不仅获取了前沿的HR管理理念，还建立了宝贵的行业人脉。睿才CEO张总在总结发言中表示，未来睿才将继续举办此类活动，为HR从业者提供交流学习的平台。',
        date: '2023-10-15',
        image: '/images/seminar.svg'
      },
      {
        id: '2',
        title: '睿才推出全新AI智能招聘解决方案',
        summary: '睿才正式推出AI智能招聘解决方案，通过人工智能技术优化招聘流程，提高招聘效率，降低企业招聘成本。',
        detail: '该解决方案集成了自然语言处理、机器学习等先进技术，能够自动筛选简历、分析候选人匹配度，并提供面试问题建议。首批试用客户反馈良好，招聘效率提升了40%以上。睿才CTO李总表示，AI技术正在重塑人力资源行业，睿才将持续投入研发，为企业提供更智能、更高效的HR解决方案。',
        date: '2023-09-28',
        image: '/images/ai-solution.svg'
      },
      {
        id: '3',
        title: '睿才与多家知名企业达成战略合作',
        summary: '近日，睿才与多家知名企业签署了战略合作协议，将在人才招聘、HR管理咨询等多个领域展开深度合作。',
        detail: '此次合作涵盖制造业、互联网、金融等多个行业，合作内容包括联合举办招聘会、共享人才库、提供定制化HR咨询服务等。睿才市场部负责人表示，这些战略合作将进一步扩大睿才的服务范围，提升服务质量，为更多企业提供专业的人力资源解决方案。',
        date: '2023-08-12',
        image: '/images/partnership.svg'
      }
    ];

    // 查找对应的新闻项
    this.newsItem = newsList.find(item => item.id === id) || {};
  },
  methods: {
    goBack() {
      this.$router.go(-1);
    }
  }
}
</script>

<style scoped>
.news-detail {
  padding: 40px;
  max-width: 800px;
  margin: 0 auto;
}

.news-detail h1 {
  text-align: center;
  margin-bottom: 20px;
  color: #333;
}

.news-date {
  text-align: center;
  font-size: 14px;
  color: #666;
  margin-bottom: 30px;
}

.news-content {
  font-size: 16px;
  color: #333;
  line-height: 1.8;
}

.news-content p {
  margin-bottom: 20px;
}

.news-image-container {
  margin-bottom: 20px;
  text-align: center;
}

.news-image {
  max-width: 100%;
  height: auto;
  border-radius: 4px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
}

.back-btn {
  display: block;
  margin: 30px auto 0;
  padding: 8px 16px;
  background-color: #1890ff;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.back-btn:hover {
  background-color: #40a9ff;
}
</style>