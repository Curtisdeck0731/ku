<template>
  <div class="job-list-container">
    <div class="job-list-header">
      <h1>职位列表</h1>
      <p>海量优质职位，满足您的求职需求</p>
    </div>

    <div class="search-filter-container">
      <!-- 搜索栏 -->
      <div class="search-bar">
        <input 
          type="text" 
          v-model="searchKeyword" 
          placeholder="搜索职位、公司名称" 
          @keyup.enter="searchJobs"
        >
        <button @click="searchJobs" class="search-btn">搜索</button>
      </div>
      
      <!-- 筛选栏 -->
      <div class="filter-options">
        <div class="filter-group">
          <span class="filter-label">工作地点</span>
          <div class="filter-items">
            <span 
              v-for="item in locationOptions" 
              :key="item"
              :class="['filter-item', {'active': selectedLocation === item}]"
              @click="selectLocation(item)"
            >
              {{ item }}
            </span>
          </div>
        </div>
        
        <div class="filter-group">
          <span class="filter-label">薪资范围</span>
          <div class="filter-items">
            <span 
              v-for="item in salaryOptions" 
              :key="item"
              :class="['filter-item', {'active': selectedSalary === item}]"
              @click="selectSalary(item)"
            >
              {{ item }}
            </span>
          </div>
        </div>
        
        <div class="filter-group">
          <span class="filter-label">经验要求</span>
          <div class="filter-items">
            <span 
              v-for="item in experienceOptions" 
              :key="item"
              :class="['filter-item', {'active': selectedExperience === item}]"
              @click="selectExperience(item)"
            >
              {{ item }}
            </span>
          </div>
        </div>
        
        <div class="filter-group">
          <span class="filter-label">学历要求</span>
          <div class="filter-items">
            <span 
              v-for="item in educationOptions" 
              :key="item"
              :class="['filter-item', {'active': selectedEducation === item}]"
              @click="selectEducation(item)"
            >
              {{ item }}
            </span>
          </div>
        </div>
      </div>
    </div>

    <!-- 职位列表 -->
    <div class="jobs-container">
      <div v-if="filteredJobs.length === 0" class="no-jobs">
        <p>暂无符合条件的职位，请调整筛选条件</p>
      </div>
      
      <div v-else class="job-items">
        <div 
          v-for="job in filteredJobs" 
          :key="job.id" 
          class="job-item"
          @click="viewJobDetail(job.id)"
        >
          <div class="job-left">
            <div class="job-title-row">
              <h3 class="job-title">{{ job.title }}</h3>
              <span class="job-salary">{{ job.salary }}</span>
            </div>
            
            <div class="job-tags">
              <span class="job-tag">{{ job.location }}</span>
              <span class="job-tag">{{ job.experience }}</span>
              <span class="job-tag">{{ job.education }}</span>
            </div>
            
            <div class="job-skills" v-if="job.skills && job.skills.length">
              <span v-for="skill in job.skills" :key="skill" class="skill-tag">{{ skill }}</span>
            </div>
          </div>
          
          <div class="job-right">
            <div class="company-info">
              <img :src="job.companyLogo || '/images/logo.png'" alt="公司logo" class="company-logo">
              <div class="company-detail">
                <div class="company-name">{{ job.company }}</div>
                <div class="company-desc">{{ job.companyDesc }}</div>
              </div>
            </div>
            
            <div class="post-time">{{ job.postTime }}</div>
          </div>
        </div>
      </div>
      
      <!-- 分页 -->
      <div class="pagination">
        <span 
          class="page-btn prev" 
          :class="{'disabled': currentPage === 1}"
          @click="changePage(currentPage - 1)"
        >
          上一页
        </span>
        
        <span 
          v-for="page in displayedPages" 
          :key="page"
          :class="['page-num', {'active': currentPage === page}]"
          @click="changePage(page)"
        >
          {{ page }}
        </span>
        
        <span 
          class="page-btn next" 
          :class="{'disabled': currentPage === totalPages}"
          @click="changePage(currentPage + 1)"
        >
          下一页
        </span>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "JobList",
  data() {
    return {
      searchKeyword: '',
      selectedLocation: '全部',
      selectedSalary: '全部',
      selectedExperience: '全部',
      selectedEducation: '全部',
      currentPage: 1,
      pageSize: 10,
      
      // 筛选选项
      locationOptions: ['全部', '北京', '上海', '广州', '深圳', '杭州', '成都', '武汉'],
      salaryOptions: ['全部', '3K以下', '3K-5K', '5K-10K', '10K-15K', '15K-20K', '20K-30K', '30K以上'],
      experienceOptions: ['全部', '应届生', '1年以内', '1-3年', '3-5年', '5-10年', '10年以上'],
      educationOptions: ['全部', '高中', '大专', '本科', '硕士', '博士'],
      
      // 职位数据
      jobs: [
        {
          id: 1,
          title: '前端开发工程师',
          company: '睿才科技有限公司',
          companyLogo: '/images/logo.png',
          companyDesc: '互联网 / C轮 / 500-1000人',
          location: '北京',
          salary: '15K-25K',
          experience: '1-3年',
          education: '本科',
          skills: ['Vue.js', 'React', 'JavaScript', 'HTML5'],
          postTime: '1天前'
        },
        {
          id: 2,
          title: '后端开发工程师',
          company: '睿才科技有限公司',
          companyLogo: '/images/logo.png',
          companyDesc: '互联网 / C轮 / 500-1000人',
          location: '北京',
          salary: '20K-35K',
          experience: '3-5年',
          education: '本科',
          skills: ['Java', 'Spring Boot', 'MySQL', 'Redis'],
          postTime: '2天前'
        },
        {
          id: 3,
          title: 'UI设计师',
          company: '睿才数字科技',
          companyLogo: '/images/logo.png',
          companyDesc: '互联网 / B轮 / 100-500人',
          location: '上海',
          salary: '15K-25K',
          experience: '3-5年',
          education: '本科',
          skills: ['Figma', 'Sketch', 'UI设计', '交互设计'],
          postTime: '3天前'
        },
        {
          id: 4,
          title: '产品经理',
          company: '睿才网络科技',
          companyLogo: '/images/logo.png',
          companyDesc: '互联网 / A轮 / 50-100人',
          location: '深圳',
          salary: '20K-30K',
          experience: '3-5年',
          education: '本科',
          skills: ['产品设计', '需求分析', '项目管理'],
          postTime: '1周前'
        },
        {
          id: 5,
          title: '算法工程师',
          company: '睿才人工智能',
          companyLogo: '/images/logo.png',
          companyDesc: '人工智能 / B轮 / 100-500人',
          location: '杭州',
          salary: '30K-50K',
          experience: '3-5年',
          education: '硕士',
          skills: ['机器学习', 'Python', 'TensorFlow', '深度学习'],
          postTime: '2周前'
        },
        {
          id: 6,
          title: '运营专员',
          company: '睿才电子商务',
          companyLogo: '/images/logo.png',
          companyDesc: '电子商务 / 不需要融资 / 100-500人',
          location: '广州',
          salary: '8K-15K',
          experience: '1-3年',
          education: '大专',
          skills: ['内容运营', '用户增长', '活动策划'],
          postTime: '3天前'
        },
        {
          id: 7,
          title: '人力资源专员',
          company: '睿才科技有限公司',
          companyLogo: '/images/logo.png',
          companyDesc: '互联网 / C轮 / 500-1000人',
          location: '北京',
          salary: '10K-15K',
          experience: '1-3年',
          education: '本科',
          skills: ['招聘', '员工关系', 'HRBP'],
          postTime: '5天前'
        },
        {
          id: 8,
          title: '销售经理',
          company: '睿才企业服务',
          companyLogo: '/images/logo.png',
          companyDesc: '企业服务 / A轮 / 50-100人',
          location: '成都',
          salary: '15K-25K',
          experience: '3-5年',
          education: '大专',
          skills: ['销售管理', '客户开发', '团队管理'],
          postTime: '1周前'
        }
      ]
    };
  },
  computed: {
    filteredJobs() {
      let result = this.jobs;
      
      // 关键词搜索
      if (this.searchKeyword) {
        const keyword = this.searchKeyword.toLowerCase();
        result = result.filter(job => 
          job.title.toLowerCase().includes(keyword) || 
          job.company.toLowerCase().includes(keyword)
        );
      }
      
      // 地点筛选
      if (this.selectedLocation !== '全部') {
        result = result.filter(job => job.location === this.selectedLocation);
      }
      
      // 薪资筛选
      if (this.selectedSalary !== '全部') {
        // 这里简化处理，实际逻辑可能更复杂
        result = result.filter(job => job.salary.includes(this.selectedSalary.replace('K', 'K')));
      }
      
      // 经验筛选
      if (this.selectedExperience !== '全部') {
        result = result.filter(job => job.experience.includes(this.selectedExperience));
      }
      
      // 学历筛选
      if (this.selectedEducation !== '全部') {
        result = result.filter(job => job.education === this.selectedEducation);
      }
      
      return result;
    },
    totalJobs() {
      return this.filteredJobs.length;
    },
    totalPages() {
      return Math.ceil(this.totalJobs / this.pageSize);
    },
    paginatedJobs() {
      const start = (this.currentPage - 1) * this.pageSize;
      const end = start + this.pageSize;
      return this.filteredJobs.slice(start, end);
    },
    displayedPages() {
      const pages = [];
      const maxPagesToShow = 5;
      
      if (this.totalPages <= maxPagesToShow) {
        // 如果总页数少于要显示的页数，直接显示所有页
        for (let i = 1; i <= this.totalPages; i++) {
          pages.push(i);
        }
      } else {
        // 否则显示当前页附近的页数
        let startPage = Math.max(1, this.currentPage - Math.floor(maxPagesToShow / 2));
        let endPage = startPage + maxPagesToShow - 1;
        
        if (endPage > this.totalPages) {
          endPage = this.totalPages;
          startPage = Math.max(1, endPage - maxPagesToShow + 1);
        }
        
        for (let i = startPage; i <= endPage; i++) {
          pages.push(i);
        }
      }
      
      return pages;
    }
  },
  methods: {
    searchJobs() {
      this.currentPage = 1; // 重置到第一页
    },
    selectLocation(location) {
      this.selectedLocation = location;
      this.currentPage = 1;
    },
    selectSalary(salary) {
      this.selectedSalary = salary;
      this.currentPage = 1;
    },
    selectExperience(experience) {
      this.selectedExperience = experience;
      this.currentPage = 1;
    },
    selectEducation(education) {
      this.selectedEducation = education;
      this.currentPage = 1;
    },
    changePage(page) {
      if (page < 1 || page > this.totalPages) return;
      this.currentPage = page;
    },
    viewJobDetail(jobId) {
      this.$router.push(`/job-detail/${jobId}`);
    }
  }
};
</script>

