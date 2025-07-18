<template>
  <div class="header-container">
    <header>
      <div class="logo">
        <router-link :to="{ name: 'home' }">
          <img src="/images/logoicon.png" alt="logo" />
          <div class="logo-text">
            <h3>企业人力资源管理一站式服务</h3>
            <p>Enterprise Human Resource Management One-Stop Service</p>
          </div>
        </router-link>
      </div>
      
      <!-- 移动端菜单按钮 -->
      <div class="mobile-menu-toggle" @click="toggleMobileMenu">
        <div class="bar"></div>
        <div class="bar"></div>
        <div class="bar"></div>
      </div>
      
      <!-- 桌面端导航菜单 -->
      <div class="nav desktop-nav">
        <ul>
          <li><router-link :to="{ name: 'home' }">网站首页</router-link></li>
          <li class="dropdown" 
              @mouseenter="showRecruitmentDropdown = true" 
              @mouseleave="showRecruitmentDropdown = false">
            <a href="#" @click.prevent :class="{ 'recruitment-active': isRecruitmentActive }">睿才招聘网</a>
            <transition name="fade">
              <div class="dropdown-wrapper" v-if="showRecruitmentDropdown">
                <div class="dropdown-bridge"></div>
                <div class="dropdown-content">
                  <a href="#" @click.prevent="showJobSeekPopup">我要求职</a>
                  <a href="#" @click.prevent="showHirePopup">我要招人</a>
                </div>
              </div>
            </transition>
          </li>
          <li><router-link :to="{ name: 'hr' }">HR管理咨询</router-link></li>
          <li class="dropdown" 
              @mouseenter="showEhrDropdown = true" 
              @mouseleave="showEhrDropdown = false">
            <a href="#" @click.prevent :class="{ 'ehr-active': isEhrActive }">e-HR</a>
            <transition name="fade">
              <div class="dropdown-wrapper" v-if="showEhrDropdown">
                <div class="dropdown-bridge"></div>
                <div class="dropdown-content">
                  <router-link :to="{ name: 'ehrIntro' }">eHR简介</router-link>
                  <a href="http://www.rchrbp.com/" target="_blank">eHR系统</a>
                </div>
              </div>
            </transition>
          </li>
          <li><router-link :to="{ name: 'contact' }">猎头劳务</router-link></li>
          <li><router-link :to="{ name: 'ai' }">睿才AI</router-link></li>
          <li class="dropdown" 
              @mouseenter="showAboutDropdown = true" 
              @mouseleave="showAboutDropdown = false">
            <a href="#" @click.prevent :class="{ 'about-active': isAboutActive }">关于睿才</a>
            <transition name="fade">
              <div class="dropdown-wrapper" v-if="showAboutDropdown">
                <div class="dropdown-bridge"></div>
                <div class="dropdown-content">
                  <router-link :to="{ name: 'aboutIntro' }">睿才简介</router-link>
                  <router-link :to="{ name: 'news' }">资讯动态</router-link>
                  <router-link :to="{ name: 'contactUs' }">联系我们</router-link>
                </div>
              </div>
            </transition>
          </li>
        </ul>
      </div>
    </header>
    
    <!-- 移动端导航菜单 -->
    <transition name="slide">
      <div class="mobile-nav" v-if="mobileMenuOpen">
        <ul>
          <li><router-link :to="{ name: 'home' }" @click="mobileMenuOpen = false">网站首页</router-link></li>
          <li class="mobile-dropdown">
            <div class="mobile-dropdown-title" @click="toggleMobileSubmenu('recruitment')">
              睿才招聘网
              <span class="dropdown-icon" :class="{ 'open': mobileSubmenus.recruitment }">▼</span>
            </div>
            <transition name="slide-down">
              <ul class="mobile-submenu" v-if="mobileSubmenus.recruitment">
                <li><a href="#" @click.prevent="showJobSeekPopup(); mobileMenuOpen = false;">我要求职</a></li>
                <li><a href="#" @click.prevent="showHirePopup(); mobileMenuOpen = false;">我要招人</a></li>
              </ul>
            </transition>
          </li>
          <li><router-link :to="{ name: 'hr' }" @click="mobileMenuOpen = false">HR管理咨询</router-link></li>
          <li class="mobile-dropdown">
            <div class="mobile-dropdown-title" @click="toggleMobileSubmenu('ehr')">
              e-HR
              <span class="dropdown-icon" :class="{ 'open': mobileSubmenus.ehr }">▼</span>
            </div>
            <transition name="slide-down">
              <ul class="mobile-submenu" v-if="mobileSubmenus.ehr">
                <li><router-link :to="{ name: 'ehrIntro' }" @click="mobileMenuOpen = false">eHR简介</router-link></li>
                <li><a href="http://www.rchrbp.com/" target="_blank" @click="mobileMenuOpen = false">eHR登录</a></li>
              </ul>
            </transition>
          </li>
          <li><router-link :to="{ name: 'contact' }" @click="mobileMenuOpen = false">睿才劳务</router-link></li>
          <li><router-link :to="{ name: 'ai' }" @click="mobileMenuOpen = false">睿才AI</router-link></li>
          <li class="mobile-dropdown">
            <div class="mobile-dropdown-title" @click="toggleMobileSubmenu('about')">
              关于睿才
              <span class="dropdown-icon" :class="{ 'open': mobileSubmenus.about }">▼</span>
            </div>
            <transition name="slide-down">
              <ul class="mobile-submenu" v-if="mobileSubmenus.about">
                <li><router-link :to="{ name: 'aboutIntro' }" @click="mobileMenuOpen = false">睿才简介</router-link></li>
                <li><router-link :to="{ name: 'news' }" @click="mobileMenuOpen = false">资讯动态</router-link></li>
                <li><router-link :to="{ name: 'contactUs' }" @click="mobileMenuOpen = false">联系我们</router-link></li>
              </ul>
            </transition>
          </li>
        </ul>
      </div>
    </transition>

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
  </div>
