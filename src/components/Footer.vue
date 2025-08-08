<template>
  <footer class="site-footer">
    <div class="footer-main">
      <div class="footer-left">
        <div class="footer-nav">
          <a href="/" :class="{active: isActive('home')}">网站首页</a>
          <a href="/recruitment" :class="{active: isActive('recruitment')}">睿才招聘网</a>
          <a href="/hr" :class="{active: isActive('hr')}">HR管理咨询</a>
          <a href="/ehr" :class="{active: isActive('ehr')}">e-HR</a>
          <a href="/headhunt" :class="{active: isActive('headhunt')}">猎头劳务</a>
          <a href="/ai" :class="{active: isActive('ai')}">睿才AI</a>
          <a href="/about-intro" :class="{active: isActive('about')}">关于睿才</a>
        </div>
        <div class="footer-divider"></div>
        <div class="footer-info-row">
          <span>公司名称：湖北睿才人力资源服务有限公司</span>
          <span>地址：湖北省荆门市东宝区人力资源产业园A2栋三楼</span>
        </div>
        <div class="footer-info-row">
          <span>电话：18572661888</span>
          <span>邮箱：18672661888@rchrbp.com</span>
        </div>
      </div>
      <div class="footer-right">
        <div class="qr-group">
          <div class="qr-item">
            <img src="/images/QR/company.jpg" alt="公司二维码" class="footer-qr" />
            <div class="qr-label">扫一扫，关注我们</div>
          </div>
          <div class="qr-item">
            <img src="/images/QR/server.jpg" alt="客服二维码" class="footer-qr" />
            <div class="qr-label">扫码查看更多活动</div>
          </div>
        </div>
      </div>
    </div>
    <div class="footer-bottom">
      <div class="footer-bottom-left">湖北睿才人力资源服务有限公司 版权所有</div>
      <!-- 备案号已删除 -->
    </div>
  </footer>
</template>

<script>
export default {
  name: 'Footer',
  methods: {
    isActive(tag) {
      // 简单判断当前hash或路径，实际可根据路由更精细判断
      const hash = window.location.hash.toLowerCase();
      const path = window.location.pathname.toLowerCase();
      if(tag === 'home' && (path === '/' || path === '/index.html')) return true;
      if(tag === 'about' && (hash.includes('about') || path.includes('about'))) return true;
      if(tag === 'recruitment' && hash.includes('recruitment')) return true;
      if(tag === 'hr' && hash.includes('hr')) return true;
      if(tag === 'ehr' && hash.includes('ehr')) return true;
      if(tag === 'headhunt' && hash.includes('headhunt')) return true;
      if(tag === 'ai' && hash.includes('ai')) return true;
      return false;
    }
  }
}
</script>

<style scoped>
.site-footer {
  background: #222;
  color: #fff;
  font-size: 14px;
  /* 强制全屏铺满 */
  position: relative;
  left: 50%;
  right: 50%;
  margin-left: -50vw;
  margin-right: -50vw;
  width: 100vw;
  min-width: 100vw;
  box-sizing: border-box;
  margin-top: 0;
  margin-bottom: 0;
  padding: 0;
}
.footer-main {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  min-height: 220px;
  padding: 0;
}
.footer-left {
  flex: 1;
  padding: 32px 0 32px 0;
}
.footer-nav {
  display: flex;
  flex-wrap: wrap;
  gap: 32px;
  font-size: 16px;
  margin-bottom: 18px;
}
.footer-nav a {
  color: #fff;
  text-decoration: none;
  transition: color 0.2s;
  position: relative;
}
.footer-nav a:hover {
  color: #1890ff;
}
.footer-divider {
  border-bottom: 1px solid #444;
  margin-bottom: 24px;
}
.footer-info-row {
  display: flex;
  gap: 48px;
  margin-bottom: 32px;
  margin-top: 32px;
  font-size: 15px;
  color: #aaa;
  flex-wrap: wrap;
}
.footer-right {
  min-width: 180px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  margin-left: 40px;
  margin-top: 50px;
}
.footer-qr {
  width: 140px;
  height: 140px;
  background: #fff;
  border-radius: 8px;
  margin-bottom: 8px;
}
.qr-label {
  color: #bbb;
  font-size: 15px;
  margin-top: 4px;
}
.qr-group {
  display: flex;
  gap: 16px;
}
.qr-item {
  display: flex;
  flex-direction: column;
  align-items: center;
}
.footer-bottom {
  border-top: 1px solid #444;
  margin-top: 32px;
  padding: 16px 0;
  max-width: 1200px;
  margin-left: auto;
  margin-right: auto;
  display: flex;
  justify-content: space-between;
  color: #bbb;
  font-size: 14px;
}
.footer-bottom-left {
  text-align: left;
}
.footer-bottom-right {
  text-align: right;
}
@media (max-width: 900px) {
  .footer-main {
    flex-direction: column;
    align-items: flex-start;
    padding: 0 16px;
    min-height: unset;
  }
  .footer-left {
    padding: 32px 0 0 0;
  }
  .footer-right {
    margin-top: 24px;
    margin-bottom: 16px;
    margin-left: 0;
  }
  .footer-bottom {
    flex-direction: column;
    gap: 8px;
    padding: 16px 16px;
  }
}
</style> 