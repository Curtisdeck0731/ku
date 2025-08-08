<template>
  <div class="hire-container">
    <div class="main-content">
      <div class="hire-header">
        <h1>企业招聘</h1>
        <p>发布职位，寻找优秀人才</p>
      </div>

      <!-- 删除 role-tabs 区域，直接显示企业HR的内容 -->

      <div class="hire-content">
        <!-- 企业服务概览 -->
        <div class="section employer-section">
          <h2>企业招聘服务</h2>
          <div class="service-cards">
            <div class="card">
              <div class="card-icon">
                <i class="fas fa-bullhorn"></i>
              </div>
              <h3>职位发布</h3>
              <p>快速发布职位，获得海量简历投递</p>
            </div>
            <div class="card">
              <div class="card-icon">
                <i class="fas fa-search"></i>
              </div>
              <h3>人才搜索</h3>
              <p>主动搜索匹配的人才简历库</p>
            </div>
            <div class="card">
              <div class="card-icon">
                <i class="fas fa-users"></i>
              </div>
              <h3>招聘管理</h3>
              <p>高效的简历筛选和面试管理</p>
            </div>
          </div>
        </div>

        <!-- 数据统计 -->
        <div class="section stats-section">
          <h2>招聘效果数据</h2>
          <div class="stats-cards">
            <div class="stat-card">
              <div class="stat-number">8,500+</div>
              <div class="stat-label">合作企业</div>
            </div>
            <div class="stat-card">
              <div class="stat-number">25万+</div>
              <div class="stat-label">人才库规模</div>
            </div>
            <div class="stat-card">
              <div class="stat-number">92%</div>
              <div class="stat-label">职位满足率</div>
            </div>
            <div class="stat-card">
              <div class="stat-number">5天</div>
              <div class="stat-label">平均招聘周期</div>
            </div>
          </div>
        </div>

        <!-- 职位发布表单 -->
        <div class="section post-job-section">
          <h2>发布职位</h2>
          <form class="job-form" @submit.prevent="submitJob">
            <div class="form-group">
              <label for="company">公司名称 <span class="required">*</span></label>
              <input type="text" id="company" v-model="jobForm.company" placeholder="请输入公司名称">
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="position">职位名称 <span class="required">*</span></label>
                <input type="text" id="position" v-model="jobForm.position" placeholder="请输入职位名称">
              </div>
              
              <div class="form-group">
                <label for="department">所属部门</label>
                <input type="text" id="department" v-model="jobForm.department" placeholder="请输入所属部门">
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="location">工作地点 <span class="required">*</span></label>
                <input type="text" id="location" v-model="jobForm.location" placeholder="请输入工作地点">
              </div>
              
              <div class="form-group">
                <label for="jobType">工作类型</label>
                <select id="jobType" v-model="jobForm.jobType">
                  <option value="">请选择工作类型</option>
                  <option value="全职">全职</option>
                  <option value="兼职">兼职</option>
                  <option value="实习">实习</option>
                  <option value="校招">校招</option>
                </select>
              </div>
            </div>
            
            <div class="form-row">
              <div class="form-group">
                <label for="experience">经验要求</label>
                <select id="experience" v-model="jobForm.experience">
                  <option value="">请选择经验要求</option>
                  <option value="应届生">应届生</option>
                  <option value="1年以内">1年以内</option>
                  <option value="1-3年">1-3年</option>
                  <option value="3-5年">3-5年</option>
                  <option value="5-10年">5-10年</option>
                  <option value="10年以上">10年以上</option>
                </select>
              </div>
              
              <div class="form-group">
                <label for="education">学历要求</label>
                <select id="education" v-model="jobForm.education">
                  <option value="">请选择学历要求</option>
                  <option value="不限">不限</option>
                  <option value="高中">高中</option>
                  <option value="大专">大专</option>
                  <option value="本科">本科</option>
                  <option value="硕士">硕士</option>
                  <option value="博士">博士</option>
                </select>
              </div>
            </div>
            
            <div class="form-group">
              <label for="salary">薪资范围 <span class="required">*</span></label>
              <div class="salary-range">
                <select v-model="jobForm.salaryMin">
                  <option value="">最低</option>
                  <option v-for="n in 50" :key="`min-${n}`" :value="n">{{ n }}k</option>
                </select>
                <span class="salary-separator">-</span>
                <select v-model="jobForm.salaryMax">
                  <option value="">最高</option>
                  <option v-for="n in 100" :key="`max-${n}`" :value="n">{{ n }}k</option>
                </select>
              </div>
            </div>
            
            <div class="form-group">
              <label for="skills">技能要求</label>
              <div class="skills-input">
                <input 
                  type="text" 
                  v-model="skillInput" 
                  @keyup.enter="addSkill" 
                  placeholder="输入技能后按Enter添加"
                >
                <div class="skills-tags" v-if="jobForm.skills.length > 0">
                  <span v-for="(skill, index) in jobForm.skills" :key="index" class="skill-tag">
                    {{ skill }}
                    <span class="remove-skill" @click="removeSkill(index)">×</span>
                  </span>
                </div>
              </div>
            </div>
            
            <div class="form-group">
              <label for="description">职位描述 <span class="required">*</span></label>
              <textarea 
                id="description" 
                v-model="jobForm.description" 
                rows="5" 
                placeholder="请输入职位描述、岗位职责等信息"
              ></textarea>
            </div>
            
            <div class="form-group">
              <label for="requirements">任职要求</label>
              <textarea 
                id="requirements" 
                v-model="jobForm.requirements" 
                rows="5" 
                placeholder="请输入任职要求、能力素质要求等信息"
              ></textarea>
            </div>
            
            <div class="form-group">
              <label>福利待遇</label>
              <div class="benefits-options">
                <div 
                  v-for="(benefit, index) in benefitOptions" 
                  :key="index" 
                  :class="['benefit-option', {'selected': jobForm.benefits.includes(benefit)}]"
                  @click="toggleBenefit(benefit)"
                >
                  {{ benefit }}
                </div>
              </div>
            </div>
            
            <div class="form-group">
              <label for="contact">联系方式 <span class="required">*</span></label>
              <input type="text" id="contact" v-model="jobForm.contact" placeholder="请输入联系方式">
            </div>
            
            <button type="submit" class="submit-btn">发布职位</button>
          </form>
        </div>

        <!-- 热门职位列表 -->
        <div class="section hot-jobs-section">
          <h2>热门职位推荐</h2>
          <div class="hot-jobs-list">
            <div class="hot-job-card" v-for="job in hotJobs" :key="job.id" @click="viewJobDetail(job.id)">
              <div class="hot-job-header">
                <h3>{{ job.title }}</h3>
                <div class="hot-job-salary">{{ job.salary }}</div>
              </div>
              <div class="hot-job-company">{{ job.company }}</div>
              <div class="hot-job-tags">
                <span class="hot-job-tag">{{ job.location }}</span>
                <span class="hot-job-tag">{{ job.experience }}</span>
                <span class="hot-job-tag">{{ job.education }}</span>
              </div>
            </div>
          </div>
          <div class="view-more-jobs">
            <router-link to="/job-list" class="view-more-btn">查看更多职位</router-link>
          </div>
        </div>

        <!-- 企业优势 -->
        <div class="section why-choose-section">
          <h2>为什么选择睿才招聘</h2>
          <div class="advantages">
            <div class="advantage-item">
              <h3>精准人才匹配</h3>
              <p>基于AI算法，精准匹配企业需求与人才特质</p>
            </div>
            <div class="advantage-item">
              <h3>高效招聘流程</h3>
              <p>一站式招聘管理，节省80%招聘时间</p>
            </div>
            <div class="advantage-item">
              <h3>专业招聘顾问</h3>
              <p>一对一企业服务，解决招聘难题</p>
            </div>
            <div class="advantage-item">
              <h3>行业领先平台</h3>
              <p>覆盖全行业的人才资源库，满足多样化招聘需求</p>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 成功提示弹窗 -->
      <div class="modal-overlay" v-if="showSuccessModal" @click="showSuccessModal = false">
        <div class="success-modal" @click.stop>
          <div class="success-icon">✓</div>
          <h3>发布成功！</h3>
          <p>您的职位信息已成功发布，我们将尽快为您推荐合适人才</p>
          <button @click="showSuccessModal = false" class="ok-btn">确定</button>
        </div>
      </div>
    </div>
    <Footer />
  </div>
