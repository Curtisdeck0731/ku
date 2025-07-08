<template>
  <div class="fixed-header">
  <div class="header" >
    <div class="logo">
      <img src="/images/logo.png" alt="湖北睿才">
    </div>
    <div class="nav">
      <ul>
        <li><router-link :to="{ name: 'home' }">网站首页</router-link></li>
        <li><router-link :to="{ name: 'service' }">人才招聘</router-link></li>
        <li><router-link :to="{ name: 'about' }">关于睿才</router-link></li>
        <li><router-link :to="{ name: 'news' }">资讯动态</router-link></li>
        <li><router-link :to="{ name: 'ai' }">智能睿才</router-link></li>
        <li><router-link :to="{ name: 'ehr' }">e-HR</router-link></li>
        <li><router-link :to="{ name: 'contact' }">联系我们</router-link></li>
      </ul>
    </div>
  </div>
  </div>
</template>

<script>
export default {
}
</script>

<style>
.header {
  display: flex;
  align-items: center; /* 垂直居中 */
  /* justify-content: space-between;  // 如需两端对齐可加 */
}

.logo {
  width: 300px;
  height: 86.4px;
  display: flex;
  align-items: center;
  margin-left: 200px;
}

.logo img {
  width: 300px;
  height: 43.2px;
}

.logo-text {
  font-size: 24px;
  font-weight: bold;
  color: #222;
  margin-left: 12px;
  line-height: 1.1;
}
.logo-text .en {
  font-size: 12px;
  color: #888;
  font-weight: normal;
}

.nav ul {
  display: flex;
  gap: 40px;
  list-style: none;
  margin-left: 200px;
  padding: 0;
}

.nav ul li {
  font-size: 18px;
  font-weight: 500;
}

.nav ul li a {
  color: #333;
  text-decoration: none;
  padding: 0 4px;
  transition: color 0.2s;
}

.nav ul li a.router-link-active,
.nav ul li a.router-link-exact-active {
  color: #d32f2f; /* 红色高亮 */
  font-weight: bold;
}

.nav ul li a:hover {
  color: #d32f2f ;
}

.fixed-header {
  width: 100%;
  position: fixed;
  top: 0;
  left: 0;
  z-index: 1000;
  background: #fff; /* 建议加背景色，避免内容滚动时透明 */
  box-shadow: 0 2px 8px rgba(0,0,0,0.05); /* 可选，增加阴影效果 */
  height: 80px; /* 这里的高度要和实际导航栏高度一致 */
}
</style>