</template>

<script>
import MessagePopup from './MessagePopup.vue';

export default {
  name: "Header",
  components: {
    MessagePopup
  },
  data() {
    return {
      showRecruitmentDropdown: false,
      showAboutDropdown: false,
      showEhrDropdown: false,
      mobileMenuOpen: false,
      mobileSubmenus: {
        recruitment: false,
        about: false,
        ehr: false
      },
      jobSeekPopupVisible: false,
      hirePopupVisible: false
    };
  },
  computed: {
    isRecruitmentActive() {
      // 检查当前路由是否与招聘相关
      return ['service', 'hire', 'jobSeek', 'jobList', 'jobDetail'].includes(this.$route.name);
    },
    isAboutActive() {
      // 检查当前路由是否为关于睿才相关页面
      return this.$route.name === 'aboutIntro' || this.$route.name === 'news' || this.$route.name === 'contactUs';
    },
    isEhrActive() {
      // 检查当前路由是否为eHR相关页面
      return this.$route.name === 'ehrIntro';
    }
  },
  methods: {
    toggleMobileMenu() {
      this.mobileMenuOpen = !this.mobileMenuOpen;
      // 关闭所有子菜单
      if (!this.mobileMenuOpen) {
        Object.keys(this.mobileSubmenus).forEach(key => {
          this.mobileSubmenus[key] = false;
        });
      }
      // 如果菜单打开，禁止滚动
      document.body.style.overflow = this.mobileMenuOpen ? 'hidden' : '';
    },
    toggleMobileSubmenu(menu) {
      this.mobileSubmenus[menu] = !this.mobileSubmenus[menu];
    },
    showJobSeekPopup() {
      this.jobSeekPopupVisible = true;
    },
    showHirePopup() {
      this.hirePopupVisible = true;
    }
  },
  watch: {
    // 路由变化时关闭移动端菜单
    '$route'() {
      this.mobileMenuOpen = false;
      document.body.style.overflow = '';
    }
  }
};
</script>

<style scoped>
/* 添加一个容器用于占位，防止内容被固定导航栏遮挡 */
.header-container {
  height: 80px;
  width: 100%;
}

header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 5%; /* 使用百分比 padding 替代固定的 margin */
  height: 80px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  background-color: white; /* 确保背景不透明 */
  position: fixed; /* 固定定位 */
  top: 0; /* 固定在顶部 */
  left: 0; /* 从左侧开始 */
  right: 0; /* 延伸到右侧 */
  z-index: 1000; /* 确保导航栏在其他内容之上 */
  transition: transform 0.3s; /* 平滑过渡效果 */
  width: 100%; /* 确保宽度为 100% */
}

.logo {
  margin-left: 0; /* 移除固定的左边距 */
  display: flex;
  align-items: center;
  flex-shrink: 0; /* 防止logo在小屏幕上被压缩 */
}

.logo img {
  height: 50px;
  margin-right: 15px;
}

.logo-text {
  display: flex;
  flex-direction: column;
}