</template>

<script>
export default {
  name: "Hire",
  data() {
    return {
      // 删除 currentRole: 'employer', 因为不再需要角色切换
      showSuccessModal: false,
      skillInput: '',
      jobForm: {
        company: '',
        position: '',
        department: '',
        location: '',
        jobType: '',
        experience: '',
        education: '',
        salaryMin: '',
        salaryMax: '',
        skills: [],
        description: '',
        requirements: '',
        benefits: [],
        contact: ''
      },
      benefitOptions: [
        '五险一金', '年终奖', '带薪年假', '加班补助', '定期体检', 
        '节日福利', '免费班车', '员工旅游', '团队建设', '弹性工作', 
        '免费零食', '股票期权', '专业培训', '晋升空间', '餐补'
      ],
      hotJobs: [
        {
          id: 1,
          title: '前端开发工程师',
          company: '睿才科技有限公司',
          location: '北京',
          experience: '1-3年',
          education: '本科',
          salary: '15K-25K'
        },
        {
          id: 2,
          title: '产品经理',
          company: '睿才网络科技',
          location: '上海',
          experience: '3-5年',
          education: '本科',
          salary: '20K-35K'
        },
        {
          id: 3,
          title: 'UI设计师',
          company: '睿才数字科技',
          location: '深圳',
          experience: '1-3年',
          education: '本科',
          salary: '15K-25K'
        },
        {
          id: 4,
          title: '后端开发工程师',
          company: '睿才科技有限公司',
          location: '北京',
          experience: '3-5年',
          education: '本科',
          salary: '20K-30K'
        }
      ]
    };
  },
  methods: {
    // 删除 gotoJobSeek 方法，因为不再需要跳转到求职页面
    addSkill() {
      if (this.skillInput.trim() && !this.jobForm.skills.includes(this.skillInput.trim())) {
        this.jobForm.skills.push(this.skillInput.trim());
        this.skillInput = '';
      }
    },
    removeSkill(index) {
      this.jobForm.skills.splice(index, 1);
    },
    toggleBenefit(benefit) {
      const index = this.jobForm.benefits.indexOf(benefit);
      if (index === -1) {
        this.jobForm.benefits.push(benefit);
      } else {
        this.jobForm.benefits.splice(index, 1);
      }
    },
    submitJob() {
      // 表单验证
      if (!this.jobForm.company || !this.jobForm.position || !this.jobForm.location || 
          !this.jobForm.salaryMin || !this.jobForm.salaryMax || !this.jobForm.description || 
          !this.jobForm.contact) {
        alert('请填写必填项！');
        return;
      }
      
      // 薪资范围验证
      if (parseInt(this.jobForm.salaryMin) >= parseInt(this.jobForm.salaryMax)) {
        alert('请输入有效的薪资范围！');
        return;
      }
      
      // 模拟提交数据到后端
      console.log('提交的职位数据:', this.jobForm);
      
      // 显示成功弹窗
      this.showSuccessModal = true;
      
      // 重置表单
      this.resetForm();
    },
    resetForm() {
      this.jobForm = {
        company: '',
        position: '',
        department: '',
        location: '',
        jobType: '',
        experience: '',
        education: '',
        salaryMin: '',
        salaryMax: '',
        skills: [],
        description: '',
        requirements: '',
        benefits: [],
        contact: ''
      };
    },
    viewJobDetail(jobId) {
      this.$router.push(`/job-detail/${jobId}`);
    }
  }
};
</script>

