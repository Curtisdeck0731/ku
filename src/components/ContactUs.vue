<template>
  <div class="contact-us">
    <h1>联系我们</h1>
    <div class="contact-info">
      <div class="info-item">
        <h3>公司地址</h3>
        <p>湖北省荆门市东宝区</p>
      </div>
      <div class="info-item">
        <h3>联系电话</h3>
        <p>18572661888</p>
      </div>
      <div class="info-item">
        <h3>电子邮箱</h3>
        <p>@ruicai.com</p>
      </div>
    </div>
    <div class="contact-form">
      <h2>在线留言</h2>
      <div class="form-group">
        <label>您的姓名</label>
        <input type="text" placeholder="请输入您的姓名" v-model="contactName" />
      </div>
      <div class="form-group">
        <label>联系电话</label>
        <input type="text" placeholder="请输入您的联系电话" v-model="contactPhone" />
      </div>
      <div class="form-group">
        <label>电子邮箱</label>
        <input type="email" placeholder="请输入您的电子邮箱" v-model="contactEmail" />
      </div>
      <div class="form-group">
        <label>留言内容</label>
        <textarea placeholder="请输入您的留言内容" v-model="contactMessage"></textarea>
      </div>
      <button class="submit-btn" @click="handleSubmitMessage">提交</button>
    </div>
    <MessagePopup
      title="功能开发中"
      message="功能还未完善，敬请期待！"
      v-model:visible="messagePopupVisible"
    />
  </div>
</template>

<script>
import { ref } from 'vue';
import MessagePopup from './MessagePopup.vue';

export default {
  name: 'ContactUs',
  components: { MessagePopup },
  setup() {
    const contactName = ref('');
    const contactPhone = ref('');
    const contactEmail = ref('');
    const contactMessage = ref('');
    const messagePopupVisible = ref(false);

    const handleSubmitMessage = (e) => {
      e.preventDefault();
      messagePopupVisible.value = true;
      contactName.value = '';
      contactPhone.value = '';
      contactEmail.value = '';
      contactMessage.value = '';
    };

    return {
      contactName,
      contactPhone,
      contactEmail,
      contactMessage,
      messagePopupVisible,
      handleSubmitMessage
    };
  }
}
</script>

<style scoped>
.contact-us {
  padding: 40px;
  max-width: 1200px;
  margin: 0 auto;
}

.contact-us h1 {
  text-align: center;
  margin-bottom: 30px;
  color: #333;
}

.contact-info {
  display: flex;
  justify-content: space-around;
  margin-bottom: 40px;
  flex-wrap: wrap;
}

.info-item {
  text-align: center;
  padding: 20px;
  min-width: 200px;
}

.info-item h3 {
  margin-bottom: 10px;
  color: #333;
}

.info-item p {
  color: #666;
}

.contact-form {
  max-width: 600px;
  margin: 0 auto;
  padding: 20px;
  border: 1px solid #eee;
  border-radius: 5px;
}

.contact-form h2 {
  text-align: center;
  margin-bottom: 20px;
  color: #333;
  font-size: 20px;
}

.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  font-weight: 500;
}

.form-group input,
.form-group textarea {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  box-sizing: border-box;
}

.form-group textarea {
  height: 120px;
  resize: vertical;
}

.submit-btn {
  display: block;
  width: 100%;
  padding: 12px;
  background-color: #1890ff;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  margin-top: 10px;
}

.submit-btn:hover {
  background-color: #40a9ff;
}
</style> 