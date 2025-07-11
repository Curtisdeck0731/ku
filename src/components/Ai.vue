<template>
  <div class="ai-container">
    <div class="header">
      <h1>睿才AI智能助手</h1>
      <p>基于DeepSeek-R1最新推理模型，为您提供智能问答和深度思考分析</p>
    </div>

    <div class="chat-container">
      <div class="messages" ref="messagesContainer">
        <div class="message system">
          <div class="avatar">AI</div>
          <div class="content">
            <p>您好！我是基于DeepSeek-R1最新推理模型的睿才AI智能助手，具备强大的逻辑推理和深度思考能力。您可以向我提问复杂的问题，我会进行深入分析和推理为您解答。</p>
          </div>
        </div>

        <div v-for="(message, index) in messages" :key="index" :class="['message', message.role]">
          <div class="avatar">{{ message.role === 'user' ? '我' : 'AI' }}</div>
          <div class="content">
            <p v-if="message.text">{{ message.text }}</p>
            <img v-if="message.image" :src="message.image" alt="用户上传图片" class="message-image" />
          </div>
        </div>

        <div v-if="isLoading" class="message ai loading">
          <div class="avatar">AI</div>
          <div class="content">
            <div class="typing-indicator">
              <span></span>
              <span></span>
              <span></span>
            </div>
          </div>
        </div>
      </div>

      <div class="input-container">
        <div class="upload-button" @click="triggerImageUpload" title="上传图片">
          <el-icon><Picture /></el-icon>
        </div>
        <input 
          type="file" 
          ref="imageInput" 
          accept="image/*" 
          style="display: none" 
          @change="handleImageUpload"
        />
        <input 
          type="text" 
          v-model="userInput" 
          placeholder="请输入您的问题..." 
          @keyup.enter="sendMessage"
          :disabled="isLoading"
          class="message-input"
        />
        <button @click="sendMessage" :disabled="isLoading || (!userInput.trim() && !selectedImage)" class="send-button">
          <span v-if="!isLoading">发送</span>
          <span v-else class="loading-icon"></span>
        </button>
      </div>
    </div>
  </div>
</template>

<script>
import { Picture } from '@element-plus/icons-vue'

