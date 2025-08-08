<template>
  <div class="job-detail-container">
    <!-- 返回按钮 -->
    <div class="back-link">
      <router-link to="/job-list" class="back-btn">
        <span class="back-icon">←</span> 返回职位列表
      </router-link>
    </div>
    
    <!-- 职位信息头部 -->
    <div class="job-header" v-if="job">
      <div class="job-header-content">
        <div class="job-title-container">
          <h1 class="job-title">{{ job.title }}</h1>
          <div class="job-salary">{{ job.salary }}</div>
        </div>
        
        <div class="job-tags">
          <span class="tag">{{ job.location }}</span>
          <span class="tag">{{ job.experience }}</span>
          <span class="tag">{{ job.education }}</span>
          <span class="tag">{{ job.type }}</span>
        </div>
        
        <div class="job-highlights">
          <div class="highlight-item" v-for="(highlight, index) in job.highlights" :key="index">
            {{ highlight }}
          </div>
        </div>
        
        <div class="company-info-brief">
          <img :src="job.companyLogo || '/images/logo.png'" alt="公司logo" class="company-logo">
          <div class="company-details">
            <h3 class="company-name">{{ job.company }}</h3>
            <p class="company-desc">{{ job.companyDesc }}</p>
          </div>
        </div>
      </div>
      
      <div class="action-buttons">
        <button class="apply-btn" @click="showApplyModal = true">立即申请</button>
        <button class="collect-btn" @click="toggleCollect">
          <span v-if="isCollected">已收藏</span>
          <span v-else>收藏</span>
        </button>
      </div>
    </div>
    
    <!-- 职位详情内容 -->
    <div class="job-content" v-if="job">
      <div class="content-section">
        <h2 class="section-title">职位描述</h2>
        <div class="job-description">
          <p v-for="(desc, index) in job.description" :key="index">{{ desc }}</p>
        </div>
      </div>
      
      <div class="content-section">
        <h2 class="section-title">任职要求</h2>
        <div class="job-requirements">
          <p v-for="(req, index) in job.requirements" :key="index">{{ index + 1 }}. {{ req }}</p>
        </div>
      </div>
      
      <div class="content-section" v-if="job.benefits && job.benefits.length">
        <h2 class="section-title">福利待遇</h2>
        <div class="job-benefits">
          <div class="benefit-tag" v-for="(benefit, index) in job.benefits" :key="index">
            {{ benefit }}
          </div>
        </div>
      </div>
      
      <div class="content-section">
        <h2 class="section-title">工作地址</h2>
        <div class="job-address">
          <p>{{ job.address }}</p>
        </div>
      </div>
    </div>
    
    <!-- 公司详情 -->
    <div class="company-detail-card" v-if="job">
      <h2 class="section-title">企业信息</h2>
      
      <div class="company-profile">
        <div class="company-header">
          <img :src="job.companyLogo || '/images/logo.png'" alt="公司logo" class="company-detail-logo">
          <div class="company-name-info">
            <h3>{{ job.company }}</h3>
            <div class="company-meta">
              <span>{{ job.companyIndustry }}</span>
              <span>{{ job.companySize }}</span>
              <span>{{ job.companyStatus }}</span>
            </div>
          </div>
        </div>
        
        <div class="company-about">
          <h4>企业介绍</h4>
          <p>{{ job.companyAbout }}</p>
        </div>
      </div>
    </div>
    
    <!-- 推荐职位 -->
    <div class="related-jobs">
      <h2 class="section-title">相似职位推荐</h2>
      
      <div class="related-job-list">
        <div class="related-job-item" v-for="relatedJob in relatedJobs" :key="relatedJob.id" @click="goToJob(relatedJob.id)">
          <div class="related-job-info">
            <h4 class="related-job-title">{{ relatedJob.title }}</h4>
            <div class="related-job-company">{{ relatedJob.company }}</div>
            <div class="related-job-meta">
              <span>{{ relatedJob.location }}</span>
              <span>{{ relatedJob.experience }}</span>
            </div>
          </div>
          <div class="related-job-salary">{{ relatedJob.salary }}</div>
        </div>
      </div>
    </div>
    
    <!-- 申请职位弹窗 -->
    <div class="modal-overlay" v-if="showApplyModal" @click="showApplyModal = false">
      <div class="modal-content" @click.stop>
        <div class="modal-header">
          <h3>申请职位</h3>
          <span class="close-btn" @click="showApplyModal = false">×</span>
        </div>
        
        <div class="modal-body">
          <div class="apply-form">
            <div class="form-group">
              <label for="applyName">姓名 <span class="required">*</span></label>
              <input type="text" id="applyName" v-model="applyForm.name" placeholder="请输入您的姓名">
            </div>
            
            <div class="form-group">
              <label for="applyPhone">联系电话 <span class="required">*</span></label>
              <input type="tel" id="applyPhone" v-model="applyForm.phone" placeholder="请输入联系电话">
            </div>
            
            <div class="form-group">
              <label for="applyEmail">电子邮箱 <span class="required">*</span></label>
              <input type="email" id="applyEmail" v-model="applyForm.email" placeholder="请输入电子邮箱">
            </div>
            
            <div class="form-group">
              <label>简历选择 <span class="required">*</span></label>
              <div class="resume-options">
                <div 
                  class="resume-option" 
                  :class="{ 'active': applyForm.resumeType === 'upload' }"
                  @click="applyForm.resumeType = 'upload'"
                >
                  上传简历
                </div>
                <div 
                  class="resume-option" 
                  :class="{ 'active': applyForm.resumeType === 'online' }"
                  @click="applyForm.resumeType = 'online'"
                >
                  使用在线简历
                </div>
              </div>
              
              <div class="upload-box" v-if="applyForm.resumeType === 'upload'" @click="triggerFileUpload">
                <input type="file" ref="fileInput" @change="handleFileUpload" accept=".pdf,.doc,.docx" style="display: none">
                <i class="upload-icon">📄</i>
                <p v-if="!applyForm.file">点击上传简历文件 (PDF, Word)</p>
                <p v-else>已选择: {{ applyForm.fileName }}</p>
              </div>
            </div>
            
            <div class="form-group">
              <label for="applyCover">求职意向/自荐信</label>
              <textarea id="applyCover" v-model="applyForm.coverLetter" rows="4" placeholder="请简单介绍您为什么适合这个职位"></textarea>
            </div>
          </div>
        </div>
        
        <div class="modal-footer">
          <button class="cancel-btn" @click="showApplyModal = false">取消</button>
          <button class="submit-btn" @click="submitApplication">提交申请</button>
        </div>
      </div>
    </div>
    
    <!-- 申请成功弹窗 -->
    <div class="modal-overlay" v-if="showSuccessModal" @click="showSuccessModal = false">
      <div class="success-modal" @click.stop>
        <div class="success-icon">✓</div>
        <h3>申请成功！</h3>
        <p>您的申请已提交成功，我们会尽快处理并与您联系</p>
        <button @click="showSuccessModal = false" class="ok-btn">确定</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "JobDetail",
  data() {
    return {
      jobId: null,
      job: null,
      isCollected: false,
      showApplyModal: false,
      showSuccessModal: false,
      applyForm: {
        name: '',
        phone: '',
        email: '',
        resumeType: 'upload',
        file: null,
        fileName: '',
        coverLetter: ''
      },
      relatedJobs: [
        {
          id: 2,
          title: '高级前端开发工程师',
          company: '睿才科技有限公司',
          location: '北京',
          experience: '3-5年',
          salary: '25K-35K'
        },
        {
          id: 3,
          title: 'Web前端工程师',
          company: '睿才数字科技',
          location: '上海',
          experience: '1-3年',
          salary: '15K-25K'
        },
        {
          id: 4,
          title: '全栈开发工程师',
          company: '睿才网络科技',
          location: '深圳',
          experience: '3-5年',
          salary: '25K-40K'
        }
      ]
    };
  },
  created() {
    this.jobId = this.$route.params.id;
    this.fetchJobDetail();
  },
  methods: {
    fetchJobDetail() {
      // 模拟从API获取职位详情
      // 实际使用时，这里应该调用后端API
      setTimeout(() => {
        // 模拟数据
        this.job = {
          id: 1,
          title: '前端开发工程师',
          company: '睿才科技有限公司',
          companyLogo: '/images/logo.png',
          companyDesc: '互联网 / C轮 / 500-1000人',
          companyIndustry: '互联网/电子商务',
          companySize: '500-1000人',
          companyStatus: 'C轮融资',
          companyAbout: '睿才科技是国内领先的人力资源科技公司，专注于AI招聘解决方案，帮助企业高效匹配人才，提升招聘效率。公司成立于2015年，总部位于北京，在上海、深圳、杭州等地设有分支机构。致力于用科技创新推动人力资源行业发展，为企业和求职者创造更大价值。',
          location: '北京',
          address: '北京市海淀区中关村软件园二期西区218号',
          salary: '15K-25K',
          type: '全职',
          experience: '1-3年',
          education: '本科',
          highlights: ['五险一金', '年终奖', '弹性工作', '定期团建', '免费零食'],
          description: [
            '负责公司产品的前端开发工作，确保代码质量和性能优化',
            '与产品、设计团队紧密合作，实现产品功能和用户体验',
            '参与技术方案讨论，前端架构设计和优化',
            '负责前端新技术的调研和引入，保持技术先进性',
            '维护和优化现有前端代码，提高系统可维护性和稳定性'
          ],
          requirements: [
            '本科及以上学历，计算机相关专业优先',
            '1-3年前端开发经验，熟悉Vue.js、React等主流前端框架',
            '精通HTML5, CSS3, JavaScript等前端技术，了解前端工程化和模块化开发',
            '熟悉响应式设计，能够开发适配多种终端的Web应用',
            '有良好的代码风格和编程习惯，具备良好的问题分析和解决能力',
            '有良好的团队合作精神和沟通能力，能够快速适应工作环境',
            '有大型Web应用开发经验或开源项目贡献者优先'
          ],
          benefits: ['五险一金', '年终奖金', '带薪年假', '节日福利', '团队旅游', '专业培训', '定期体检', '弹性工作制']
        };
      }, 500);
    },
    toggleCollect() {
      this.isCollected = !this.isCollected;
      // 实际使用时，这里应该调用后端API保存收藏状态
    },
    triggerFileUpload() {
      this.$refs.fileInput.click();
    },
    handleFileUpload(event) {
      const file = event.target.files[0];
      if (file) {
        this.applyForm.file = file;
        this.applyForm.fileName = file.name;
      }
    },
    submitApplication() {
      // 表单验证
      if (!this.applyForm.name || !this.applyForm.phone || !this.applyForm.email) {
        alert('请填写必填项！');
        return;
      }
      
      if (this.applyForm.resumeType === 'upload' && !this.applyForm.file) {
        alert('请上传简历！');
        return;
      }
      
      // 模拟提交申请
      // 实际使用时，这里应该调用后端API
      console.log('提交的申请数据:', {
        jobId: this.jobId,
        ...this.applyForm
      });
      
      // 关闭申请弹窗，显示成功弹窗
      this.showApplyModal = false;
      this.showSuccessModal = true;
      
      // 重置表单
      this.resetForm();
    },
    resetForm() {
      this.applyForm = {
        name: '',
        phone: '',
        email: '',
        resumeType: 'upload',
        file: null,
        fileName: '',
        coverLetter: ''
      };
    },
    goToJob(jobId) {
      this.$router.push(`/job-detail/${jobId}`);
    }
  }
};
</script>