.logo-text h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.logo-text p {
  margin: 0;
  font-size: 12px;
  color: #666;
}

/* 桌面导航菜单 */
.desktop-nav {
  display: block;
}

.mobile-menu-toggle {
  display: none; /* 默认隐藏移动端菜单按钮 */
  flex-direction: column;
  justify-content: space-between;
  width: 30px;
  height: 24px;
  cursor: pointer;
  z-index: 1010;
}

.mobile-menu-toggle .bar {
  width: 100%;
  height: 3px;
  background-color: #333;
  border-radius: 2px;
  transition: all 0.3s;
}

.nav ul {
  margin-right: 0; /* 移除固定的右边距 */
  display: flex;
  list-style: none;
  padding: 0;
}

.nav li {
  margin: 0 15px;
  position: relative;
}

.nav a {
  text-decoration: none;
  color: #333;
  font-size: 16px;
  font-weight: 500;
  position: relative;
  transition: color 0.3s ease; /* 添加颜色过渡效果 */
  padding: 5px 0;
}

.nav a:hover {
  color: #1890ff;
}

/* 添加底部边框动画效果 */
.nav a::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 0;
  height: 2px;
  background-color: #1890ff;
  transition: width 0.3s ease;
}

.nav a:hover::after {
  width: 100%;
}

/* 为logo添加链接样式 */
.logo a.router-link-exact-active, .logo a.router-link-active {
  display: flex;
  align-items: center;
  text-decoration: none;
  cursor: pointer;
}

.logo a {
  display: flex;
  align-items: center;
  text-decoration: none;
  color: inherit;
}

/* 为logo中的router-link添加样式 */
.logo .router-link-active {
  color: inherit;
}

/* 为激活状态的链接添加样式 */
.nav > ul > li > a.router-link-active,
.nav > ul > li > a.router-link-exact-active,
.nav > ul > li > a.recruitment-active,
.nav > ul > li > a.about-active,
.nav > ul > li > a.ehr-active {
  color: #1890ff;
}

.nav > ul > li > a.router-link-active::after,
.nav > ul > li > a.router-link-exact-active::after,
.nav > ul > li > a.recruitment-active::after,
.nav > ul > li > a.about-active::after,
.nav > ul > li > a.ehr-active::after {
  width: 100%;
}

/* 为下拉菜单中的激活链接添加特定样式 */
.dropdown-content a.router-link-exact-active {
  color: #1890ff !important;
}

.dropdown-content a.router-link-exact-active::after {
  width: 70%;
}

/* 下拉菜单样式 */
.dropdown {
  position: relative;
}

/* 下拉菜单包装器 */
.dropdown-wrapper {
  position: absolute;
  top: 100%;
  left: 50%;
  transform: translateX(-50%);
  width: 120px;
  z-index: 100;
}

/* 桥接元素，解决鼠标移动间隙问题 */
.dropdown-bridge {
  height: 10px;
  width: 100%;
}

/* 下拉菜单内容 */
.dropdown-content {
  background-color: #fff;
  min-width: 120px;
  box-shadow: 0px 8px 16px 0px rgba(0,0,0,0.2);
  border-radius: 4px;
  overflow: hidden;
  text-align: center; /* 确保内容居中 */
}

.dropdown-content a {
  color: #333 !important; /* 强制使用默认颜色，覆盖可能的router-link-active样式 */
  padding: 12px 16px;
  text-decoration: none;
  display: block;
  text-align: center;
  transition: background-color 0.3s, color 0.3s;
  position: relative; /* 添加定位用于下划线 */
  width: 100%; /* 确保链接占满整个宽度 */
  box-sizing: border-box; /* 确保padding不会增加宽度 */
}

/* 下拉菜单链接的悬停效果 */
.dropdown-content a:hover {
  background-color: #f1f1f1;
  color: #1890ff !important; /* 悬停时强制使用高亮颜色 */
}

/* 为下拉菜单中的链接添加下划线效果 */
.dropdown-content a::after {
  content: '';
  position: absolute;
  bottom: 8px;
  left: 15%;
  width: 0;
  height: 2px;
  background-color: #1890ff;
  transition: width 0.3s ease;
}

.dropdown-content a:hover::after {
  width: 70%; /* 悬停时显示下划线 */
}

/* 渐进渐出动画效果 */
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s, transform 0.3s;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
  transform: translateX(-50%) translateY(-10px);
}

.fade-enter-to,
.fade-leave-from {
  opacity: 1;
  transform: translateX(-50%) translateY(0);
}