export default {
  name: 'Ai',
  components: {
    Picture
  },
  data() {
    return {
      userInput: '',
      messages: [],
      isLoading: false,
      selectedImage: null,
      apiKey: 'sk-8b5f1baddcf2443391e34fe1f9eccb11'
    }
  },
  methods: {
    async sendMessage() {
      if (!this.userInput.trim() && !this.selectedImage) return;
      
      // 添加用户消息到对话中
      const userMessage = {
        role: 'user',
        text: this.userInput.trim(),
        image: this.selectedImage
      };
      this.messages.push(userMessage);
      
      // 清空输入框和图片
      this.userInput = '';
      const tempImage = this.selectedImage;
      this.selectedImage = null;
      
      // 设置加载状态
      this.isLoading = true;
      
      try {
        // 构建请求数据
        const requestData = {
          model: "deepseek-reasoner",
          messages: []
        };
        
        // 添加历史对话记录（最多4条）
        const historyMessages = this.messages
          .filter(msg => msg.role === 'user' || msg.role === 'ai')
          .slice(-8); // 获取最后4轮对话（4*2=8条消息）
        
        for (const msg of historyMessages) {
          if (msg.role === 'user') {
            let content = msg.text || '';
            requestData.messages.push({
              role: 'user',
              content: content
            });
          } else if (msg.role === 'ai') {
            requestData.messages.push({
              role: 'assistant',
              content: msg.text || ''
            });
          }
        }
        
        // 如果有图片，将其作为base64添加到最后一条用户消息中
        if (tempImage && tempImage.startsWith('data:image')) {
          // 提取base64数据
          const imageContent = {
            type: "image_url",
            image_url: {
              url: tempImage
            }
          };
          
          // 如果是最后一条消息并且有文本，使用多模态格式
          if (requestData.messages.length > 0 && 
              requestData.messages[requestData.messages.length - 1].role === 'user') {
            const lastMessage = requestData.messages[requestData.messages.length - 1];
            lastMessage.content = [
              { type: "text", text: lastMessage.content || "请分析这张图片" },
              imageContent
            ];
          } else {
            // 添加新消息
            requestData.messages.push({
              role: "user",
              content: [
                { type: "text", text: "请分析这张图片" },
                imageContent
              ]
            });
          }
        }
        
        // 特殊问题处理（关于模型身份的问题）
        const userQuestion = userMessage.text.toLowerCase() || '';
        if (userQuestion.includes("你是什么模型") || 
            userQuestion.includes("你是谁") || 
            userQuestion.includes("你是哪个") ||
            userQuestion.includes("你的身份")) {
          this.messages.push({
            role: 'ai',
            text: "我是基于DeepSeek-R1最新推理模型的智能助手，具备强大的逻辑推理和问题解决能力。我可以帮您解答各种问题，包括编程、数学、科学、文学等领域，请告诉我您需要什么帮助？"
          });
          this.isLoading = false;
          this.scrollToBottom();
          return;
        }

        // 发送实际的DeepSeek API请求
        const response = await fetch('https://api.deepseek.com/v1/chat/completions', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${this.apiKey}`
          },
          body: JSON.stringify(requestData)
        });

        if (!response.ok) {
          const errorData = await response.json();
          throw new Error(errorData.error?.message || '请求失败');
        }

        const data = await response.json();
        const aiResponse = data.choices[0].message.content;
        
        // 添加AI回复
        this.messages.push({
          role: 'ai',
          text: aiResponse
        });
          
      } catch (error) {
        console.error('API调用失败:', error);
        this.messages.push({
          role: 'ai',
          text: `很抱歉，服务出现了问题: ${error.message || '未知错误'}。请稍后再试。`
        });
      } finally {
        this.isLoading = false;
        this.scrollToBottom();
      }
    },
    
    triggerImageUpload() {
      this.$refs.imageInput.click();
    },
    
    handleImageUpload(event) {
      const file = event.target.files[0];
      if (file) {
        const reader = new FileReader();
        reader.onload = (e) => {
          this.selectedImage = e.target.result;
          // 自动添加占位文字
          if (!this.userInput.trim()) {
            this.userInput = "请分析这张图片";
          }
        };
        reader.readAsDataURL(file);
      }
    },
    
    scrollToBottom() {
      this.$nextTick(() => {
        const container = this.$refs.messagesContainer;
        container.scrollTop = container.scrollHeight;
      });
    }
  }
}
</script>

<style scoped>
/* 全局样式优化 */
.ai-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
  font-family: 'PingFang SC', 'Microsoft YaHei', 'Helvetica Neue', Arial, sans-serif;
  color: #333;
}

/* 头部样式优化 */
.header {
  text-align: center;
  margin-bottom: 40px;
  padding-bottom: 20px;
  position: relative;
}

.header::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 50%;
  transform: translateX(-50%);
  width: 100px;
  height: 3px;
  background: linear-gradient(90deg, #1890ff, #52c41a);
  border-radius: 3px;
}

.header h1 {
  color: #1890ff;
  font-size: 36px;
  margin-bottom: 12px;
  font-weight: 600;
  letter-spacing: 1px;
}

.header p {
  color: #666;
  font-size: 16px;
  line-height: 1.6;
}

/* 聊天容器样式优化 */
.chat-container {
  border: 1px solid #e8e8e8;
  border-radius: 16px;
  overflow: hidden;
  background-color: #fff;
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
}

/* 消息列表区域优化 */
.messages {
  height: 550px;
  overflow-y: auto;
  padding: 24px;
  background-color: #f9fafb;
  scrollbar-width: thin;
  scrollbar-color: #d1d5db #f9fafb;
}

.messages::-webkit-scrollbar {
  width: 6px;
}

.messages::-webkit-scrollbar-track {
  background: #f9fafb;
}

.messages::-webkit-scrollbar-thumb {
  background-color: #d1d5db;
  border-radius: 6px;
}

/* 消息样式优化 */
.message {
  display: flex;
  margin-bottom: 24px;
  animation: fadeIn 0.3s ease;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}

.message .avatar {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 600;
  margin-right: 12px;
  flex-shrink: 0;
  box-shadow: 0 3px 8px rgba(0, 0, 0, 0.1);
  font-size: 16px;
}

.message.user .avatar {
  background: linear-gradient(135deg, #1890ff, #096dd9);
  color: white;
}

.message.ai .avatar,
.message.system .avatar {
  background: linear-gradient(135deg, #52c41a, #389e0d);
  color: white;
}

.message .content {
  background-color: white;
  padding: 14px 18px;
  border-radius: 18px;
  max-width: 75%;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  line-height: 1.6;
  position: relative;
}

.message .content p {
  margin: 0;
  white-space: pre-wrap;
  word-break: break-word;
}

.message.user .content {
  background: linear-gradient(135deg, #1890ff, #096dd9);
  color: white;
  border-top-right-radius: 4px;
  margin-left: auto;
  order: 2;
}

.message.user {
  flex-direction: row-reverse;
}

.message.user .avatar {
  margin-right: 0;
  margin-left: 12px;
}

.message.ai .content,
.message.system .content {
  background-color: white;
  border-top-left-radius: 4px;
  border-left: 3px solid #52c41a;
}

/* 图片样式优化 */
.message-image {
  max-width: 320px;
  max-height: 320px;
  margin-top: 12px;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
  cursor: pointer;
}

.message-image:hover {
  transform: scale(1.02);
}

/* 输入动画优化 */
.typing-indicator {
  display: flex;
  align-items: center;
  padding: 6px 0;
}

.typing-indicator span {
  height: 8px;
  width: 8px;
  margin: 0 2px;
  background-color: #52c41a;
  display: block;
  border-radius: 50%;
  opacity: 0.6;
  animation: typing 1s infinite;
}

.typing-indicator span:nth-child(1) {
  animation-delay: 0s;
}

.typing-indicator span:nth-child(2) {
  animation-delay: 0.2s;
}

.typing-indicator span:nth-child(3) {
  animation-delay: 0.4s;
}

@keyframes typing {
  0% {
    transform: translateY(0px);
    opacity: 0.6;
  }
  50% {
    transform: translateY(-6px);
    opacity: 1;
  }
  100% {
    transform: translateY(0px);
    opacity: 0.6;
  }
}

/* 输入区域样式优化 */
.input-container {
  display: flex;
  align-items: center;
  padding: 18px 24px;
  border-top: 1px solid #e8e8e8;
  background-color: white;
  position: relative;
}

.upload-button {
  width: 44px;
  height: 44px;
  border-radius: 50%;
  background-color: #f5f5f5;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 14px;
  cursor: pointer;
  transition: all 0.3s;
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05);
}

.upload-button:hover {
  background-color: #e6f7ff;
  transform: translateY(-2px);
}

.upload-button .el-icon {
  font-size: 22px;
  color: #1890ff;
}

.message-input {
  flex-grow: 1;
  border: 1px solid #e2e8f0;
  border-radius: 24px;
  padding: 12px 20px;
  outline: none;
  transition: all 0.3s;
  margin-right: 14px;
  font-size: 15px;
  box-shadow: inset 0 1px 3px rgba(0, 0, 0, 0.05);
}

.message-input:focus {
  border-color: #1890ff;
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
}

.message-input:disabled {
  background-color: #f5f7fa;
  cursor: not-allowed;
}

.send-button {
  background: linear-gradient(135deg, #1890ff, #096dd9);
  color: white;
  border: none;
  padding: 12px 24px;
  border-radius: 24px;
  cursor: pointer;
  transition: all 0.3s;
  font-weight: 600;
  font-size: 15px;
  letter-spacing: 1px;
  min-width: 80px;
  height: 44px;
  box-shadow: 0 4px 10px rgba(24, 144, 255, 0.3);
  position: relative;
  overflow: hidden;
}

.send-button:hover:not(:disabled) {
  background: linear-gradient(135deg, #40a9ff, #1890ff);
  transform: translateY(-2px);
  box-shadow: 0 6px 12px rgba(24, 144, 255, 0.4);
}

.send-button:active:not(:disabled) {
  transform: translateY(0);
  box-shadow: 0 2px 6px rgba(24, 144, 255, 0.3);
}

.send-button:disabled {
  background: #e2e8f0;
  box-shadow: none;
  cursor: not-allowed;
}

.loading-icon {
  display: inline-block;
  width: 20px;
  height: 20px;
  border: 2px solid rgba(255, 255, 255, 0.3);
  border-top-color: #fff;
  border-radius: 50%;
  animation: spin 1s infinite linear;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .ai-container {
    padding: 15px;
  }
  
  .header h1 {
    font-size: 28px;
  }
  
  .messages {
    height: 400px;
    padding: 15px;
  }
  
  .message .content {
    max-width: 85%;
  }
  
  .message-image {
    max-width: 240px;
    max-height: 240px;
  }
  
  .input-container {
    padding: 14px;
  }
  
  .send-button {
    padding: 10px 16px;
    min-width: 60px;
  }
}

@media (max-width: 480px) {
  .header h1 {
    font-size: 24px;
  }
  
  .message .avatar {
    width: 36px;
    height: 36px;
    font-size: 14px;
  }
  
  .message .content {
    padding: 12px 15px;
    font-size: 14px;
  }
  
  .message-image {
    max-width: 200px;
    max-height: 200px;
  }
  
  .upload-button,
  .send-button {
    height: 40px;
  }
  
  .send-button {
    padding: 8px 12px;
    font-size: 14px;
  }
}
</style>