<style scoped>
.job-detail-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 30px 20px;
}

.back-link {
  margin-bottom: 20px;
}

.back-btn {
  display: inline-flex;
  align-items: center;
  color: #666;
  text-decoration: none;
  font-size: 16px;
  transition: color 0.3s;
}

.back-btn:hover {
  color: #1890ff;
}

.back-icon {
  margin-right: 5px;
  font-size: 18px;
}

/* 职位信息头部 */
.job-header {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  padding: 30px;
  margin-bottom: 20px;
  display: flex;
  justify-content: space-between;
}

.job-header-content {
  flex: 1;
}

.job-title-container {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.job-title {
  font-size: 24px;
  color: #333;
  margin: 0;
  margin-right: 15px;
}

.job-salary {
  font-size: 22px;
  color: #ff7a45;
  font-weight: 500;
}

.job-tags {
  margin-bottom: 20px;
}

.tag {
  display: inline-block;
  margin-right: 10px;
  padding: 4px 12px;
  background-color: #f5f5f5;
  border-radius: 4px;
  font-size: 14px;
  color: #666;
}

.job-highlights {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
  margin-bottom: 20px;
}

.highlight-item {
  background-color: #f0f9ff;
  color: #1890ff;
  padding: 5px 12px;
  border-radius: 4px;
  font-size: 14px;
}

.company-info-brief {
  display: flex;
  align-items: center;
  padding-top: 20px;
  border-top: 1px solid #eee;
}

.company-logo {
  width: 60px;
  height: 60px;
  object-fit: contain;
  margin-right: 15px;
  border-radius: 8px;
  border: 1px solid #eee;
}

.company-name {
  margin: 0 0 5px;
  font-size: 18px;
  color: #333;
}

.company-desc {
  margin: 0;
  color: #666;
  font-size: 14px;
}

.action-buttons {
  display: flex;
  flex-direction: column;
  gap: 10px;
  width: 120px;
}

.apply-btn, .collect-btn {
  padding: 12px 0;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.3s;
  border: none;
  font-weight: 500;
  width: 100%;
}

.apply-btn {
  background: linear-gradient(135deg, #1890ff, #096dd9);
  color: white;
}

.apply-btn:hover {
  background: linear-gradient(135deg, #40a9ff, #1890ff);
  box-shadow: 0 4px 12px rgba(24, 144, 255, 0.3);
}

.collect-btn {
  background-color: white;
  color: #666;
  border: 1px solid #ddd;
}

.collect-btn:hover {
  border-color: #1890ff;
  color: #1890ff;
}

/* 职位详情内容 */
.job-content {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  padding: 30px;
  margin-bottom: 20px;
}

.content-section {
  margin-bottom: 30px;
}

.content-section:last-child {
  margin-bottom: 0;
}

.section-title {
  font-size: 18px;
  color: #333;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
  position: relative;
}

.section-title::after {
  content: '';
  position: absolute;
  bottom: -1px;
  left: 0;
  width: 50px;
  height: 3px;
  background-color: #1890ff;
}

.job-description p, .job-requirements p, .job-address p {
  margin-bottom: 10px;
  color: #666;
  line-height: 1.6;
}

.job-benefits {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.benefit-tag {
  background-color: #f6ffed;
  color: #52c41a;
  padding: 5px 12px;
  border-radius: 4px;
  font-size: 14px;
}

/* 公司详情 */
.company-detail-card {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  padding: 30px;
  margin-bottom: 20px;
}

.company-header {
  display: flex;
  margin-bottom: 20px;
}

.company-detail-logo {
  width: 80px;
  height: 80px;
  object-fit: contain;
  margin-right: 20px;
  border-radius: 8px;
  border: 1px solid #eee;
}

.company-name-info h3 {
  margin: 0 0 10px;
  font-size: 20px;
  color: #333;
}

.company-meta {
  display: flex;
  gap: 15px;
  color: #666;
  font-size: 14px;
}

.company-about h4 {
  font-size: 16px;
  color: #333;
  margin-bottom: 10px;
}

.company-about p {
  color: #666;
  line-height: 1.6;
}

/* 相似职位推荐 */
.related-jobs {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  padding: 30px;
}

.related-job-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.related-job-item {
  display: flex;
  justify-content: space-between;
  padding: 15px;
  border: 1px solid #eee;
  border-radius: 8px;
  transition: all 0.3s;
  cursor: pointer;
}

.related-job-item:hover {
  border-color: #1890ff;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transform: translateY(-2px);
}

.related-job-title {
  margin: 0 0 5px;
  font-size: 16px;
  color: #333;
}

.related-job-company {
  color: #666;
  font-size: 14px;
  margin-bottom: 5px;
}

.related-job-meta {
  font-size: 13px;
  color: #999;
}

.related-job-meta span {
  margin-right: 10px;
}

.related-job-salary {
  color: #ff7a45;
  font-weight: 500;
}

/* 申请弹窗 */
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
  border-radius: 8px;
  width: 500px;
  max-width: 90%;
  max-height: 90vh;
  overflow-y: auto;
}

.modal-header {
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.modal-header h3 {
  margin: 0;
  font-size: 18px;
}

.close-btn {
  font-size: 24px;
  color: #999;
  cursor: pointer;
}

.modal-body {
  padding: 20px;
}

.modal-footer {
  padding: 15px 20px;
  border-top: 1px solid #eee;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

.apply-form .form-group {
  margin-bottom: 15px;
}

.apply-form label {
  display: block;
  margin-bottom: 8px;
  font-weight: 500;
  color: #333;
}

.apply-form input,
.apply-form textarea {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.apply-form input:focus,
.apply-form textarea:focus {
  outline: none;
  border-color: #1890ff;
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
}

.apply-form textarea {
  resize: vertical;
}

.required {
  color: #ff4d4f;
}

.resume-options {
  display: flex;
  gap: 10px;
  margin-bottom: 10px;
}

.resume-option {
  flex: 1;
  padding: 10px;
  text-align: center;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
}

.resume-option.active {
  border-color: #1890ff;
  background-color: #e6f7ff;
  color: #1890ff;
}

.upload-box {
  border: 2px dashed #ddd;
  border-radius: 4px;
  padding: 20px;
  text-align: center;
  cursor: pointer;
  transition: border-color 0.3s;
}

.upload-box:hover {
  border-color: #1890ff;
}

.upload-icon {
  font-size: 30px;
  color: #1890ff;
  margin-bottom: 10px;
  display: block;
}

.cancel-btn, .submit-btn {
  padding: 8px 20px;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.cancel-btn {
  background-color: white;
  color: #666;
  border: 1px solid #ddd;
}

.cancel-btn:hover {
  border-color: #1890ff;
  color: #1890ff;
}

.submit-btn {
  background-color: #1890ff;
  color: white;
  border: none;
}

.submit-btn:hover {
  background-color: #40a9ff;
}

/* 成功弹窗 */
.success-modal {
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

.success-modal h3 {
  margin-bottom: 10px;
  color: #333;
}

.success-modal p {
  margin-bottom: 20px;
  color: #666;
}

.ok-btn {
  background-color: #1890ff;
  color: white;
  border: none;
  padding: 10px 30px;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

/* 响应式样式 */
@media (max-width: 768px) {
  .job-header {
    flex-direction: column;
  }
  
  .action-buttons {
    flex-direction: row;
    width: 100%;
    margin-top: 20px;
  }
  
  .apply-btn, .collect-btn {
    flex: 1;
  }
  
  .company-header {
    flex-direction: column;
    align-items: center;
    text-align: center;
  }
  
  .company-detail-logo {
    margin-right: 0;
    margin-bottom: 15px;
  }
  
  .company-meta {
    flex-wrap: wrap;
    justify-content: center;
  }
}
</style> 