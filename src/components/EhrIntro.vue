<template>
  <div class="ehr-intro-container">
    <div class="main-content">
      <div class="intro-banner">
        <h1>eHR系统简介</h1>
      </div>
      
      <div class="content-wrapper">
        <section class="intro-section">
          <h2>什么是睿才eHR系统?</h2>
          <p>睿才eHR系统是一套全面、高效的企业人力资源管理平台，旨在帮助企业实现人力资源数字化转型。该系统集成了招聘管理、人才库管理、绩效考核、薪酬福利、培训发展等多个人力资源核心模块，为企业提供一站式人力资源解决方案。</p>
          <p>通过睿才eHR系统，企业可以大幅提升人力资源管理效率，降低管理成本，实现人力资源数据的有效整合和分析，为企业决策提供强有力的支持。</p>
        </section>
        
        <section class="features-section">
          <h2>系统核心功能</h2>
          <div class="features-grid">
            <div class="feature-item">
              <h3>人事管理</h3>
              <p>集中管理员工档案，包括个人信息、合同信息、工作记录等，实现人事信息数字化存储和管理。</p>
            </div>
            <div class="feature-item">
              <h3>招聘管理</h3>
              <p>发布招聘需求、简历筛选、面试安排、入职管理等全流程招聘管理，提高招聘效率和质量。</p>
            </div>
            <div class="feature-item">
              <h3>薪酬管理</h3>
              <p>灵活设置薪酬结构，自动计算工资，生成工资单，与财务系统无缝对接，确保薪酬发放准确及时。</p>
            </div>
            <div class="feature-item">
              <h3>绩效考核</h3>
              <p>定制化绩效考核方案，自动收集和统计考核数据，生成绩效报告，为薪酬调整和晋升提供依据。</p>
            </div>
            <div class="feature-item">
              <h3>培训发展</h3>
              <p>规划培训计划，记录培训内容和效果，帮助员工持续成长，提升团队整体素质和能力。</p>
            </div>
            <div class="feature-item">
              <h3>报表分析</h3>
              <p>提供多维度人力资源数据分析和可视化报表，帮助管理者了解组织状况，优化人力资源配置。</p>
            </div>
          </div>
        </section>
        
        <section class="advantage-section">
          <h2>系统优势</h2>
          <ul class="advantage-list">
            <li>
              <strong>一体化解决方案</strong>
              <p>涵盖人力资源管理全流程，避免多系统信息孤岛问题</p>
            </li>
            <li>
              <strong>数据驱动决策</strong>
              <p>提供全面的数据分析功能，支持科学决策</p>
            </li>
            <li>
              <strong>高度可定制</strong>
              <p>根据不同企业需求灵活配置，满足个性化管理要求</p>
            </li>
            <li>
              <strong>安全可靠</strong>
              <p>采用多重安全防护措施，保障企业人事数据安全</p>
            </li>
            <li>
              <strong>便捷操作</strong>
              <p>直观友好的用户界面，降低使用门槛</p>
            </li>
            <li>
              <strong>持续更新</strong>
              <p>定期更新迭代，不断提升系统功能和用户体验</p>
            </li>
          </ul>
        </section>
        
        <div class="login-section">
          <h2>立即体验睿才eHR系统</h2>
          <p>欢迎联系我们获取更多信息或预约演示</p>
          <a href="http://www.rcehr.cn/" target="_blank" class="login-button">登录系统</a>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'EhrIntro'
}
</script>

<style scoped>
.ehr-intro-container {
  max-width: 1200px;
  margin: 0 auto;
}
.intro-banner {
  background: url('/images/banner/banner-ehr-intro.png') center center/cover no-repeat;
  color: white;
  padding: 40px 20px;
  text-align: center;
  border-radius: 0;
  margin-bottom: 30px;
  width: 100vw;
  position: relative;
  left: 50%;
  right: 50%;
  margin-left: -50vw;
  margin-right: -50vw;
  height: 320px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.intro-banner::after {
  content: '';
  position: absolute;
  left: 0; top: 0; width: 100%; height: 100%;
  background: rgba(0,0,0,0.35);
  z-index: 1;
}
.intro-banner h1 {
  position: relative;
  z-index: 2;
}

.intro-banner h1 {
  font-size: 2.5rem;
  margin: 0;
}

.content-wrapper {
  padding: 0 20px;
}

.intro-section, .features-section, .advantage-section {
  margin-bottom: 50px;
}

h2 {
  font-size: 1.8rem;
  color: #333;
  margin-bottom: 20px;
  position: relative;
  padding-bottom: 10px;
}

h2::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 60px;
  height: 3px;
  background-color: #1890ff;
}

.intro-section p {
  font-size: 1.1rem;
  line-height: 1.6;
  color: #555;
  margin-bottom: 15px;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 25px;
}

.feature-item {
  background-color: #f8f9fa;
  padding: 25px;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.feature-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}

.feature-item h3 {
  color: #1890ff;
  margin-top: 0;
  margin-bottom: 15px;
  font-size: 1.3rem;
}

.feature-item p {
  color: #666;
  line-height: 1.5;
}

.advantage-list {
  list-style: none;
  padding: 0;
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}

.advantage-list li {
  background-color: #fff;
  padding: 20px;
  border-left: 4px solid #1890ff;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05);
}

.advantage-list strong {
  display: block;
  font-size: 1.2rem;
  margin-bottom: 10px;
  color: #333;
}

.advantage-list p {
  margin: 0;
  color: #666;
}

.login-section {
  text-align: center;
  background-color: #f8f9fa;
  padding: 40px 20px;
  border-radius: 8px;
  margin-bottom: 30px;
}

.login-section h2 {
  text-align: center;
}

.login-section h2::after {
  left: 50%;
  transform: translateX(-50%);
}

.login-button {
  display: inline-block;
  margin-top: 20px;
  background-color: #1890ff;
  color: white;
  padding: 12px 30px;
  border-radius: 4px;
  text-decoration: none;
  font-weight: bold;
  transition: background-color 0.3s;
}

.login-button:hover {
  background-color: #40a9ff;
}

@media (max-width: 768px) {
  .intro-banner h1 {
    font-size: 2rem;
  }
  
  .features-grid, .advantage-list {
    grid-template-columns: 1fr;
  }
  
  .advantage-list li {
    margin-bottom: 15px;
  }
}
</style> 