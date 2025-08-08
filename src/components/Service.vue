<template>
  <div class="job-seek-container">
    <div class="main-content">
      <div class="seek-header">
        <h1>我要应聘</h1>
        <p>提交您的简历，开启职业新旅程</p>
      </div>

      <div class="seek-content">
        <!-- 简历上传部分 -->
        <div class="section resume-section">
          <h2>个人简历提交</h2>
          <div class="resume-form">
            <div class="form-group">
              <label for="fullname">姓名 <span class="required">*</span></label>
              <input type="text" id="fullname" v-model="resumeData.fullname" placeholder="请输入您的姓名">
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="gender">性别</label>
                <select id="gender" v-model="resumeData.gender">
                  <option value="">请选择</option>
                  <option value="male">男</option>
                  <option value="female">女</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="age">年龄</label>
                <input type="number" id="age" v-model="resumeData.age" placeholder="请输入年龄">
              </div>
            </div>
            
            <div class="form-group">
              <label for="phone">联系电话 <span class="required">*</span></label>
              <input type="tel" id="phone" v-model="resumeData.phone" placeholder="请输入联系电话">
            </div>
            
            <div class="form-group">
              <label for="email">电子邮箱 <span class="required">*</span></label>
              <input type="email" id="email" v-model="resumeData.email" placeholder="请输入电子邮箱">
            </div>
            
            <div class="form-group">
              <label for="education">最高学历</label>
              <select id="education" v-model="resumeData.education">
                <option value="">请选择</option>
                <option value="高中">高中</option>
                <option value="大专">大专</option>
                <option value="本科">本科</option>
                <option value="硕士">硕士</option>
                <option value="博士">博士</option>
              </select>
            </div>
            
            <div class="form-group">
              <label for="experience">工作经验</label>
              <select id="experience" v-model="resumeData.experience">
                <option value="">请选择</option>
                <option value="应届毕业生">应届毕业生</option>
                <option value="1年以下">1年以下</option>
                <option value="1-3年">1-3年</option>
                <option value="3-5年">3-5年</option>
                <option value="5-10年">5-10年</option>
                <option value="10年以上">10年以上</option>
              </select>
            </div>
            
            <div class="form-group">
              <label for="expectedPosition">期望职位 <span class="required">*</span></label>
              <input type="text" id="expectedPosition" v-model="resumeData.expectedPosition" placeholder="请输入期望职位">
            </div>
            
            <div class="form-group">
              <label for="expectedSalary">期望薪资</label>
              <select id="expectedSalary" v-model="resumeData.expectedSalary">
                <option value="">请选择</option>
                <option value="面议">面议</option>
                <option value="3k-5k">3k-5k</option>
                <option value="5k-10k">5k-10k</option>
                <option value="10k-15k">10k-15k</option>
                <option value="15k-20k">15k-20k</option>
                <option value="20k-30k">20k-30k</option>
                <option value="30k以上">30k以上</option>
              </select>
            </div>
            
            <div class="form-group">
              <label for="selfIntro">自我介绍</label>
              <textarea id="selfIntro" v-model="resumeData.selfIntro" rows="4" placeholder="请简单介绍自己的技能、经验和优势"></textarea>
            </div>
            
            <div class="form-group file-upload">
              <label>简历附件</label>
              <div class="upload-box" @click="triggerFileUpload">
                <input type="file" ref="fileInput" @change="handleFileUpload" accept=".pdf,.doc,.docx" style="display: none">
                <i class="upload-icon">📄</i>
                <p v-if="!resumeData.file">点击上传简历文件 (PDF, Word)</p>
                <p v-else>已选择: {{ resumeData.fileName }}</p>
              </div>
            </div>
            
            <button type="submit" class="submit-btn" @click.prevent="submitResume">提交简历</button>
          </div>
        </div>

        <!-- 职位推荐部分 -->
        <div class="section job-recommendations">
          <h2>推荐职位</h2>
          <div class="job-list">
            <div v-for="job in recommendedJobs" :key="job.id" class="job-card" @click="viewJobDetail(job.id)">
              <div class="job-info">
                <h3>{{ job.title }}</h3>
                <p class="company">{{ job.company }}</p>
                <div class="job-tags">
                  <span>{{ job.location }}</span>
                  <span>{{ job.experience }}</span>
                  <span>{{ job.education }}</span>
                </div>
              </div>
              <div class="job-salary">
                <strong>{{ job.salary }}</strong>
              </div>
            </div>
          </div>
          <div class="view-more">
            <router-link to="/job-list" class="view-more-btn">查看更多职位</router-link>
          </div>
        </div>

        <!-- 求职指南部分 -->
        <div class="section career-guide">
          <h2>求职攻略</h2>
          <div class="guide-cards">
            <div class="guide-card">
              <div class="guide-icon">📝</div>
              <h3>简历优化指南</h3>
              <p>学习如何制作一份脱颖而出的简历，提高面试机会</p>
            </div>
            <div class="guide-card">
              <div class="guide-icon">🤝</div>
              <h3>面试技巧</h3>
              <p>掌握面试中的常见问题和回答技巧，增加成功率</p>
            </div>
            <div class="guide-card">
              <div class="guide-icon">💼</div>
              <h3>职场发展</h3>
              <p>了解不同行业的发展路径和晋升机会，规划职业生涯</p>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 提交成功弹窗 -->
      <div class="modal-overlay" v-if="showSuccessModal" @click="showSuccessModal = false">
        <div class="modal-content" @click.stop>
          <div class="success-icon">✓</div>
          <h3>简历提交成功！</h3>
          <p>我们会尽快审核您的简历，如有合适职位会尽快与您联系</p>
          <button @click="showSuccessModal = false">确定</button>
        </div>
      </div>

      <!-- 角色切换标签 -->
      <div class="role-switch">
        <router-link to="/hire" class="switch-btn">切换到企业招聘</router-link>
      </div>
    </div>
    <Footer />
  </div>
