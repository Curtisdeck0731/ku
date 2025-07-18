<template>
  <div class="headhunt-page">
    <div class="main-content">
      <!-- 顶部横幅 -->
      <div class="banner">
        <img src="/images/banner/banner-contact.jpg" alt="联系我们横幅" class="banner-img" />
        <div class="banner-overlay"></div>
        <div class="container">
          <div class="banner-content">
            <h1>猎头服务</h1>
            <p>为企业精准寻访中高端人才，助力企业腾飞</p>
          </div>
        </div>
      </div>

      <!-- 服务简介 -->
      <div class="section intro-section">
        <div class="container"> 
          <h2 class="section-title">什么是猎头服务？</h2>
          <p class="intro-text">
            湖北睿才人力资源公司猎头服务，专注于为企业精准寻访中高端管理、技术及稀缺人才。我们拥有专业的顾问团队和丰富的行业资源，致力于为企业解决高端人才招聘难题，提升企业核心竞争力。
          </p>
        </div>
      </div>

      <!-- 服务流程 -->
      <div class="section process-section">
        <div class="container">
          <h2 class="section-title">服务流程</h2>
          <div class="process-steps">
            <div class="step">
              <div class="step-num">1</div>
              <div class="step-title">需求沟通</div>
              <div class="step-desc">与企业深入沟通，明确岗位需求与人才画像</div>
            </div>
            <div class="step">
              <div class="step-num">2</div>
              <div class="step-title">定向寻访</div>
              <div class="step-desc">依托行业资源，定向挖掘、筛选优质候选人</div>
            </div>
            <div class="step">
              <div class="step-num">3</div>
              <div class="step-title">专业评估</div>
              <div class="step-desc">多维度评估候选人，确保人岗匹配</div>
            </div>
            <div class="step">
              <div class="step-num">4</div>
              <div class="step-title">推荐面试</div>
              <div class="step-desc">推荐合适人选，协助企业高效面试</div>
            </div>
            <div class="step">
              <div class="step-num">5</div>
              <div class="step-title">入职跟进</div>
              <div class="step-desc">候选人入职后持续跟进，助力顺利融入</div>
            </div>
          </div>
        </div>
      </div>

      <!-- 我们的优势 -->
      <div class="section advantage-section">
        <div class="container">
          <h2 class="section-title">我们的优势</h2>
          <div class="advantages">
            <div class="advantage-item">
              <div class="icon">🎯</div>
              <h3>精准高效</h3>
              <p>深度理解企业需求，精准匹配高端人才，推荐速度快</p>
            </div>
            <div class="advantage-item">
              <div class="icon">🤝</div>
              <h3>专业团队</h3>
              <p>资深猎头顾问，丰富行业经验，服务流程规范</p>
            </div>
            <div class="advantage-item">
              <div class="icon">🔒</div>
              <h3>信息保密</h3>
              <p>严格保护企业与候选人信息安全，合作更安心</p>
            </div>
            <div class="advantage-item">
              <div class="icon">🌐</div>
              <h3>资源广泛</h3>
              <p>覆盖多行业中高端人才库，满足多样化招聘需求</p>
            </div>
          </div>
        </div>
      </div>

      <!-- 合作企业（可选） -->
      <div class="section clients-section">
        <div class="container">
          <h2 class="section-title">合作企业</h2>
          <div class="client-logos">
            <div class="client-logo" v-for="logo in customerLogos" :key="logo.name">
              <img :src="logo.path" :alt="logo.name" class="customer-logo-img">
            </div>
          </div>
        </div>
      </div>

      <!-- 联系我们 -->
      <div class="section contact-section">
        <div class="container">
          <h2 class="section-title">联系我们</h2>
          <div class="contact-info">
            <div class="contact-item">
              <span class="icon">📞</span>
              <span>电话：18572661888</span>
            </div>
            <div class="contact-item">
              <span class="icon">📧</span>
              <span>邮箱：18672661888@ruicai.com</span>
            </div>
            <div class="contact-item">
              <span class="icon">📍</span>
              <span>地址：湖北省荆门市东宝区人力资源产业园A2栋三楼</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Contact',
  data() {
    return {
      customerLogos: [
        { name: '长城', path: '/images/customer/changcheng.png' },
        { name: '联想', path: '/images/customer/lenovo.png' },
        { name: '天猫', path: '/images/customer/tianmao.png' },
        { name: '五菱', path: '/images/customer/wuling.png' },
        { name: '百威', path: '/images/customer/baiwei.png' },
        { name: '格林美', path: '/images/customer/gelinmei.png' },
        { name: '国华', path: '/images/customer/guohua.png' },
        { name: '亨特', path: '/images/customer/hangte.png' },
        { name: '科顺', path: '/images/customer/keshun.png' },
        { name: '凌轮', path: '/images/customer/linglong.png' },
        { name: '零食', path: '/images/customer/lingshi.png' },
        { name: '麦麦', path: '/images/customer/maimai.png' }
      ]
    }
  }
}
</script>

