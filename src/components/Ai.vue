<template>
  <div class="ai-container">
    <div class="iframe-container">
      <iframe 
        src="https://1815149987445594.appflow.aliyunnest.com/webhook/home/b271bff12fda23775dce9a009cd639b074fe36b401deac15439ecf3e407090ee9c9e0cc7461c8f69f1/index" 
        frameborder="0" 
        allowfullscreen
        class="ai-iframe"
      ></iframe>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Ai'
}
</script>

<style scoped>
/* 全局样式优化 */
.ai-container {
  width: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0;
  font-family: 'PingFang SC', 'Microsoft YaHei', 'Helvetica Neue', Arial, sans-serif;
  color: #333;
  height: 100vh;
  display: flex;
  flex-direction: column;
}

/* iframe容器样式 */
.iframe-container {
  width: 100%;
  flex: 1;
  border: 1px solid #e8e8e8;
  border-radius: 8px;
  overflow: hidden;
  background-color: #fff;
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.08);
  height: 100%;
}

.ai-iframe {
  width: 100%;
  height: 100%;
  border: none;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .ai-container {
    padding: 0;
  }
}
</style>