<style scoped>
.hire-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 20px;
}

.hire-header {
  text-align: center;
  margin-bottom: 30px;
}

.hire-header h1 {
  font-size: 36px;
  color: #333;
  margin-bottom: 10px;
}

.hire-header p {
  font-size: 18px;
  color: #666;
}

/* 删除角色切换标签样式 */

.section {
  margin-bottom: 60px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  padding: 30px;
}

.section h2 {
  font-size: 24px;
  color: #333;
  margin-bottom: 25px;
  padding-bottom: 15px;
  border-bottom: 1px solid #eee;
  position: relative;
}

.section h2::after {
  content: '';
  position: absolute;
  bottom: -1px;
  left: 0;
  width: 60px;
  height: 3px;
  background-color: #1890ff;
}

/* 服务卡片样式 */
.service-cards {
  display: flex;
  justify-content: space-between;
  gap: 20px;
}

.card {
  flex: 1;
  background-color: #fff;
  border-radius: 8px;
  padding: 30px 20px;
  text-align: center;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transition: transform 0.3s ease;
}

.card:hover {
  transform: translateY(-5px);
}

.card-icon {
  font-size: 36px;
  color: #1890ff;
  margin-bottom: 15px;
}

.card h3 {
  font-size: 20px;
  margin-bottom: 10px;
  color: #333;
}

