<template>
  <div class="home-page">
    <div class="main-content">
      <!-- 主横幅区域 -->
      <div class="banner">
        <div class="container">
          <div class="banner-content">
            <h1>企业人力资源管理一站式服务</h1>
            <p>为您提供专业的人才招聘、HR咨询、劳务外包等全方位人力资源解决方案</p>
            <div class="banner-buttons">
              <a @click.prevent="showJobSeekPopup" class="btn primary">我要求职</a>
              <a @click.prevent="showHirePopup" class="btn secondary">我要招人</a>
            </div>
          </div>
        </div>
      </div>

      <!-- 服务介绍区域 -->
      <div class="services section" ref="serviceSection" :class="{ 'fade-in-up': isVisible }">
        <div class="container">
          <h2 class="section-title">我们的服务</h2>
          <div class="row">
            <div class="service-card col col-md-6 col-xs-12">
              <a href="#" class="card" @click.prevent="showJobSeekPopup">
                <div class="icon"><i class="fas fa-search"></i></div>
                <h3>睿才招聘网</h3>
                <p>企业招聘</p>
                <p>人才求职</p>
              </a>
            </div>
            <div class="service-card col col-md-6 col-xs-12">
              <router-link :to="{ name: 'hr' }" class="card">
                <div class="icon"><i class="fas fa-users"></i></div>
                <h3>HR管理咨询</h3>
                <p> 为企业提供人力资源管理诊断，HR全模块的设计及优化，以及落地管理辅导。</p>
              </router-link>
            </div>
            <div class="service-card col col-md-6 col-xs-12">
              <router-link :to="{ name: 'service' }" class="card">
                <div class="icon"><i class="fas fa-handshake"></i></div>
                <h3>劳务派遣</h3>
                <p>为企业提供灵活用工解决方案，转移用工风险，降低用工成本</p>
              </router-link>
            </div>
            <div class="service-card col col-md-6 col-xs-12">
              <router-link :to="{ name: 'ehrIntro' }" class="card">
                <div class="icon"><i class="fas fa-robot"></i></div>
                <h3>e-HR数智化管理系统</h3>
                <p>结合人力资源管理变革，打造数智化HR管理平台，实现人力资源数字化转型</p>
              </router-link>
            </div>
          </div>
        </div>
      </div>

      <!-- 关于我们区域 -->
      <div class="about-us section">
        <div class="container">
          <div class="row">
            <div class="about-content col col-md-6 col-xs-12">
              <h2>关于睿才</h2>
              <p>湖北睿才是一家秉持"专业、高效、创新"理念的人力资源服务公司，与省市多家权威机构深度合作，拥有高级人力资源管理师和专业顾问团队，致力于为企业提供全方位的人力资源解决方案。</p>
              <p>我们的业务范围包括人才招聘、HR咨询、劳务派遣、人事外包等多个领域，通过整合各方资源，为客户创造最大化的价值。</p>
              <router-link :to="{ name: 'aboutIntro' }" class="btn outline">了解更多</router-link>
            </div>
            <div class="about-image col col-md-6 col-xs-12">
              <img src="/images/logoicon.png" alt="关于睿才" />
            </div>
          </div>
        </div>
      </div>

      <!-- 客户案例区域 -->
      <div class="clients section">
        <div class="container">
          <h2 class="section-title">合作客户</h2>
          <div class="client-logos">
            <div class="client-logo" v-for="logo in customerLogos" :key="logo.name">
              <img :src="logo.path" :alt="logo.name" class="customer-logo-img">
            </div>
          </div>
        </div>
      </div>

      <!-- 联系我们区域 -->
      <div class="contact-section section">
        <div class="container">
          <h2 class="section-title">联系我们</h2>
          <div class="row">
            <div class="contact-info col col-md-6 col-xs-12">
              <div class="contact-item">
                <div class="icon"><i class="fas fa-map-marker-alt"></i></div>
                <div class="text">
                  <h4>公司地址</h4>
                  <p>湖北省荆门市东宝区人力资源产业园A2栋三楼</p>
                </div>
              </div>
              <div class="contact-item">
                <div class="icon"><i class="fas fa-phone"></i></div>
                <div class="text">
                  <h4>联系电话</h4>
                  <p>18572661888</p>
                </div>
              </div>
              <div class="contact-item">
                <div class="icon"><i class="fas fa-envelope"></i></div>
                <div class="text">
                  <h4>电子邮箱</h4>
                  <p>18672661888@rchrbp.com</p>
                </div>
              </div>
            </div>
            <div class="contact-form col col-md-6 col-xs-12">
              <form @submit.prevent="handleSubmitMessage">
                <div class="form-group">
                  <input type="text" placeholder="您的姓名" v-model="contactName" />
                </div>
                <div class="form-group">
                  <input type="email" placeholder="您的邮箱" v-model="contactEmail" />
                </div>
                <div class="form-group">
                  <textarea placeholder="您的留言" v-model="contactMessage"></textarea>
                </div>
                <button class="btn primary" type="submit">发送留言</button>
              </form>
            </div>
          </div>
        </div>
      </div>
    </div>
    <Footer />
    <!-- 弹窗组件 -->
    <MessagePopup
      title="功能开发中"
      message="求职功能暂未开放，敬请期待！"
      v-model:visible="jobSeekPopupVisible"
    />
    
    <MessagePopup
      title="功能开发中"
      message="招聘功能暂未开放，敬请期待！"
      v-model:visible="hirePopupVisible"
    />
    <MessagePopup
      title="功能开发中"
      message="功能还未完善，敬请期待！"
      v-model:visible="messagePopupVisible"
    />
  </div>