</template>

<script>
export default {
  name: "Service",
  data() {
    return {
      resumeData: {
        fullname: '',
        gender: '',
        age: '',
        phone: '',
        email: '',
        education: '',
        experience: '',
        expectedPosition: '',
        expectedSalary: '',
        selfIntro: '',
        file: null,
        fileName: ''
      },
      showSuccessModal: false,
      recommendedJobs: [
        {
          id: 1,
          title: '前端开发工程师',
          company: '睿才科技有限公司',
          location: '北京',
          experience: '1-3年',
          education: '本科',
          salary: '15k-25k'
        },
        {
          id: 2,
          title: 'UI设计师',
          company: '睿才数字科技',
          location: '上海',
          experience: '3-5年',
          education: '本科',
          salary: '18k-30k'
        },
        {
          id: 3,
          title: '产品经理',
          company: '睿才网络科技',
          location: '深圳',
          experience: '3-5年',
          education: '本科',
          salary: '20k-35k'
        }
      ]
    };
  },
  methods: {
    triggerFileUpload() {
      this.$refs.fileInput.click();
    },
    handleFileUpload(event) {
      const file = event.target.files[0];
      if (file) {
        this.resumeData.file = file;
        this.resumeData.fileName = file.name;
      }
    },
    submitResume() {
      // 表单验证
      if (!this.resumeData.fullname || !this.resumeData.phone || !this.resumeData.email || !this.resumeData.expectedPosition) {
        alert('请填写必填项!');
        return;
      }
      
      // 这里可以添加实际的API调用，将简历数据发送到后端
      console.log('提交的简历数据:', this.resumeData);
      
      // 显示成功弹窗
      this.showSuccessModal = true;
      
      // 清空表单
      // this.resetForm();
    },
    resetForm() {
      this.resumeData = {
        fullname: '',
        gender: '',
        age: '',
        phone: '',
        email: '',
        education: '',
        experience: '',
        expectedPosition: '',
        expectedSalary: '',
        selfIntro: '',
        file: null,
        fileName: ''
      };
    },
    viewJobDetail(jobId) {
      this.$router.push(`/job-detail/${jobId}`);
    }
  }
};
</script>

<style scoped>
.job-seek-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 20px;
  position: relative;
}

.seek-header {
  text-align: center;
  margin-bottom: 50px;
}

.seek-header h1 {
  font-size: 36px;
  color: #333;
  margin-bottom: 10px;
}

.seek-header p {
  font-size: 18px;
  color: #666;
}

.section {
  margin-bottom: 60px;
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  padding: 30px;
}

.section h2 {
  font-size: 24px;
  color: #333;
  margin-bottom: 25px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
}

/* 表单样式 */
.resume-form {
  max-width: 800px;
  margin: 0 auto;
}

.form-group {
  margin-bottom: 20px;
}

.form-row {
  display: flex;
  gap: 20px;
}

.form-row .form-group {
  flex: 1;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #333;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
  transition: border-color 0.3s, box-shadow 0.3s;
}

