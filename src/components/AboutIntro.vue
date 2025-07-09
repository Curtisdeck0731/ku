<template>
  <div class="about-intro">
    <div class="container">
      <h1>睿才简介</h1>
      <div class="content">
        <p>睿才是一家致力于提供全方位人力资源服务的企业，成立以来，我们始终秉持"专业、高效、创新"的理念，为众多企业提供优质的人力资源解决方案。</p>
        <p>我们的业务范围包括人才招聘、HR咨询、劳务派遣、人事外包等多个领域，通过整合各方资源，为客户创造最大化的价值。</p>
        <p>睿才拥有一支经验丰富、专业素养高的团队，我们深入理解各行业人才需求，能够精准匹配企业与人才，实现双赢。</p>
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
          <!-- <div class="timeline-item">
            <div class="year">2015</div>
            <div class="event">
              <h4>公司成立</h4>
              <p>睿才人力资源服务有限公司正式成立，开始提供基础人力资源服务。</p>
            </div>
          </div>
          <div class="timeline-item">
            <div class="year">2017</div>
            <div class="event">
              <h4>业务扩展</h4>
              <p>拓展业务范围，增加HR管理咨询服务，客户数量突破100家。</p>
            </div>
          </div>
          <div class="timeline-item">
            <div class="year">2019</div>
            <div class="event">
              <h4>技术升级</h4>
              <p>推出e-HR系统，开始向数字化人力资源服务转型，提升服务效率。</p>
            </div>
          </div>
          <div class="timeline-item">
            <div class="year">2022</div>
            <div class="event">
              <h4>AI赋能</h4>
              <p>引入AI技术，推出智能招聘解决方案，实现人才精准匹配。</p>
            </div>
          </div> -->
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'AboutIntro'
}
</script>

<style scoped>
.about-intro {
  padding: 80px 0;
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

/* 发展历程 */
.history h2 {
  text-align: center;
  margin-bottom: 50px;
  font-size: 28px;
  color: #333;
  position: relative;
}

.history h2:after {
  content: '';
  position: absolute;
  bottom: -15px;
  left: 50%;
  transform: translateX(-50%);
  width: 40px;
  height: 2px;
  background-color: #1890ff;
}

.timeline {
  position: relative;
  max-width: 800px;
  margin: 0 auto;
}

.timeline:before {
  content: '';
  position: absolute;
  top: 0;
  bottom: 0;
  left: 120px;
  width: 2px;
  background-color: #e9ecef;
}

.timeline-item {
  position: relative;
  padding-left: 160px;
  margin-bottom: 50px;
}

.timeline-item:last-child {
  margin-bottom: 0;
}

.timeline-item .year {
  position: absolute;
  left: 0;
  width: 100px;
  text-align: right;
  font-size: 24px;
  font-weight: bold;
  color: #1890ff;
}

.timeline-item .event {
  position: relative;
}

.timeline-item .event:before {
  content: '';
  position: absolute;
  left: -50px;
  top: 5px;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  background-color: #1890ff;
  border: 3px solid #fff;
  box-shadow: 0 0 0 2px #1890ff;
}

.timeline-item .event h4 {
  margin-bottom: 10px;
  font-size: 20px;
  color: #333;
}

.timeline-item .event p {
  color: #666;
  line-height: 1.6;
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
    font-size: 26px;
    margin-bottom: 40px;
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
    left: 80px;
  }
  
  .timeline-item {
    padding-left: 120px;
  }
  
  .timeline-item .year {
    width: 60px;
    font-size: 20px;
  }
  
  .timeline-item .event:before {
    left: -30px;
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
    left: 30px;
  }
  
  .timeline-item {
    padding-left: 70px;
    margin-bottom: 40px;
  }
  
  .timeline-item .year {
    width: auto;
    text-align: left;
    font-size: 18px;
    top: -30px;
    left: 70px;
  }
  
  .timeline-item .event:before {
    left: -30px;
    top: -25px;
  }
  
  .timeline-item .event h4 {
    font-size: 18px;
  }
}
</style> 