</template>

<script>
import { ref, onMounted, onUnmounted } from 'vue';
import MessagePopup from './MessagePopup.vue';
import Footer from './Footer.vue';

export default {
  name: 'Home',
  components: {
    MessagePopup,
    Footer
  },
  setup() {
    const serviceSection = ref(null);
    const isVisible = ref(false);
    const jobSeekPopupVisible = ref(false);
    // hirePopupVisible和留言弹窗共用
    const hirePopupVisible = ref(false);
    // 留言表单相关
    const contactName = ref('');
    const contactEmail = ref('');
    const contactMessage = ref('');
    // hirePopupVisible和messagePopupVisible合并
    const messagePopupVisible = ref(false);
    let observer = null;
    
    // 客户logo数据
    const customerLogos = [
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
      { name: '麦麦', path: '/images/customer/maimai.png' },
      { name: '农谷', path: '/images/customer/nonggu.png' },
      { name: '士尼曼', path: '/images/customer/shiniman.png' },
      { name: '亚丹', path: '/images/customer/yadan.png' },
      { name: '依照', path: '/images/customer/yiliao.png' },
      { name: '伊仕利', path: '/images/customer/yishili.png' },
      { name: '永创新', path: '/images/customer/yongchuangxin.png' },
      { name: '中贺', path: '/images/customer/zhonghe.png' }
    ];

    onMounted(() => {
      observer = new window.IntersectionObserver(
        ([entry]) => {
          if (entry.isIntersecting) {
            isVisible.value = true;
            observer.disconnect();
          }
        },
        { threshold: 0.2 }
      );
      if (serviceSection.value) {
        observer.observe(serviceSection.value);
      }
    });

    onUnmounted(() => {
      if (observer) observer.disconnect();
    });

    const showJobSeekPopup = () => {
      jobSeekPopupVisible.value = true;
    };

    // "我要招人"和留言都弹同一个弹窗
    const showHirePopup = () => {
      messagePopupVisible.value = true;
    };

    // 发送留言
    const handleSubmitMessage = () => {
      // 这里不校验内容，直接弹窗
      messagePopupVisible.value = true;
      contactName.value = '';
      contactEmail.value = '';
      contactMessage.value = '';
    };

    return { 
      serviceSection, 
      isVisible, 
      customerLogos, 
      jobSeekPopupVisible, 
      // hirePopupVisible不再暴露
      showJobSeekPopup,
      showHirePopup,
      contactName,
      contactEmail,
      contactMessage,
      messagePopupVisible,
      handleSubmitMessage
    };
  }
}
</script>

<style scoped>
.home-page {
  min-height: 100vh;
}

/* 通用节样式 */
.section {
  padding: 80px 0;
}

.section-title {
  text-align: center;
  margin-bottom: 50px;
  font-size: 32px;
  color: #333;
  position: relative;
}

.section-title:after {
  content: '';
  position: absolute;
  bottom: -15px;
  left: 50%;
  transform: translateX(-50%);
  width: 60px;
  height: 3px;
  background-color: #1890ff;
}

/* 横幅区域 */
.banner {
  height: 600px;
  /* background-image: linear-gradient(rgba(0, 0, 0, 0.6), rgba(0, 0, 0, 0.6)), url('https://via.placeholder.com/1920x600'); */
  background-image: linear-gradient(rgba(0, 0, 0, 0.5), rgba(0, 0, 0, 0.5)), url('/images/banner1.jpg');
  background-size: cover;
  background-position: center;
  color: white;
  display: flex;
  align-items: center;
  text-align: center;
}

.banner-content {
  max-width: 800px;
  margin: 0 auto;
  padding: 0 20px;
}

.banner-content h1 {
  font-size: 42px;
  margin-bottom: 20px;
}

.banner-content p {
  font-size: 18px;
  margin-bottom: 30px;
}

.banner-buttons {
  display: flex;
  justify-content: center;
  gap: 20px;
}