<style scoped>
.job-list-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 20px;
}

.job-list-header {
  text-align: center;
  margin-bottom: 40px;
}

.job-list-header h1 {
  font-size: 36px;
  color: #333;
  margin-bottom: 10px;
}

.job-list-header p {
  font-size: 18px;
  color: #666;
}

/* 搜索和筛选区域 */
.search-filter-container {
  margin-bottom: 30px;
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.search-bar {
  display: flex;
  padding: 20px;
  border-bottom: 1px solid #eee;
}

.search-bar input {
  flex: 1;
  padding: 12px 15px;
  border: 1px solid #ddd;
  border-radius: 4px 0 0 4px;
  font-size: 16px;
}

.search-bar input:focus {
  outline: none;
  border-color: #1890ff;
}

.search-btn {
  background-color: #1890ff;
  color: white;
  border: none;
  padding: 0 25px;
  border-radius: 0 4px 4px 0;
  cursor: pointer;
  font-size: 16px;
  transition: background-color 0.3s;
}

.search-btn:hover {
  background-color: #40a9ff;
}

.filter-options {
  padding: 15px 20px;
}

.filter-group {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.filter-group:last-child {
  margin-bottom: 0;
}

.filter-label {
  min-width: 80px;
  color: #666;
  font-weight: 500;
}

.filter-items {
  flex: 1;
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.filter-item {
  padding: 6px 12px;
  background-color: #f5f5f5;
  border-radius: 4px;
  font-size: 14px;
  color: #666;
  cursor: pointer;
  transition: all 0.3s;
}

.filter-item:hover {
  background-color: #e6f7ff;
  color: #1890ff;
}

.filter-item.active {
  background-color: #e6f7ff;
  color: #1890ff;
  font-weight: 500;
}

/* 职位列表 */
.jobs-container {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
  padding: 20px;
}

.no-jobs {
  text-align: center;
  padding: 40px 0;
  color: #999;
}

.job-items {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.job-item {
  display: flex;
  justify-content: space-between;
  padding: 20px;
  border: 1px solid #eee;
  border-radius: 8px;
  transition: all 0.3s;
  cursor: pointer;
}

.job-item:hover {
  border-color: #1890ff;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  transform: translateY(-2px);
}

.job-left {
  flex: 1;
}

.job-title-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.job-title {
  font-size: 18px;
  color: #333;
  margin: 0;
}

.job-salary {
  font-size: 18px;
  color: #ff7a45;
  font-weight: 500;
}

.job-tags {
  margin-bottom: 10px;
}

.job-tag {
  display: inline-block;
  margin-right: 10px;
  padding: 4px 8px;
  background-color: #f5f5f5;
  border-radius: 4px;
  font-size: 13px;
  color: #666;
}

.job-skills {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.skill-tag {
  background-color: #e6f7ff;
  color: #1890ff;
  padding: 3px 8px;
  border-radius: 4px;
  font-size: 12px;
}

.job-right {
  width: 250px;
  margin-left: 20px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  align-items: flex-end;
}

.company-info {
  display: flex;
  align-items: center;
}

.company-logo {
  width: 50px;
  height: 50px;
  object-fit: contain;
  margin-right: 10px;
  border-radius: 4px;
  border: 1px solid #eee;
}

.company-name {
  font-size: 16px;
  color: #333;
  margin-bottom: 5px;
}

.company-desc {
  font-size: 13px;
  color: #999;
}

.post-time {
  font-size: 14px;
  color: #999;
}

/* 分页 */
.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 30px;
  gap: 5px;
}

.page-num, .page-btn {
  min-width: 32px;
  height: 32px;
  line-height: 32px;
  text-align: center;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
  user-select: none;
}

.page-num {
  color: #666;
}

.page-num:hover, .page-btn:hover {
  background-color: #e6f7ff;
  color: #1890ff;
}

.page-num.active {
  background-color: #1890ff;
  color: white;
}

.page-btn {
  padding: 0 10px;
  color: #666;
}

.page-btn.disabled {
  color: #ccc;
  cursor: not-allowed;
  background-color: transparent;
}

/* 响应式样式 */
@media (max-width: 768px) {
  .job-item {
    flex-direction: column;
  }
  
  .job-right {
    width: 100%;
    margin-left: 0;
    margin-top: 15px;
    flex-direction: row;
    align-items: center;
  }
  
  .post-time {
    margin-left: auto;
  }
}
</style> 