/* 移动端导航菜单 */
.mobile-nav {
  display: none;
  position: fixed;
  top: 80px;
  left: 0;
  width: 100%;
  height: calc(100vh - 80px);
  background-color: white;
  z-index: 999;
  overflow-y: auto;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.mobile-nav ul {
  list-style: none;
  padding: 0;
  margin: 0;
}

.mobile-nav li {
  border-bottom: 1px solid #eee;
}

.mobile-nav a {
  display: block;
  padding: 15px 20px;
  color: #333;
  text-decoration: none;
  font-size: 16px;
  transition: background-color 0.3s;
}

.mobile-nav a:hover,
.mobile-nav a.router-link-active,
.mobile-nav a.router-link-exact-active {
  color: #1890ff;
  background-color: rgba(24, 144, 255, 0.05);
}

.mobile-dropdown-title {
  padding: 15px 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  cursor: pointer;
  transition: background-color 0.3s;
}

.mobile-dropdown-title:hover {
  color: #1890ff;
  background-color: rgba(24, 144, 255, 0.05);
}

.dropdown-icon {
  font-size: 12px;
  transition: transform 0.3s;
}

.dropdown-icon.open {
  transform: rotate(180deg);
}

.mobile-submenu {
  background-color: #f9f9f9;
}

.mobile-submenu li {
  border-bottom: none;
  border-top: 1px solid #eee;
}

.mobile-submenu a {
  padding-left: 40px;
  font-size: 15px;
}

/* 滑动动画 */
.slide-enter-active,
.slide-leave-active {
  transition: transform 0.3s ease;
}

.slide-enter-from,
.slide-leave-to {
  transform: translateX(100%);
}

/* 下拉动画 */
.slide-down-enter-active,
.slide-down-leave-active {
  transition: all 0.3s;
  max-height: 200px;
  overflow: hidden;
}

.slide-down-enter-from,
.slide-down-leave-to {
  max-height: 0;
  opacity: 0;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .logo {
    /* 移除固定的 margin-left */
  }
  
  .nav ul {
    /* 移除固定的 margin-right */
  }
  
  .nav li {
    margin: 0 10px;
  }
}

@media (max-width: 992px) {
  .logo {
    /* 移除固定的 margin-left */
  }
  
  .nav ul {
    /* 移除固定的 margin-right */
  }
  
  .logo img {
    height: 45px;
  }
  
  .logo-text h3 {
    font-size: 16px;
  }
  
  .logo-text p {
    font-size: 10px;
  }
  
  .nav li {
    margin: 0 8px;
  }
  
  .nav a {
    font-size: 15px;
  }
}

@media (max-width: 768px) {
  header {
    padding: 0 4%; /* 增加边距比例，改善移动端布局 */
  }
  
  /* 移除对 logo 的 margin-left: 0 重复设置 */
  
  .desktop-nav {
    display: none;
  }
  
  .mobile-menu-toggle {
    display: flex;
  }
  
  .mobile-nav {
    display: block;
  }
}

@media (max-width: 576px) {
  .header-container {
    height: 60px;
  }
  
  header {
    height: 60px;
    padding: 0 3%; /* 减少内边距，增加可用空间 */
  }
  
  .logo img {
    height: 35px;
    margin-right: 10px;
  }
  
  .logo-text h3 {
    font-size: 14px;
  }
  
  .logo-text p {
    font-size: 8px;
  }
  
  .mobile-nav {
    top: 60px;
    height: calc(100vh - 60px);
  }
}

/* 超宽屏幕适配 */
@media (min-width: 1920px) {
  header {
    padding: 0 8%; /* 使用 padding 代替固定的 margin 值 */
  }
}

@media (min-width: 2560px) {
  header {
    padding: 0 12%; /* 使用 padding 代替固定的 margin 值 */
  }
}

/* 针对更小的移动设备屏幕 */
@media (max-width: 480px) {
  .logo img {
    height: 30px;
    margin-right: 8px;
  }
  
  .logo-text h3 {
    font-size: 12px;
  }
  
  .logo-text p {
    display: none; /* 在超小屏幕上隐藏副标题 */
  }
}

/* 针对极小屏幕设备 */
@media (max-width: 360px) {
  .logo img {
    height: 28px;
    margin-right: 6px;
  }
  
  .logo-text h3 {
    font-size: 11px;
    width: 80px; /* 限制宽度，防止换行造成布局问题 */
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }
}
</style>
