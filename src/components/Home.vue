<template>
  <div class="home-page">
    <!-- 主横幅区域 -->
    <div class="banner">
      <div class="container">
        <div class="banner-content">
          <h1>企业人力资源管理一站式服务</h1>
          <p>为您提供专业的人才招聘、HR咨询、劳务外包等全方位人力资源解决方案</p>
          <div class="banner-buttons">
            <router-link :to="{ name: 'service' }" class="btn primary">我要求职</router-link>
            <router-link :to="{ name: 'hire' }" class="btn secondary">我要招人</router-link>
          </div>
        </div>
      </div>
    </div>

    <!-- 服务介绍区域 -->
    <div class="services section">
      <div class="container">
        <h2 class="section-title">我们的服务</h2>
        <div class="row">
          <div class="service-card col col-md-6 col-xs-12">
            <router-link :to="{ name: 'service' }" class="card">
              <div class="icon"><i class="fas fa-search"></i></div>
              <h3>人才招聘</h3>
              <p>精准匹配企业需求，为您筛选最合适的人才，提升招聘效率</p>
            </router-link>
          </div>
          <div class="service-card col col-md-6 col-xs-12">
            <router-link :to="{ name: 'hr' }" class="card">
              <div class="icon"><i class="fas fa-users"></i></div>
              <h3>HR咨询</h3>
              <p>提供专业HR管理咨询，优化企业人力资源结构，提升管理效率</p>
            </router-link>
          </div>
          <div class="service-card col col-md-6 col-xs-12">
            <router-link :to="{ name: 'service' }" class="card">
              <div class="icon"><i class="fas fa-handshake"></i></div>
              <h3>劳务派遣</h3>
              <p>为企业提供灵活用工解决方案，减轻HR管理压力，降低用工成本</p>
            </router-link>
          </div>
          <div class="service-card col col-md-6 col-xs-12">
            <router-link :to="{ name: 'ehrIntro' }" class="card">
              <div class="icon"><i class="fas fa-robot"></i></div>
              <h3>数智e-HR系统</h3>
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
            <p>睿才是一家致力于提供全方位人力资源服务的专业机构，成立以来始终秉持"专业、高效、创新"的理念，为众多企业提供优质的人力资源解决方案。</p>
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
          <div class="client-logo" v-for="i in 6" :key="i">
            <div class="logo-placeholder">Client {{ i }}</div>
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
                <p>18672661888@ruicai.com</p>
              </div>
            </div>
          </div>
          <div class="contact-form col col-md-6 col-xs-12">
            <form>
              <div class="form-group">
                <input type="text" placeholder="您的姓名" />
              </div>
              <div class="form-group">
                <input type="email" placeholder="您的邮箱" />
              </div>
              <div class="form-group">
                <textarea placeholder="您的留言"></textarea>
              </div>
              <button class="btn primary">发送留言</button>
            </form>
          </div>
        </div>
      </div>
    </div>

    <!-- 页脚 -->
    <footer class="footer">
      <div class="container">
        <div class="copyright">
          <p>&copy; 2023 睿才人力资源服务有限公司. 版权所有</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
export default {
  name: 'Home'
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
}

.client-logos {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 30px;
}

.client-logo {
  width: calc(16.666% - 30px);
  min-width: 120px;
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
</style>