<style scoped>
.headhunt-page {
  background: #f8f9fa;
}
.banner {
  position: relative;
  height: 320px;
  display: flex;
  align-items: center;
  overflow: hidden;
}
.banner-img {
  position: absolute;
  left: 0; top: 0; width: 100%; height: 100%;
  object-fit: cover;
  z-index: 0;
  opacity: 0.7;
}
.banner-overlay {
  position: absolute;
  left: 0; top: 0; width: 100%; height: 100%;
  background: rgba(0,0,0,0.45);
  z-index: 1;
}
.banner-content, .container {
  position: relative;
  z-index: 2;
}
.banner-content {
  max-width: 700px;
  margin: 0 auto;
  text-align: center;
  color: #fff;
}
.banner-content h1 {
  font-size: 48px;
  margin-bottom: 18px;
  color: #fff;
}
.banner-content p {
  font-size: 22px;
  color: #fff;
}
.section {
  padding: 60px 0;
  background: #fff;
}
.section-title {
  text-align: center;
  font-size: 32px;
  color: #1890ff;
  margin-bottom: 36px;
}
.intro-text {
  font-size: 18px;
  color: #444;
  text-align: center;
  max-width: 800px;
  margin: 0 auto;
}
.process-steps {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 32px;
}
.step {
  background: #f0f6ff;
  border-radius: 8px;
  padding: 24px 32px;
  width: 200px;
  text-align: center;
  box-shadow: 0 2px 8px rgba(24,144,255,0.08);
}
.step-num {
  font-size: 32px;
  color: #1890ff;
  font-weight: bold;
}
.step-title {
  font-size: 20px;
  margin: 12px 0 8px;
  color: #333;
}
.step-desc {
  color: #666;
  font-size: 15px;
}
.advantages {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 32px;
}
.advantage-item {
  background: #f0f6ff;
  border-radius: 8px;
  padding: 28px 32px;
  width: 220px;
  text-align: center;
  box-shadow: 0 2px 8px rgba(24,144,255,0.08);
}
.advantage-item .icon {
  font-size: 32px;
  margin-bottom: 10px;
}
.advantage-item h3 {
  font-size: 20px;
  margin-bottom: 8px;
  color: #333;
}
.advantage-item p {
  color: #666;
  font-size: 15px;
}
.clients-section {
  background: #f8f9fa;
}
.client-logos {
  display: flex;
  justify-content: center;
  gap: 32px;
  flex-wrap: wrap;
}
.client-logo {
  width: calc(25% - 32px);
  min-width: 120px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
  padding: 15px;
  background: #ffffff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  transition: transform 0.3s, box-shadow 0.3s;
}
.client-logo:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
}
.customer-logo-img {
  max-width: 100%;
  max-height: 60px;
  object-fit: contain;
}
.contact-section {
  background: #fff;
}
.contact-info {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 18px;
  font-size: 18px;
}
.contact-item .icon {
  margin-right: 8px;
  font-size: 20px;
}
@media (max-width: 900px) {
  .process-steps, .advantages, .client-logos {
    flex-direction: column;
    align-items: center;
  }
  .step, .advantage-item {
    width: 90%;
    min-width: 180px;
  }
}
</style>