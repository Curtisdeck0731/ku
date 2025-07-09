<template>
  <div class="hire-container">
    <div class="hire-header">
      <h1>企业招聘</h1>
      <p>发布职位，寻找优秀人才</p>
    </div>

    <div class="hire-content">
      <div class="section employer-section">
        <h2>企业招聘服务</h2>
        <div class="service-cards">
          <div class="card">
            <div class="card-icon">
              <i class="fas fa-bullhorn"></i>
            </div>
            <h3>职位发布</h3>
            <p>快速发布职位，获得海量简历投递</p>
          </div>
          <div class="card">
            <div class="card-icon">
              <i class="fas fa-search"></i>
            </div>
            <h3>人才搜索</h3>
            <p>主动搜索匹配的人才简历库</p>
          </div>
          <div class="card">
            <div class="card-icon">
              <i class="fas fa-users"></i>
            </div>
            <h3>招聘管理</h3>
            <p>高效的简历筛选和面试管理</p>
          </div>
        </div>
      </div>

      <div class="section post-job-section">
        <h2>发布职位</h2>
        <form class="job-form">
          <div class="form-group">
            <label for="company">公司名称</label>
            <input type="text" id="company" placeholder="请输入公司名称">
          </div>
          <div class="form-group">
            <label for="position">职位名称</label>
            <input type="text" id="position" placeholder="请输入职位名称">
          </div>
          <div class="form-group">
            <label for="location">工作地点</label>
            <input type="text" id="location" placeholder="请输入工作地点">
          </div>
          <div class="form-group">
            <label for="salary">薪资范围</label>
            <select id="salary">
              <option value="">请选择薪资范围</option>
              <option value="1">5k-10k</option>
              <option value="2">10k-15k</option>
              <option value="3">15k-20k</option>
              <option value="4">20k-30k</option>
              <option value="5">30k以上</option>
            </select>
          </div>
          <div class="form-group">
            <label for="description">职位描述</label>
            <textarea id="description" rows="5" placeholder="请输入职位描述、要求等信息"></textarea>
          </div>
          <div class="form-group">
            <label for="contact">联系方式</label>
            <input type="text" id="contact" placeholder="请输入联系方式">
          </div>
          <button type="submit" class="submit-btn">发布职位</button>
        </form>
      </div>

      <div class="section why-choose-section">
        <h2>为什么选择睿才招聘</h2>
        <div class="advantages">
          <div class="advantage-item">
            <h3>精准人才匹配</h3>
            <p>基于AI算法，精准匹配企业需求与人才特质</p>
          </div>
          <div class="advantage-item">
            <h3>高效招聘流程</h3>
            <p>一站式招聘管理，节省80%招聘时间</p>
          </div>
          <div class="advantage-item">
            <h3>专业招聘顾问</h3>
            <p>一对一企业服务，解决招聘难题</p>
          </div>
          <div class="advantage-item">
            <h3>行业领先平台</h3>
            <p>覆盖全行业的人才资源库，满足多样化招聘需求</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "Hire",
  data() {
    return {
      // 组件数据
    };
  },
  methods: {
    // 组件方法
  },
};
</script>

<style scoped>
.hire-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 20px;
}

.hire-header {
  text-align: center;
  margin-bottom: 50px;
}

.hire-header h1 {
  font-size: 36px;
  color: #333;
  margin-bottom: 10px;
}

.hire-header p {
  font-size: 18px;
  color: #666;
}

.section {
  margin-bottom: 60px;
}

.section h2 {
  font-size: 28px;
  color: #333;
  margin-bottom: 30px;
  text-align: center;
}

/* 服务卡片样式 */
.service-cards {
  display: flex;
  justify-content: space-between;
  gap: 20px;
}

.card {
  flex: 1;
  background-color: #fff;
  border-radius: 8px;
  padding: 30px 20px;
  text-align: center;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.card:hover {
  transform: translateY(-5px);
}

.card-icon {
  font-size: 36px;
  color: #1890ff;
  margin-bottom: 15px;
}

.card h3 {
  font-size: 20px;
  margin-bottom: 10px;
  color: #333;
}

.card p {
  color: #666;
}

/* 表单样式 */
.job-form {
  background-color: #f9f9f9;
  padding: 30px;
  border-radius: 8px;
  max-width: 800px;
  margin: 0 auto;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #333;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
}

.form-group textarea {
  resize: vertical;
}

.submit-btn {
  background-color: #1890ff;
  color: white;
  border: none;
  padding: 12px 24px;
  font-size: 16px;
  border-radius: 4px;
  cursor: pointer;
  transition: background-color 0.3s;
  display: block;
  width: 100%;
  margin-top: 20px;
}

.submit-btn:hover {
  background-color: #0c7cd5;
}

/* 优势部分样式 */
.advantages {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
}

.advantage-item {
  background-color: #f5f8ff;
  padding: 25px;
  border-radius: 8px;
  border-left: 4px solid #1890ff;
}

.advantage-item h3 {
  color: #1890ff;
  margin-bottom: 10px;
  font-size: 18px;
}

.advantage-item p {
  color: #666;
  line-height: 1.5;
}

@media (max-width: 768px) {
  .service-cards {
    flex-direction: column;
  }
  
  .advantages {
    grid-template-columns: 1fr;
  }
}
</style> 