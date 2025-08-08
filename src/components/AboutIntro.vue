<template>
  <div class="about-intro">
    <div class="main-content">
      <div class="banner-carousel">
        <div class="carousel-container" ref="carouselContainer">
          <div 
            class="carousel-item"
            v-for="(image, index) in bannerImages"
            :key="index"
            :class="{ active: currentSlide === index }"
          >
            <img :src="image.src" :alt="image.alt" />
          </div>
          
          <!-- 左右点击区域 -->
          <div class="carousel-click-left" @click="prevSlide"></div>
          <div class="carousel-click-right" @click="nextSlide"></div>
          
          <!-- 只保留指示器 -->
          <div class="carousel-indicators">
            <span
              v-for="(image, index) in bannerImages" 
              :key="index" 
              :class="{ active: currentSlide === index }"
              @click="goToSlide(index)"
            ></span>
          </div>
        </div>
      </div>
      
      <div class="container">
        <h1>睿才简介</h1>
        <div class="content">
          <p>湖北睿才是一家专业的人力资源服务公司，与湖北省中小企业商会、湖北省职业经理人协会、荆门市新的社会阶层人士联谊会、荆门市人力资源管理师协会，佛山森普咨询（精益生产）深度合作，拥有经验丰富的国家高级企业人力资源管理师、高级企业管理咨询师、高级培训讲师、精益生产导师及优秀的职业经理人和HRD管理团队。</p>
          <p>睿才是一家致力于提供全方位人力资源服务的专业机构，成立以来始终秉持"专业、高效、创新"的理念，为众多企业提供优质的人力资源解决方案。</p>
          <p>我们的业务范围包括人才招聘、HR咨询、劳务派遣、人事外包等多个领域，通过整合各方资源，为客户创造最大化的价值。</p>
        </div>
        
        <div class="company-info">
          <div class="row">
            <div class="info-item col col-md-6 col-xs-12">
              <div class="info-card">
                <div class="icon">
                  <i class="fas fa-bullseye"></i>
                </div>
                <h3>我们的使命</h3>
                <p>为企业提供专业、高效、创新的人力资源服务，成为企业人力资源管理的战略伙伴。</p>
              </div>
            </div>
            <div class="info-item col col-md-6 col-xs-12">
              <div class="info-card">
                <div class="icon">
                  <i class="fas fa-eye"></i>
                </div>
                <h3>我们的愿景</h3>
                <p>打造中国领先的人力资源服务平台，推动中国人力资源行业的发展与变革。</p>
              </div>
            </div>
          </div>
        </div>
        
        <div class="history">
          <h2>发展历程</h2>
          <div class="timeline">
            <div class="timeline-item">
              <div class="year">2020</div>
              <div class="event">
                <h4>公司成立</h4>
                <p>湖北睿才于2020年在清河万达成立，当年即与格林美、东方海外物流等大型企业签订合作协议。</p>
              </div>
            </div>
            <div class="timeline-item">
              <div class="year">2021</div>
              <div class="event">
                <h4>分公司成立</h4>
                <p>湖北睿才东宝分公司在东宝人力资源产业园招商成立，与航特装备、永创鑫、诗尼曼等企业提供服务。</p>
              </div>
            </div>
            <div class="timeline-item">
              <div class="year">2022</div>
              <div class="event">
                <h4>襄阳公司成立</h4>
                <p>湖北睿才襄阳公司在襄阳南漳成立，抢占襄阳地区市场，发掘南漳县富余人力，计划与襄阳比亚迪达成服务合作。</p>
              </div>
            </div>
            <div class="timeline-item">
              <div class="year">2023</div>
              <div class="event">
                <h4>零工驿站项目</h4>
                <p>湖北睿才东宝区零工驿站开始运营发掘区域零散劳动力解决零工就业，更好的服务企业。</p>
              </div>
            </div>
          </div>
        </div>
        
        <div class="cooperation">
          <h2>合作伙伴</h2>
          <div class="partners">
            <div class="partner-item">湖北省中小企业商会</div>
            <div class="partner-item">湖北省职业经理人协会</div>
            <div class="partner-item">荆门市新的社会阶层人士联谊会</div>
            <div class="partner-item">荆门市人力资源管理师协会</div>
            <div class="partner-item">佛山森普咨询（精益生产）</div>
          </div>
        </div>
      </div>
    </div>
    <Footer />
  </div>
</template>