.card p {
  color: #666;
}

/* 数据统计卡片 */
.stats-cards {
  display: flex;
  justify-content: space-between;
  gap: 20px;
  text-align: center;
}

.stat-card {
  flex: 1;
  padding: 20px;
  background-color: #f9f9f9;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.stat-number {
  font-size: 32px;
  font-weight: bold;
  color: #1890ff;
  margin-bottom: 10px;
}

.stat-label {
  font-size: 16px;
  color: #666;
}

/* 表单样式 */
.job-form {
  max-width: 900px;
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

/* 薪资范围 */
.salary-range {
  display: flex;
  align-items: center;
}

.salary-range select {
  flex: 1;
}

.salary-separator {
  margin: 0 10px;
  color: #666;
  font-weight: 500;
}

/* 技能标签 */
.skills-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-top: 10px;
}

.skill-tag {
  display: inline-flex;
  align-items: center;
  background-color: #e6f7ff;
  color: #1890ff;
  padding: 5px 10px;
  border-radius: 4px;
  font-size: 14px;
}

.remove-skill {
  margin-left: 5px;
  cursor: pointer;
}

/* 福利选项 */
.benefits-options {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.benefit-option {
  padding: 8px 15px;
  background-color: #f5f5f5;
  border-radius: 4px;
  font-size: 14px;
  color: #666;
  cursor: pointer;
  transition: all 0.3s;
}

.benefit-option:hover {
  background-color: #e6f7ff;
}

.benefit-option.selected {
  background-color: #e6f7ff;
  color: #1890ff;
  font-weight: 500;
}

.submit-btn {
  background: linear-gradient(135deg, #1890ff, #096dd9);
  color: white;
  border: none;
  padding: 14px 0;
  font-size: 16px;
  font-weight: 500;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
  display: block;
  width: 100%;
  margin-top: 30px;
}

.submit-btn:hover {
  background: linear-gradient(135deg, #40a9ff, #1890ff);
  box-shadow: 0 4px 12px rgba(24, 144, 255, 0.3);
}

/* 热门职位列表 */
.hot-jobs-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: 20px;
}

.hot-job-card {
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 20px;
  cursor: pointer;
  transition: all 0.3s;
  border: 1px solid #eee;
}

.hot-job-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  border-color: #1890ff;
}

.hot-job-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.hot-job-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.hot-job-salary {
  color: #ff7a45;
  font-weight: 500;
}

.hot-job-company {
  color: #666;
  margin-bottom: 10px;
}

.hot-job-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.hot-job-tag {
  background-color: #f0f0f0;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  color: #666;
}

.view-more-jobs {
  text-align: center;
  margin-top: 30px;
}

.view-more-btn {
  display: inline-block;
  padding: 10px 30px;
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

/* 优势部分样式 */
.advantages {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
}

.advantage-item {
  background-color: #f5f8ff;
  padding: 25px;
  border-radius: 8px;
  border-left: 4px solid #1890ff;
}

.advantage-item h3 {
  color: #1890ff;
  margin-top: 0;
  margin-bottom: 10px;
  font-size: 18px;
}

.advantage-item p {
  color: #666;
  line-height: 1.5;
  margin: 0;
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

/* 响应式设计 */
@media (max-width: 768px) {
  .service-cards,
  .stats-cards {
    flex-direction: column;
  }
  
  .form-row {
    flex-direction: column;
    gap: 0;
  }
  
  .advantages {
    grid-template-columns: 1fr;
  }
  
  .hot-jobs-list {
    grid-template-columns: 1fr;
  }
}
</style> 