.form-group input:focus,
.form-group select:focus,
.form-group textarea:focus {
  border-color: #1890ff;
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
  outline: none;
}

.form-group textarea {
  resize: vertical;
}

.required {
  color: #ff4d4f;
}

.file-upload .upload-box {
  border: 2px dashed #ddd;
  border-radius: 4px;
  padding: 30px 20px;
  text-align: center;
  cursor: pointer;
  transition: border-color 0.3s;
}

.file-upload .upload-box:hover {
  border-color: #1890ff;
}

.upload-icon {
  font-size: 36px;
  color: #1890ff;
  margin-bottom: 10px;
  display: block;
}

.submit-btn {
  background: linear-gradient(135deg, #1890ff, #096dd9);
  color: white;
  border: none;
  padding: 14px 24px;
  font-size: 16px;
  font-weight: 500;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
  display: block;
  width: 100%;
  margin-top: 20px;
}

.submit-btn:hover {
  background: linear-gradient(135deg, #40a9ff, #1890ff);
  box-shadow: 0 4px 12px rgba(24, 144, 255, 0.3);
}

/* 职位列表样式 */
.job-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.job-card {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  border: 1px solid #eee;
  border-radius: 6px;
  transition: all 0.3s;
  cursor: pointer;
}

.job-card:hover {
  border-color: #1890ff;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transform: translateY(-2px);
}

.job-info h3 {
  margin: 0 0 5px;
  font-size: 18px;
  color: #333;
}

.job-info .company {
  color: #666;
  margin-bottom: 10px;
}

.job-tags {
  display: flex;
  gap: 10px;
}

.job-tags span {
  background-color: #f5f5f5;
  padding: 4px 10px;
  border-radius: 4px;
  font-size: 13px;
  color: #666;
}

.job-salary {
  font-size: 20px;
  color: #ff7a45;
}

.view-more {
  text-align: center;
  margin-top: 20px;
}

.view-more-btn {
  display: inline-block;
  padding: 10px 20px;
  background-color: #f5f5f5;
  color: #666;
  border-radius: 4px;
  text-decoration: none;
  transition: all 0.3s;
}

.view-more-btn:hover {
  background-color: #e6f7ff;
  color: #1890ff;
}

/* 求职攻略卡片 */
.guide-cards {
  display: flex;
  justify-content: space-between;
  gap: 20px;
}

.guide-card {
  flex: 1;
  padding: 25px;
  border-radius: 8px;
  background-color: #f9f9f9;
  text-align: center;
  transition: all 0.3s;
}

.guide-card:hover {
  background-color: #e6f7ff;
  transform: translateY(-5px);
}

.guide-icon {
  font-size: 40px;
  margin-bottom: 15px;
}

.guide-card h3 {
  margin-bottom: 10px;
  color: #333;
}

.guide-card p {
  color: #666;
  line-height: 1.5;
}

/* 成功弹窗 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.modal-content {
  background-color: white;
  padding: 30px;
  border-radius: 8px;
  width: 400px;
  max-width: 90%;
  text-align: center;
}

.success-icon {
  width: 60px;
  height: 60px;
  background-color: #52c41a;
  color: white;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
  font-size: 30px;
  margin: 0 auto 20px;
}

.modal-content h3 {
  margin-bottom: 10px;
  color: #333;
}

.modal-content p {
  margin-bottom: 20px;
  color: #666;
}

.modal-content button {
  background-color: #1890ff;
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 4px;
  cursor: pointer;
}

/* 角色切换按钮 */
.role-switch {
  position: fixed;
  bottom: 30px;
  right: 30px;
  z-index: 100;
}

.switch-btn {
  display: inline-block;
  padding: 12px 20px;
  background: linear-gradient(135deg, #1890ff, #096dd9);
  color: white;
  border-radius: 30px;
  text-decoration: none;
  font-weight: 500;
  box-shadow: 0 4px 12px rgba(24, 144, 255, 0.3);
  transition: all 0.3s ease;
}

.switch-btn:hover {
  transform: translateY(-3px);
  box-shadow: 0 6px 16px rgba(24, 144, 255, 0.4);
}

/* 响应式样式 */
@media (max-width: 768px) {
  .form-row {
    flex-direction: column;
    gap: 0;
  }
  
  .guide-cards {
    flex-direction: column;
  }
  
  .section {
    padding: 20px;
  }
  
  .role-switch {
    bottom: 20px;
    right: 20px;
  }
}
</style>