<script>
export default {
  name: 'AboutIntro',
  data() {
    return {
      timelineAnimated: false,
      currentSlide: 0,
      autoplayInterval: null,
      bannerImages: [
        { src: '/images/banner/ruicaidoor.jpg', alt: '睿才门店' },
        { src: '/images/banner/hr.jpg', alt: '人力资源服务' },
        { src: '/images/banner/jiechu.jpg', alt: '优秀人才' }
      ]
    }
  },
  mounted() {
    this.initAnimation();
    this.startAutoplay();
    window.addEventListener('scroll', this.handleScroll);
    
    // 初始检查
    this.$nextTick(() => {
      this.handleScroll();
    });
  },
  beforeUnmount() {
    window.removeEventListener('scroll', this.handleScroll);
    clearInterval(this.autoplayInterval);
  },
  methods: {
    // 轮播图方法
    startAutoplay() {
      this.autoplayInterval = setInterval(() => {
        this.nextSlide();
      }, 5000); // 每5秒切换一次
    },
    nextSlide() {
      this.currentSlide = (this.currentSlide + 1) % this.bannerImages.length;
    },
    prevSlide() {
      this.currentSlide = (this.currentSlide - 1 + this.bannerImages.length) % this.bannerImages.length;
    },
    goToSlide(index) {
      this.currentSlide = index;
    },
    
    // 时间线动画方法（保留原有方法）
    initAnimation() {
      // 初始化时间线项目，默认隐藏
      const timelineItems = document.querySelectorAll('.timeline-item');
      timelineItems.forEach((item, index) => {
        item.style.opacity = '0';
        item.style.transform = 'translateY(30px)';
      });
    },
    handleScroll() {
      // 如果已经执行过动画，则不再触发
      if (this.timelineAnimated) return;
      
      // 检测发展历程标题是否进入视口
      const historySection = document.querySelector('.history h2');
      if (!historySection) return;
      
      const rect = historySection.getBoundingClientRect();
      const isVisible = rect.top <= window.innerHeight * 0.8;
      
      if (isVisible) {
        this.timelineAnimated = true; // 标记为已执行动画
        this.animateTimeline();
      }
    },
    animateTimeline() {
      const timelineItems = document.querySelectorAll('.timeline-item');
      
      timelineItems.forEach((item, index) => {
        setTimeout(() => {
          item.style.opacity = '1';
          item.style.transform = 'translateY(0)';
        }, 200 + index * 200); // 减少初始延迟和项目之间的间隔
      });
    }
  }
}
</script>

<style scoped>
/* 轮播图样式 */
.banner-carousel {
  width: 100%;
  margin-bottom: 40px; /* 减少轮播图与内容之间的间距 */
  overflow: hidden;
}

.carousel-container {
  position: relative;
  width: 100%;
  height: 650px; /* 从500px增加到650px */
  overflow: hidden;
}

.carousel-item {
  position: absolute;
  width: 100%;
  height: 100%;
  opacity: 0;
  transition: opacity 1s ease-in-out;
}

.carousel-item.active {
  opacity: 1;
}

.carousel-item img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* 左右点击区域 */
.carousel-click-left,
.carousel-click-right {
  position: absolute;
  top: 0;
  height: 100%;
  width: 30%;
  z-index: 2;
  cursor: pointer;
}

.carousel-click-left {
  left: 0;
  background: linear-gradient(to right, rgba(0,0,0,0.15) 0%, rgba(0,0,0,0) 100%);
  opacity: 0;
  transition: opacity 0.3s ease;
}

.carousel-click-right {
  right: 0;
  background: linear-gradient(to left, rgba(0,0,0,0.15) 0%, rgba(0,0,0,0) 100%);
  opacity: 0;
  transition: opacity 0.3s ease;
}

.carousel-click-left:hover,
.carousel-click-right:hover {
  opacity: 0.8;
}

/* 指示器放在底部中央 */
.carousel-indicators {
  position: absolute;
  bottom: 20px;
  width: 100%;
  display: flex;
  justify-content: center;
  gap: 10px;
  z-index: 3;
}

.carousel-indicators span {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background-color: rgba(255, 255, 255, 0.5);
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.carousel-indicators span.active {
  background-color: white;
}

/* 原有样式保持不变 */
.about-intro {
  padding: 0 0 80px 0; /* 修改上内边距为0，保留下内边距 */
}

.about-intro h1 {
  text-align: center;
  margin-bottom: 50px;
  color: #333;
  font-size: 36px;
  position: relative;
}

.about-intro h1:after {
  content: '';
  position: absolute;
  bottom: -15px;
  left: 50%;
  transform: translateX(-50%);
  width: 60px;
  height: 3px;
  background-color: #1890ff;
}

.content {
  line-height: 1.8;
  font-size: 16px;
  max-width: 800px;
  margin: 0 auto 60px;
}

.content p {
  margin-bottom: 20px;
  color: #666;
}

/* 公司信息卡片 */
.company-info {
  margin-bottom: 80px;
}

.info-item {
  margin-bottom: 30px;
}

.info-card {
  background-color: #f8f9fa;
  border-radius: 8px;
  padding: 30px;
  height: 100%;
  transition: transform 0.3s, box-shadow 0.3s;
  text-align: center;
}

.info-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
}