/* 按钮样式 */
.btn {
  display: inline-block;
  padding: 12px 30px;
  border-radius: 4px;
  text-decoration: none;
  font-weight: 500;
  font-size: 16px;
  transition: all 0.3s;
  cursor: pointer;
  border: none;
}

.btn.primary {
  background-color: #1890ff;
  color: white;
}

.btn.primary:hover {
  background-color: #40a9ff;
}

.btn.secondary {
  background-color: white;
  color: #1890ff;
}

.btn.secondary:hover {
  background-color: #f0f0f0;
}

.btn.outline {
  border: 2px solid #1890ff;
  color: #1890ff;
  background-color: transparent;
}

.btn.outline:hover {
  background-color: #1890ff;
  color: white;
}

/* 服务卡片样式 */
.services {
  background-color: #f8f9fa;
}

.service-card {
  margin-bottom: 30px;
}

.service-card .card {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
  padding: 30px;
  margin-bottom: 30px;
  text-align: center;
  transition: all 0.3s ease;
  height: 100%;
  display: block;
  text-decoration: none;
  color: inherit;
}

.service-card .card:hover {
  transform: translateY(-10px);
  box-shadow: 0 15px 30px rgba(0, 0, 0, 0.15);
}

.service-card .icon {
  font-size: 40px;
  color: #1890ff;
  margin-bottom: 20px;
}

.service-card h3 {
  font-size: 24px;
  margin-bottom: 15px;
  color: #333;
}

.service-card p {
  color: #666;
  line-height: 1.6;
}

/* 关于我们区域 */
.about-us {
  background-color: white;
}

.about-content h2 {
  font-size: 32px;
  margin-bottom: 20px;
  color: #333;
}

.about-content p {
  margin-bottom: 15px;
  color: #666;
  line-height: 1.8;
}

.about-content .btn {
  margin-top: 20px;
}

.about-image {
  display: flex;
  align-items: center;
  justify-content: center;
}

.about-image img {
  max-width: 100%;
  height: auto;
  max-height: 300px;
}

/* 客户区域 */
.clients {
  background-color: #f8f9fa;
  padding: 60px 0;
}

.client-logos {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 30px;
  margin-top: 40px;
}

.client-logo {
  width: calc(20% - 30px);
  min-width: 120px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
  padding: 15px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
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

.logo-placeholder {
  background-color: #e9ecef;
  height: 80px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 4px;
  color: #666;
  font-weight: 500;
}

/* 联系区域 */
.contact-section {
  background-color: white;
}

.contact-item {
  display: flex;
  margin-bottom: 30px;
}

.contact-item .icon {
  font-size: 24px;
  color: #1890ff;
  margin-right: 20px;
  min-width: 40px;
  text-align: center;
}

.contact-item h4 {
  margin: 0 0 5px 0;
  color: #333;
}

.contact-item p {
  margin: 0;
  color: #666;
}

.contact-form form {
  background-color: #f8f9fa;
  padding: 30px;
  border-radius: 8px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group input,
.form-group textarea {
  width: 100%;
  padding: 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
}

.form-group textarea {
  height: 120px;
  resize: vertical;
}

/* 页脚 */
.footer {
  background-color: #333;
  color: white;
  padding: 20px 0;
  text-align: center;
}

.copyright p {
  margin: 0;
  font-size: 14px;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .banner-content h1 {
    font-size: 36px;
  }
  
  .section {
    padding: 60px 0;
  }
}

@media (max-width: 992px) {
  .banner {
    height: 500px;
  }
  
  .banner-content h1 {
    font-size: 32px;
  }
  
  .section-title {
    font-size: 28px;
  }
}

@media (max-width: 768px) {
  .banner {
    height: 400px;
  }
  
  .banner-content h1 {
    font-size: 28px;
  }
  
  .banner-content p {
    font-size: 16px;
  }
  
  .section {
    padding: 50px 0;
  }
  
  .section-title {
    margin-bottom: 30px;
  }
  
  .about-image {
    margin-top: 30px;
  }
  
  .contact-form {
    margin-top: 30px;
  }
}

@media (max-width: 576px) {
  .banner {
    height: 350px;
  }
  
  .banner-content h1 {
    font-size: 24px;
    margin-bottom: 15px;
  }
  
  .banner-content p {
    font-size: 14px;
    margin-bottom: 20px;
  }
  
  .banner-buttons {
    flex-direction: column;
    gap: 10px;
  }
  
  .btn {
    padding: 10px 20px;
    font-size: 14px;
  }
  
  .section {
    padding: 40px 0;
  }
  
  .section-title {
    font-size: 24px;
  }
}

.fade-in-up {
  opacity: 1 !important;
  transform: translateY(0) !important;
  transition: opacity 0.8s, transform 0.8s;
}
.services.section {
  opacity: 0;
  transform: translateY(40px);
  transition: opacity 0.8s, transform 0.8s;
}
</style>