.info-card .icon {
  font-size: 40px;
  color: #1890ff;
  margin-bottom: 20px;
}

.info-card h3 {
  margin-bottom: 15px;
  font-size: 22px;
  color: #333;
}

.info-card p {
  color: #666;
}

/* 合作伙伴 */
.cooperation {
  margin-top: 80px;
  margin-bottom: 80px;
}

.cooperation h2 {
  text-align: center;
  margin-bottom: 50px;
  font-size: 28px;
  color: #333;
  position: relative;
}

.cooperation h2:after {
  content: '';
  position: absolute;
  bottom: -15px;
  left: 50%;
  transform: translateX(-50%);
  width: 40px;
  height: 2px;
  background-color: #1890ff;
}

.partners {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 20px;
  max-width: 800px;
  margin: 0 auto;
}

.partner-item {
  background-color: #f0f6ff;
  padding: 15px 25px;
  border-radius: 6px;
  color: #1890ff;
  font-weight: 500;
  box-shadow: 0 2px 8px rgba(24,144,255,0.1);
  transition: transform 0.3s, box-shadow 0.3s;
}

.partner-item:hover {
  transform: translateY(-3px);
  box-shadow: 0 5px 15px rgba(24,144,255,0.2);
}

/* 发展历程 */
.history h2 {
  text-align: center;
  margin-bottom: 50px;
  font-size: 32px;
  color: #333;
  position: relative;
  font-weight: 700;
}

.history h2:after {
  content: '';
  position: absolute;
  bottom: -15px;
  left: 50%;
  transform: translateX(-50%);
  width: 60px;
  height: 3px;
  background-color: #1890ff;
}

.timeline {
  position: relative;
  max-width: 1100px;
  margin: 0 auto;
  padding: 20px 0;
}

.timeline:before {
  content: '';
  position: absolute;
  top: 0;
  bottom: 0;
  left: 180px;
  width: 1px;
  background-color: #e0e0e0;
}

.timeline-item {
  position: relative;
  padding-left: 180px;
  margin-bottom: 70px;
  transition: opacity 0.5s ease, transform 0.5s ease;
}

.timeline-item:last-child {
  margin-bottom: 0;
}

.timeline-item .year {
  position: absolute;
  left: 0;
  width: 160px;
  text-align: right;
  font-size: 32px;
  font-weight: 700;
  color: #1890ff;
  line-height: 1.2;
}

.timeline-item .event {
  position: relative;
  padding-left: 60px;
  max-width: 800px;
}

.timeline-item .event:before {
  content: '';
  position: absolute;
  left: -10px;
  top: 10px;
  width: 18px;
  height: 18px;
  border-radius: 50%;
  background-color: #1890ff;
  border: 3px solid #fff;
  box-shadow: 0 0 0 1px #1890ff;
  z-index: 1;
}

.timeline-item .event h4 {
  margin-bottom: 12px;
  font-size: 24px;
  color: #333;
  font-weight: 600;
}

.timeline-item .event p {
  color: #666;
  line-height: 1.8;
  font-size: 16px;
}

/* 响应式样式 */
@media (max-width: 992px) {
  .about-intro {
    padding: 60px 0;
  }
  
  .about-intro h1 {
    font-size: 32px;
    margin-bottom: 40px;
  }
  
  .content {
    margin-bottom: 50px;
  }
  
  .history h2 {
    font-size: 30px;
  }
}

@media (max-width: 768px) {
  .about-intro {
    padding: 50px 0;
  }
  
  .about-intro h1 {
    font-size: 28px;
  }
  
  .timeline:before {
    left: 100px;
  }
  
  .timeline-item {
    padding-left: 120px;
  }
  
  .timeline-item .year {
    width: 90px;
    font-size: 24px;
  }
  
  .timeline-item .event {
    padding-left: 30px;
  }
  
  .timeline-item .event:before {
    left: -10px;
  }
}

@media (max-width: 576px) {
  .about-intro {
    padding: 40px 0;
  }
  
  .about-intro h1 {
    font-size: 24px;
    margin-bottom: 30px;
  }
  
  .content {
    font-size: 15px;
    margin-bottom: 40px;
  }
  
  .timeline:before {
    left: 70px;
  }
  
  .timeline-item {
    padding-left: 90px;
  }
  
  .timeline-item .year {
    width: 60px;
    font-size: 20px;
  }
  
  .timeline-item .event h4 {
    font-size: 20px;
  }
}
</style> 