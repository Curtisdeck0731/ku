<template>
  <div class="hr-consulting-container">
    <!-- 顶部横幅 -->
    <div class="hr-banner">
      <h1>HR管理咨询服务</h1>
      <p>专业团队助力企业人力资源管理优化与提升</p>
    </div>
    
    <div class="content-wrapper">
      <!-- 服务简介部分 -->
      <section class="intro-section">
        <h2>服务简介</h2>
        <p>睿才HR管理咨询服务致力于为企业提供全方位的人力资源管理解决方案。我们的顾问团队拥有丰富的行业经验和专业知识，能够深入了解企业需求，精准分析人力资源管理痛点，并提供量身定制的咨询服务，帮助企业建立高效、科学的人力资源管理体系。</p>
        <p>无论您是初创企业需要搭建人力资源管理架构，还是成熟企业需要优化现有人力资源管理流程，我们都能为您提供专业、高效的服务支持，助力企业实现人才战略目标。</p>
      </section>
      
      <!-- 主营业务部分 -->
      <section class="main-business-section">
        <div class="section-header">
          <h2>主营业务</h2>
          <p class="section-subtitle">提供全方位人力资源管理解决方案</p>
        </div>
        
        <div class="business-container">
          <div class="business-item">
            <div class="business-icon">
              <i class="icon-consulting">📚</i>
            </div>
            <div class="business-content">
              <div class="business-number">1</div>
              <h3>企业管理咨询、培训、人力资源管理项目搭建</h3>
              <p>提供企业管理诊断与咨询服务，精益生产与积分制导入，各类人力资源管理体系搭建与优化</p>
            </div>
          </div>
          
          <div class="business-item">
            <div class="business-icon">
              <i class="icon-ehr">💻</i>
            </div>
            <div class="business-content">
              <div class="business-number">2</div>
              <h3>E-HR（HR系统定制及开发）</h3>
              <p>根据企业需求定制开发人力资源管理系统，实现人力资源管理数字化、智能化</p>
            </div>
          </div>
          
          <div class="business-item">
            <div class="business-icon">
              <i class="icon-share">🔄</i>
            </div>
            <div class="business-content">
              <div class="business-number">3</div>
              <h3>共享人力资源管理中心</h3>
              <p>创新超级人力资源管理中心模式，为多家企业同时提供深度人力资源管理服务</p>
            </div>
          </div>
          
          <div class="business-item">
            <div class="business-icon">
              <i class="icon-outsource">🔗</i>
            </div>
            <div class="business-content">
              <div class="business-number">4</div>
              <h3>猎头、代招聘、劳务派遣、人力服务外包</h3>
              <p>提供人才寻访、招聘外包、劳务派遣、产线外包、项目外包等一站式人力资源服务</p>
            </div>
          </div>
        </div>
      </section>
      
      <!-- 服务项目部分 -->
      <section class="services-section">
        <div class="section-header">
          <h2>服务项目</h2>
          <p class="section-subtitle">专业定制，精准服务，助力企业人力资源管理升级</p>
        </div>
        
        <div class="services-tabs">
          <div class="tabs-header">
            <div class="tab-btn" :class="{ active: activeTab === 'tab1' }" @click="activeTab = 'tab1'">人才服务</div>
            <div class="tab-btn" :class="{ active: activeTab === 'tab2' }" @click="activeTab = 'tab2'">管理咨询</div>
            <div class="tab-btn" :class="{ active: activeTab === 'tab3' }" @click="activeTab = 'tab3'">培训体系</div>
            <div class="tab-btn" :class="{ active: activeTab === 'tab4' }" @click="activeTab = 'tab4'">资源共享</div>
          </div>
          
          <div class="tabs-content">
            <!-- 人才服务 Tab -->
            <div class="tab-pane" :class="{ active: activeTab === 'tab1' }">
              <div class="services-grid">
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-headhunting">🔍</i>
                  </div>
                  <h3>猎头</h3>
                  <p>高级人才寻访，高级人才委托招聘。为企业精准匹配符合组织文化和业务需求的中高层管理人才和关键岗位人才。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-staffing">👥</i>
                  </div>
                  <h3>劳务派遣</h3>
                  <p>劳务派遣单位与被派遣劳动者建立劳动关系，并将劳动者派遣到用工单位，被派遣劳动者在用工单位的指挥、监督下从事劳动的新型用工形式。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-recruitment">📋</i>
                  </div>
                  <h3>代理招聘</h3>
                  <p>代理招聘是为企业提供整体招聘解决方案，快捷高效地为企业招募到所需要人才。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-career">📈</i>
                  </div>
                  <h3>职业规划</h3>
                  <p>对职业生涯乃至人生进行持续的系统的计划的过程，它包括职业定位、目标设定和通道设计三个要素。</p>
                </div>
              </div>
            </div>
            
            <!-- 管理咨询 Tab -->
            <div class="tab-pane" :class="{ active: activeTab === 'tab2' }">
              <div class="services-grid">
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-consulting">🔄</i>
                  </div>
                  <h3>企业管理咨询</h3>
                  <p>企业管理咨询亦称"企业诊断"。企业管理专家运用科学方法，在调查分析的基础上，找出企业管理中存在的问题，提出具体改进方案，并指导实施，帮助企业改善经营管理的一种服务性活动。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-lean">⚙️</i>
                  </div>
                  <h3>精益生产导入</h3>
                  <p>精益生产有两大特征：准时生产、全员积极参与改善。正是因为两大特征，才能"以越来越少的投入获取越来越多的产出"。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-points">🏆</i>
                  </div>
                  <h3>积分制导入</h3>
                  <p>积分制管理是指把积分制度用于对人的管理，以积分来衡量人的自我价值，反映和考核人的综合表现，然后再把各种物资待遇、福利与积分挂钩，并向高分人群倾斜，从而达到激励人的主观能动性。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-performance">📊</i>
                  </div>
                  <h3>薪酬绩效方案</h3>
                  <p>所谓绩效管理，是指各级管理者和员工为了达到组织目标，共同参与的绩效计划制定、绩效辅导沟通、绩效考核评价、绩效结果应用、绩效目标提升的持续循环过程。</p>
                </div>
              </div>
            </div>
            
            <!-- 培训体系 Tab -->
            <div class="tab-pane" :class="{ active: activeTab === 'tab3' }">
              <div class="services-grid">
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-training">🎓</i>
                  </div>
                  <h3>培训分享</h3>
                  <p>涵盖管理培训、人力资源培训、通识培训、职业技能培训以及户外拓展体验式培训。帮助企业提升员工专业能力和职业素养。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-system">🔧</i>
                  </div>
                  <h3>培训体系建设</h3>
                  <p>为实现一定的培训目标，将培训三要素（讲师、学员、教材）进行合理、有计划、有系统的安排而形成的一种指导性文件。通常一个完整的培训体系包括：培训课程体系、培训师管理制度、培训效果评估和培训管理体系四部分组成。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-assessment">📝</i>
                  </div>
                  <h3>人才测评盘点</h3>
                  <p>通过人才盘点一辨识人才，全方位评价各级人才，让高潜浮出水面。实战练兵，展示并提升管理者的识人用人水平。统一语言，不同管理者用同一把尺子评价人。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-project">🏗️</i>
                  </div>
                  <h3>管理项目搭建</h3>
                  <p>人力资源管理项目（招聘体系、培训体系、绩效体系、薪酬福利体系、HR管理体系、HR三支柱模型）、企业管理类项目（战略管理、销售、5S等）等项目搭建服务。</p>
                </div>
              </div>
            </div>
            
            <!-- 资源共享 Tab -->
            <div class="tab-pane" :class="{ active: activeTab === 'tab4' }">
              <div class="services-grid">
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-sharing">🔄</i>
                  </div>
                  <h3>共享HR管理中心</h3>
                  <p>创新超级人力资源管理中心，共享HR专家指导并派驻HRD、HR同时支持多家中小企业人力资源工作，提高人效助力企业更好的发展。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-outsourcing">📦</i>
                  </div>
                  <h3>人力资源外包 (HRO)</h3>
                  <p>将人力资源管理的一些职能对外承包给专业机构操作的管理策略。旨在有效地提高效率，并使外包职能的运作更加专业化。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-project-outsourcing">🛠️</i>
                  </div>
                  <h3>项目外包</h3>
                  <p>一种外包给企业外部服务提供商来完成的经济活动，面临非核心工作、临时性项目、甚至于短期需求的事务，如果聘请正职人员，不但是成本的增加，项目结束后的人员去留问题也会是人事管理上的隐忧。</p>
                </div>
                
                <div class="service-card">
                  <div class="service-icon">
                    <i class="icon-files">📂</i>
                  </div>
                  <h3>人事档案托管</h3>
                  <p>人事档案是记录一个人的主要经历、政治面貌、品德作风等个人情况的文件材料，起着凭证、依据和参考的作用，在个人转正定级、职称申报、办理养老保险以及计算考研等相关证明时时都需要用到档案。</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>
      
      <!-- 咨询流程部分 -->
      <section class="process-section">
        <h2>咨询流程</h2>
        <div class="process-steps">
          <div class="step">
            <div class="step-number">01</div>
            <div class="step-content">
              <h3>需求分析</h3>
              <p>深入了解企业背景、业务特点和管理痛点，明确咨询目标和范围。</p>
            </div>
          </div>
          
          <div class="step">
            <div class="step-number">02</div>
            <div class="step-content">
              <h3>方案设计</h3>
              <p>基于需求分析结果，制定符合企业实际情况的解决方案。</p>
            </div>
          </div>
          
          <div class="step">
            <div class="step-number">03</div>
            <div class="step-content">
              <h3>方案实施</h3>
              <p>协助企业落地执行方案，提供专业指导和培训支持。</p>
            </div>
          </div>
          
          <div class="step">
            <div class="step-number">04</div>
            <div class="step-content">
              <h3>效果评估</h3>
              <p>跟踪方案实施效果，收集反馈意见，持续优化改进。</p>
            </div>
          </div>
        </div>
      </section>
      
      <!-- 团队专家介绍部分 -->
      <section class="team-section">
        <div class="section-header">
          <h2>团队专家介绍</h2>
          <p class="section-subtitle">拥有丰富经验的专业人力资源顾问团队</p>
        </div>
        
        <div class="experts-container">
          <!-- 专家卡片 -->
          <div class="expert-card">
            <div class="expert-header">
              <div class="expert-avatar">
                <img src="/images/experts/Kong.png" alt="孔华林" />
              </div>
              <div class="expert-title">
                <h3>孔华林</h3>
                <span class="expert-position">CEO</span>
              </div>
            </div>
            <div class="expert-info">
              <ul class="expert-details">
                <li>国家高级（一级）人力资源管理师、高级企业管理咨询师</li>
                <li>亚商MBA硕士、荆门市新联会秘书长、职业经理人分会会长</li>
                <li>人力资源管理师协会常务副会长、智库联盟杰出经理人</li>
                <li>湖北睿才创始人</li>
              </ul>
            </div>
          </div>
          
          <div class="expert-card">
            <div class="expert-header">
              <div class="expert-avatar">
                <img src="/images/experts/Tu.png" alt="涂洪波" />
              </div>
              <div class="expert-title">
                <h3>涂洪波</h3>
                <span class="expert-position">特聘教授</span>
              </div>
            </div>
            <div class="expert-info">
              <ul class="expert-details">
                <li>教育部学位与研究生教育发展中心博士、硕士学位论文评审专家</li>
                <li>湖北省科技成果评审专家、管理学博士、教授、博士生导师</li>
                <li>主持中省市项目十余项，参与企业管理项目十余项</li>
                <li>出版学术专著2部，发表学术论文40多篇</li>
              </ul>
            </div>
          </div>
          
          <div class="expert-card">
            <div class="expert-header">
              <div class="expert-avatar">
                <img src="/images/experts/Liu.png" alt="刘昌新" />
              </div>
              <div class="expert-title">
                <h3>刘昌新</h3>
                <span class="expert-position">高级顾问</span>
              </div>
            </div>
            <div class="expert-info">
              <ul class="expert-details">
                <li>中科院博士，中国科学院科技战略咨询研究院副研究员</li>
                <li>主持或参与国家重点研发计划项目、国家自然科学基金等20余项</li>
                <li>在SCI/SSCI、中文核心期刊上发表论文60余篇</li>
                <li>申请获软件著作权3份，政策建议报告多次被中办、国办采用</li>
              </ul>
            </div>
          </div>
          
          <div class="expert-card">
            <div class="expert-header">
              <div class="expert-avatar">
                <img src="/images/experts/KongFang.png" alt="孔方圆" />
              </div>
              <div class="expert-title">
                <h3>孔方圆</h3>
                <span class="expert-position">合作专家</span>
              </div>
            </div>
            <div class="expert-info">
              <ul class="expert-details">
                <li>佛山森普咨询管理公司创始人</li>
                <li>首届顺德政府质量奖评审专家</li>
                <li>精益生产管理提升首席顾问师</li>
                <li>中小企业老板高绩效团队顾问</li>
              </ul>
            </div>
          </div>
          
          <div class="expert-card">
            <div class="expert-header">
              <div class="expert-avatar">
                <img src="/images/experts/Shi.png" alt="史济明" />
              </div>
              <div class="expert-title">
                <h3>史济明</h3>
                <span class="expert-position">高级顾问</span>
              </div>
            </div>
            <div class="expert-info">
              <ul class="expert-details">
                <li>人力资源管理专家</li>
                <li>武汉大学工商管理硕士（MBA）</li>
                <li>麦可睿商业研究院院长</li>
                <li>国家高级人力资源管理师</li>
                <li>湖北省经信委中小企业服务中心专家库成员</li>
              </ul>
            </div>
          </div>
          
          <div class="expert-card">
            <div class="expert-header">
              <div class="expert-avatar">
                <img src="/images/experts/ChenSheng.png" alt="陈盛棋" />
              </div>
              <div class="expert-title">
                <h3>陈盛棋</h3>
                <span class="expert-position">高级顾问</span>
              </div>
            </div>
            <div class="expert-info">
              <ul class="expert-details">
                <li>高级人力资源管理师、高级经济师、高级经营师</li>
                <li>注册一级建造师、电气工程师、ISO9001国家注册审核员</li>
                <li>武汉市创业导师、长江创业导师、武昌博士创业联盟创业导师</li>
                <li>武汉大学、华中科技大学等多所高校特邀讲师</li>
              </ul>
            </div>
          </div>
          
          <div class="expert-card">
            <div class="expert-header">
              <div class="expert-avatar">
                <img src="/images/experts/Rong.png" alt="荣凯峰" />
              </div>
              <div class="expert-title">
                <h3>荣凯峰</h3>
                <span class="expert-position">高级顾问</span>
              </div>
            </div>
            <div class="expert-info">
              <ul class="expert-details">
                <li>管理学博士，湖北省优秀共产党员</li>
                <li>国家高级经济师、企业人力资源管理师、化学工程师</li>
                <li>长江大学特聘专家</li>
                <li>管理学、国学、党史等课程讲师</li>
                <li>荆门市人力资源管理师协会荣誉会长</li>
                <li>荆门掇刀区作协副主席</li>
              </ul>
            </div>
          </div>
          
          <div class="expert-card">
            <div class="expert-header">
              <div class="expert-avatar">
                <img src="/images/experts/Yang.png" alt="杨先科" />
              </div>
              <div class="expert-title">
                <h3>杨先科</h3>
                <span class="expert-position">高级顾问</span>
              </div>
            </div>
            <div class="expert-info">
              <ul class="expert-details">
                <li>郑州轻工业大学本科毕业后，武汉大学和华南理工大学研究生学位</li>
                <li>国家高级（一级）人力资源管理师，全国高级经济师</li>
                <li>20多年职场生涯和授课经历，有三家上市公司中高层管理岗位经验</li>
                <li>是李宁荆门工业园的创始人之一，是美的学院、李宁集团授牌的金牌讲师</li>
                <li>在企业战略管理、激励机制、绩效变革、企业文化建设等方面有深入研究</li>
                <li>为美的、卫龙、云帆物业等国内多家公司提供管理咨询服务</li>
              </ul>
            </div>
          </div>
        </div>
      </section>
      
      <!-- 成功案例部分 -->
      <section class="case-section">
        <h2>成功案例</h2>
        <div class="case-slider">
          <div class="case-item">
            <h3>某科技公司组织架构优化</h3>
            <p class="case-company">行业：互联网科技</p>
            <p class="case-challenge">挑战：随着业务快速扩张，原有组织架构已不能支撑业务发展需求，部门职责不清，沟通效率低下。</p>
            <p class="case-solution">解决方案：通过对业务流程梳理和组织诊断，重新设计了扁平化的矩阵式组织架构，明确各部门职责和协作机制。</p>
            <p class="case-result">成效：组织效能提升30%，决策流程优化，内部沟通更加顺畅，为业务快速发展提供了有力支撑。</p>
          </div>
          
          <div class="case-item">
            <h3>某制造企业绩效管理体系改造</h3>
            <p class="case-company">行业：制造业</p>
            <p class="case-challenge">挑战：传统绩效考核流于形式，难以发挥激励作用，员工积极性不高。</p>
            <p class="case-solution">解决方案：构建了以OKR为核心的绩效管理体系，注重过程管理和结果导向相结合，增加即时反馈机制。</p>
            <p class="case-result">成效：员工参与度提高50%，绩效改进明显，管理层与员工之间形成良性沟通，企业整体业绩提升20%。</p>
          </div>
          
          <div class="case-item">
            <h3>某集团公司人才培养体系构建</h3>
            <p class="case-company">行业：综合集团</p>
            <p class="case-challenge">挑战：集团快速发展，中高层管理人才短缺，内部晋升通道不畅，人才梯队建设薄弱。</p>
            <p class="case-solution">解决方案：搭建了多层级人才培养体系，包括新员工培训、专业人才培养和管理人才发展三大模块，并建立了内部讲师队伍。</p>
            <p class="case-result">成效：内部人才供给率提升40%，关键岗位人才储备充足，员工满意度提高25%，人才流失率降低15%。</p>
          </div>
        </div>
      </section>
      
      <!-- 创新项目介绍部分 -->
      <section class="innovation-section">
        <div class="section-header">
          <h2>创新项目介绍</h2>
          <p class="section-subtitle">共享人力资源管理服务中心</p>
        </div>
        
        <div class="innovation-container">
          <!-- 项目背景 -->
          <div class="innovation-block">
            <h3 class="innovation-title">
              <span class="innovation-icon">🔍</span>
              项目背景
            </h3>
            <div class="innovation-content">
              <p>中小企业普遍面临的人力资源管理问题包括招聘、留存和培养员工的困难。薪酬体系不完善，缺乏有效的绩效激励和培训体系，导致员工缺乏动力和执行力，团队整体战斗力和创新能力不足。管理混乱，人效低下，责任心缺失，依赖老板单方面操心。这些问题根源于缺乏专业的人力资源管理，尤其在环境变化时问题更加明显。</p>
            </div>
          </div>
          
          <!-- 企业常规解决思路及痛点 -->
          <div class="innovation-block">
            <h3 class="innovation-title">
              <span class="innovation-icon">❓</span>
              企业常规解决思路及痛点
            </h3>
            <div class="innovation-content">
              <p>企业通过每年25-40万的成本设立人力资源部，增大了中小企业投入压力。HR人员单一、专业性、行业性不全面，没有广泛的经验来支撑企业更好的发展。薪酬、个人发展以及人文环境等原因常常会导致流失更替，人力成本较大浪费且人力资源管理工作不能成体系有效衔接。</p>
            </div>
          </div>
          
          <!-- 创新共享人力资源管理服务中心 -->
          <div class="innovation-block">
            <h3 class="innovation-title">
              <span class="innovation-icon">💡</span>
              创新共享人力资源管理服务中心
            </h3>
            <div class="innovation-content">
              <p>睿才人力通过成立超级人力资源管理中心，整合了人力资源六大模块和三支柱管理模式，招募了经验丰富的中高级人力资源管理师，为企业提供定制化的人力资源解决方案。此外，睿才还与高校和专业协会合作，不断研发适应现代企业的管理模式，以促进企业的快速发展。</p>
            </div>
          </div>
        </div>
        
        <!-- 创新项目优势 -->
        <div class="advantages-container">
          <h3 class="advantages-title">我们的优势</h3>
          
          <div class="advantages-grid">
            <div class="advantage-item">
              <div class="advantage-number">01</div>
              <div class="advantage-content">
                <h4>降低成本</h4>
                <p>共享人力资源团队人力管理成本降低15万-30万/年对中小企业压力小</p>
              </div>
            </div>
            
            <div class="advantage-item">
              <div class="advantage-number">02</div>
              <div class="advantage-content">
                <h4>专业团队</h4>
                <p>共享人力资源团队持证上岗，专业性强、涉足行业多，以团队形式参与调研及规划，有广泛的经验和宽广的专业来支撑企业更好的发展</p>
              </div>
            </div>
            
            <div class="advantage-item">
              <div class="advantage-number">03</div>
              <div class="advantage-content">
                <h4>合作稳固</h4>
                <p>共享人力资源团队稳定性强，信号长期稳定合作，不担心人员流失更替，与企业共同发展成长</p>
              </div>
            </div>
            
            <div class="advantage-item">
              <div class="advantage-number">04</div>
              <div class="advantage-content">
                <h4>高效配套</h4>
                <p>共享人力资源团队属于团队作战，人力资源管理技术更专业、配套服务更效率，落地实操性更强</p>
              </div>
            </div>
          </div>
        </div>
        
        <!-- 服务信息 -->
        <div class="service-info">
          <div class="service-info-item">
            <h4>服务对象</h4>
            <p>中小企业、人力资源管理薄弱的企业、需要人力资源管理赋能的企业、招商引资新投产企业</p>
          </div>
          
          <div class="service-info-item">
            <h4>服务方式</h4>
            <p>1+N（一个全职HR加N个高级人力资源管理师专家以团队形式支撑）</p>
          </div>
        </div>
      </section>
      
      <!-- 咨询预约部分 -->
      <section class="contact-section">
        <h2>咨询预约</h2>
        <div class="contact-content">
          <div class="contact-info">
            <h3>联系方式</h3>
            <p><i class="icon-phone">📞</i> 咨询电话：18572661888</p>
            <p><i class="icon-email">📧</i> 电子邮箱：
              @ruicai.com</p>
            <p><i class="icon-address">📍</i> 公司地址：湖北省荆门市东宝区人力资源产业园A2栋三楼</p>
            <p class="contact-note">我们的顾问将在24小时内与您联系，为您提供专业咨询服务。</p>
          </div>
          
          <div class="contact-form">
            <h3>预约表单</h3>
            <div class="form-group">
              <label for="company">公司名称 <span class="required">*</span></label>
              <input type="text" id="company" v-model="contactForm.company" placeholder="请输入公司名称">
            </div>
            
            <div class="form-group">
              <label for="name">联系人 <span class="required">*</span></label>
              <input type="text" id="name" v-model="contactForm.name" placeholder="请输入联系人姓名">
            </div>
            
            <div class="form-group">
              <label for="position">职位</label>
              <input type="text" id="position" v-model="contactForm.position" placeholder="请输入您的职位">
            </div>
            
            <div class="form-group">
              <label for="phone">联系电话 <span class="required">*</span></label>
              <input type="tel" id="phone" v-model="contactForm.phone" placeholder="请输入联系电话">
            </div>
            
            <div class="form-group">
              <label for="email">电子邮箱</label>
              <input type="email" id="email" v-model="contactForm.email" placeholder="请输入电子邮箱">
            </div>
            
            <div class="form-group">
              <label for="service">咨询项目 <span class="required">*</span></label>
              <select id="service" v-model="contactForm.service">
                <option value="">请选择咨询项目</option>
                <option value="HR战略规划">HR战略规划</option>
                <option value="组织架构设计">组织架构设计</option>
                <option value="绩效管理体系">绩效管理体系</option>
                <option value="薪酬福利体系">薪酬福利体系</option>
                <option value="人才培养体系">人才培养体系</option>
                <option value="企业文化建设">企业文化建设</option>
                <option value="其他">其他</option>
              </select>
            </div>
            
            <div class="form-group">
              <label for="message">咨询需求</label>
              <textarea id="message" v-model="contactForm.message" rows="4" placeholder="请简要描述您的咨询需求"></textarea>
            </div>
            
            <button type="submit" class="submit-btn" @click.prevent="submitForm">提交预约</button>
          </div>
        </div>
      </section>
    </div>
    
    <!-- 预约成功弹窗 -->
    <div class="modal-overlay" v-if="showSuccessModal" @click="showSuccessModal = false">
      <div class="modal-content" @click.stop>
        <div class="success-icon">✓</div>
        <h3>预约提交成功！</h3>
        <p>感谢您的咨询预约，我们的顾问将在24小时内与您联系。</p>
        <button @click="showSuccessModal = false">确定</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Hr',
  data() {
    return {
      contactForm: {
        company: '',
        name: '',
        position: '',
        phone: '',
        email: '',
        service: '',
        message: ''
      },
      showSuccessModal: false,
      activeTab: 'tab1'  // 默认激活第一个标签页
    }
  },
  methods: {
    submitForm() {
      // 表单验证
      if (!this.contactForm.company || !this.contactForm.name || !this.contactForm.phone || !this.contactForm.service) {
        alert('请填写必填项!');
        return;
      }
      
      // 这里可以添加实际的API调用，将预约数据发送到后端
      console.log('提交的预约数据:', this.contactForm);
      
      // 显示成功弹窗
      this.showSuccessModal = true;
      
      // 清空表单
      this.resetForm();
    },
    resetForm() {
      this.contactForm = {
        company: '',
        name: '',
        position: '',
        phone: '',
        email: '',
        service: '',
        message: ''
      };
    }
  }
}
</script>

<style scoped>
.hr-consulting-container {
  padding-top: 20px;
  max-width: 1200px;
  margin: 0 auto;
  font-family: "Microsoft YaHei", "Helvetica Neue", Helvetica, Arial, sans-serif;
}

.hr-banner {
  background: linear-gradient(135deg, #1890ff 0%, #0050b3 100%);
  color: white;
  padding: 50px 20px;
  text-align: center;
  border-radius: 8px;
  margin-bottom: 40px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.hr-banner h1 {
  font-size: 2.8rem;
  margin: 0;
  margin-bottom: 15px;
  font-weight: 600;
  letter-spacing: 1px;
}

.hr-banner p {
  font-size: 1.3rem;
  margin: 0;
  opacity: 0.9;
}

.content-wrapper {
  padding: 0 20px;
}

section {
  margin-bottom: 60px;
}

h2 {
  font-size: 2rem;
  color: #333;
  margin-bottom: 25px;
  position: relative;
  padding-bottom: 12px;
  font-weight: 600;
}

h2::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 70px;
  height: 4px;
  background-color: #1890ff;
  border-radius: 2px;
}

.section-header {
  text-align: center;
  margin-bottom: 40px;
  position: relative;
}

.section-header h2 {
  font-size: 2.2rem;
  color: #333;
  margin-bottom: 15px;
}

.section-divider {
  width: 60px;
  height: 3px;
  background: linear-gradient(90deg, #1890ff, #39bbff);
  margin: 0 auto 20px;
  border-radius: 3px;
}

.section-subtitle {
  font-size: 1.1rem;
  color: #666;
  max-width: 700px;
  margin: 0 auto;
  line-height: 1.6;
}

.intro-section p {
  font-size: 1.1rem;
  line-height: 1.7;
  color: #444;
  margin-bottom: 15px;
}

/* 服务项目样式 */
.services-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
  margin: 0 auto;
}

.service-card {
  background-color: #fff;
  padding: 30px;
  border-radius: 10px;
  box-shadow: 0 3px 15px rgba(0, 0, 0, 0.08);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  border: 1px solid #f0f0f0;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.service-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.12);
}

.service-icon {
  font-size: 3rem;
  color: #fff;
  margin-bottom: 20px;
  background: linear-gradient(135deg, #1890ff 0%, #096dd9 100%);
  width: 70px;
  height: 70px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s ease;
  box-shadow: 0 5px 15px rgba(24, 144, 255, 0.2);
}

.service-card:hover .service-icon {
  transform: translateY(-5px) rotate(5deg);
  box-shadow: 0 8px 20px rgba(24, 144, 255, 0.3);
}

.service-card h3 {
  color: #333;
  margin-top: 0;
  margin-bottom: 15px;
  font-size: 1.4rem;
  font-weight: 600;
  position: relative;
  padding-bottom: 12px;
}

.service-card h3::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 40px;
  height: 2px;
  background-color: #1890ff;
  transition: width 0.3s ease;
}

.service-card:hover h3::after {
  width: 60px;
}

.service-card p {
  color: #555;
  line-height: 1.6;
  flex-grow: 1;
}

/* 咨询流程样式 */
.process-steps {
  display: flex;
  flex-wrap: wrap;
  gap: 25px;
  margin-top: 30px;
}

.step {
  flex: 1;
  min-width: 220px;
  display: flex;
  align-items: flex-start;
  padding: 25px;
  background-color: #fff;
  border-radius: 10px;
  box-shadow: 0 3px 12px rgba(0, 0, 0, 0.06);
  border: 1px solid #f0f0f0;
}

.step-number {
  font-size: 2.5rem;
  font-weight: bold;
  color: #1890ff;
  margin-right: 18px;
  line-height: 1;
}

.step-content h3 {
  margin-top: 0;
  margin-bottom: 12px;
  color: #333;
  font-weight: 600;
  font-size: 1.3rem;
}

.step-content p {
  margin: 0;
  color: #555;
  line-height: 1.5;
}

/* 团队专家介绍样式重构 */
.team-section {
  background-color: #f8f9fa;
  padding: 50px 30px;
  border-radius: 10px;
  margin-bottom: 60px;
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.05);
}

.section-header {
  text-align: center;
  margin-bottom: 50px;
}

.section-header h2 {
  text-align: center;
  font-size: 2.2rem;
}

.section-header h2::after {
  left: 50%;
  transform: translateX(-50%);
  width: 80px;
  height: 4px;
}

.section-subtitle {
  font-size: 1.2rem;
  color: #666;
  margin-top: 15px;
  max-width: 700px;
  margin-left: auto;
  margin-right: auto;
}

.experts-container {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(380px, 1fr));
  gap: 30px;
  justify-content: center;
}

.expert-card {
  background-color: #fff;
  border-radius: 12px;
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  transition: all 0.4s ease;
  border: 1px solid #f0f0f0;
  height: 100%;
  display: flex;
  flex-direction: column;
  transform: translateY(0);
}

.expert-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 15px 30px rgba(24, 144, 255, 0.15);
  border-color: rgba(24, 144, 255, 0.3);
}

.expert-header {
  padding: 25px 20px;
  background: linear-gradient(135deg, #1890ff 0%, #0050b3 100%);
  color: white;
  display: flex;
  align-items: center;
  gap: 20px;
  position: relative;
  overflow: hidden;
}

.expert-header::before {
  content: '';
  position: absolute;
  top: -20px;
  right: -20px;
  width: 100px;
  height: 100px;
  background: rgba(255, 255, 255, 0.1);
  border-radius: 50%;
}

.expert-avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  overflow: hidden;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
  border: 3px solid rgba(255, 255, 255, 0.5);
  flex-shrink: 0;
  position: relative;
  transition: all 0.3s ease;
}

.expert-card:hover .expert-avatar {
  transform: scale(1.05);
  border-color: rgba(255, 255, 255, 0.8);
}

.expert-avatar img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  object-position: center top;
}

.expert-title {
  flex-grow: 1;
}

.expert-title h3 {
  margin: 0;
  font-size: 1.5rem;
  font-weight: 600;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.expert-position {
  display: inline-block;
  background-color: rgba(255, 255, 255, 0.2);
  padding: 5px 15px;
  border-radius: 20px;
  margin-top: 10px;
  font-size: 0.95rem;
  font-weight: 500;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.expert-info {
  padding: 25px;
  flex-grow: 1;
  display: flex;
  flex-direction: column;
  background-color: #fff;
  position: relative;
}

.expert-details {
  list-style-type: none;
  padding: 0;
  margin: 0;
}

.expert-details li {
  position: relative;
  padding-left: 20px;
  margin-bottom: 12px;
  color: #444;
  line-height: 1.6;
}

.expert-details li::before {
  content: "•";
  color: #1890ff;
  font-weight: bold;
  position: absolute;
  left: 0;
  font-size: 1.2rem;
}

.expert-details li:last-child {
  margin-bottom: 0;
}

/* 添加浮动背景效果 */
.team-section::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, rgba(24, 144, 255, 0.03) 0%, rgba(0, 0, 0, 0) 100%);
  pointer-events: none;
}

/* 成功案例样式 */
.case-slider {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 30px;
}

.case-item {
  background-color: #fff;
  padding: 30px;
  border-radius: 10px;
  box-shadow: 0 3px 15px rgba(0, 0, 0, 0.06);
  border: 1px solid #f0f0f0;
  transition: transform 0.3s ease;
}

.case-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
}

.case-item h3 {
  color: #333;
  margin-top: 0;
  margin-bottom: 15px;
  font-size: 1.4rem;
  font-weight: 600;
}

.case-company {
  color: #1890ff;
  font-weight: 500;
  margin-bottom: 20px;
  font-size: 1.1rem;
}

.case-challenge, .case-solution, .case-result {
  margin-bottom: 15px;
  line-height: 1.6;
  color: #444;
}

.case-challenge::before, .case-solution::before, .case-result::before {
  font-weight: bold;
  color: #333;
}

.case-challenge::before {
  content: "挑战: ";
}

.case-solution::before {
  content: "解决方案: ";
}

.case-result::before {
  content: "成效: ";
}

/* 联系表单样式 */
.contact-section h2 {
  text-align: center;
}

.contact-section h2::after {
  left: 50%;
  transform: translateX(-50%);
}

.contact-content {
  display: flex;
  flex-wrap: wrap;
  gap: 40px;
  margin-top: 40px;
}

.contact-info, .contact-form {
  flex: 1;
  min-width: 320px;
}

.contact-info {
  background-color: #fff;
  padding: 35px;
  border-radius: 10px;
  box-shadow: 0 3px 15px rgba(0, 0, 0, 0.06);
  border: 1px solid #f0f0f0;
}

.contact-info h3, .contact-form h3 {
  margin-top: 0;
  margin-bottom: 25px;
  color: #333;
  font-size: 1.5rem;
  font-weight: 600;
}

.contact-info p {
  margin-bottom: 18px;
  color: #444;
  display: flex;
  align-items: center;
  font-size: 1.05rem;
}

.contact-info i {
  margin-right: 15px;
  color: #1890ff;
  font-size: 1.4rem;
}

.contact-note {
  margin-top: 25px;
  font-style: italic;
  color: #666;
  padding: 15px;
  background-color: #f9f9f9;
  border-radius: 6px;
  border-left: 4px solid #1890ff;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  color: #444;
  font-weight: 500;
}

.required {
  color: #ff4d4f;
  margin-left: 3px;
}

.form-group input, .form-group select, .form-group textarea {
  width: 100%;
  padding: 12px 15px;
  border: 1px solid #d9d9d9;
  border-radius: 6px;
  font-size: 1rem;
  transition: all 0.3s;
}

.form-group input:focus, .form-group select:focus, .form-group textarea:focus {
  border-color: #1890ff;
  outline: none;
  box-shadow: 0 0 0 2px rgba(24, 144, 255, 0.2);
}

.submit-btn {
  background-color: #1890ff;
  color: white;
  border: none;
  padding: 14px 30px;
  border-radius: 6px;
  font-size: 1.1rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
  box-shadow: 0 2px 8px rgba(24, 144, 255, 0.3);
}

.submit-btn:hover {
  background-color: #40a9ff;
  box-shadow: 0 4px 12px rgba(24, 144, 255, 0.4);
}

/* 成功弹窗样式 */
.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.6);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  backdrop-filter: blur(5px);
}

.modal-content {
  background-color: white;
  padding: 40px;
  border-radius: 12px;
  text-align: center;
  max-width: 450px;
  width: 90%;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.15);
}

.success-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 70px;
  height: 70px;
  background-color: #52c41a;
  color: white;
  font-size: 35px;
  border-radius: 50%;
  margin: 0 auto 25px;
  box-shadow: 0 4px 12px rgba(82, 196, 26, 0.3);
}

.modal-content h3 {
  margin-top: 0;
  color: #333;
  font-size: 1.8rem;
  font-weight: 600;
}

.modal-content p {
  color: #555;
  margin-bottom: 25px;
  font-size: 1.1rem;
  line-height: 1.5;
}

.modal-content button {
  background-color: #1890ff;
  color: white;
  border: none;
  padding: 12px 25px;
  border-radius: 6px;
  font-size: 1.1rem;
  cursor: pointer;
  transition: all 0.3s;
  font-weight: 500;
}

.modal-content button:hover {
  background-color: #40a9ff;
}

/* 主营业务部分样式 */
.main-business-section {
  padding: 50px 30px;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9f2ff 100%);
  border-radius: 12px;
  margin-bottom: 60px;
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.05);
  position: relative;
  overflow: hidden;
}

.main-business-section::before {
  content: '';
  position: absolute;
  top: 0;
  right: 0;
  width: 300px;
  height: 300px;
  background: radial-gradient(circle, rgba(24, 144, 255, 0.1) 0%, rgba(255, 255, 255, 0) 70%);
  border-radius: 50%;
  z-index: 1;
  pointer-events: none;
}

.business-container {
  display: flex;
  flex-direction: column;
  gap: 25px;
  position: relative;
  z-index: 2;
}

.business-item {
  background-color: #fff;
  border-radius: 12px;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
  padding: 0;
  transition: all 0.4s ease;
  overflow: hidden;
  display: flex;
  border: 1px solid #f0f0f0;
}

.business-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 30px rgba(24, 144, 255, 0.15);
  border-color: rgba(24, 144, 255, 0.3);
}

.business-icon {
  background: linear-gradient(135deg, #1890ff 0%, #0050b3 100%);
  color: white;
  padding: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 2.5rem;
  min-width: 100px;
}

.business-content {
  padding: 25px 30px;
  position: relative;
  flex-grow: 1;
}

.business-number {
  position: absolute;
  top: 20px;
  right: 20px;
  width: 36px;
  height: 36px;
  background-color: rgba(24, 144, 255, 0.1);
  color: #1890ff;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 1.2rem;
  font-weight: bold;
}

.business-content h3 {
  margin: 0 0 15px;
  font-size: 1.4rem;
  color: #333;
  font-weight: 600;
  padding-right: 40px;
}

.business-content p {
  margin: 0;
  color: #666;
  line-height: 1.6;
}

/* 服务项目部分样式更新 */
.services-section {
  padding: 50px 30px;
  border-radius: 12px;
  margin-bottom: 60px;
  background-color: #fff;
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.05);
}

.services-tabs {
  margin-top: 40px;
}

.tabs-header {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  border-bottom: 2px solid #f0f0f0;
  margin-bottom: 30px;
  text-align: center;
}

.tab-btn {
  padding: 12px 15px;
  font-size: 1.1rem;
  font-weight: 500;
  color: #666;
  cursor: pointer;
  position: relative;
  transition: all 0.3s ease;
}

.tab-btn:hover {
  color: #1890ff;
}

.tab-btn.active {
  color: #1890ff;
  font-weight: 600;
}

.tab-btn.active::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 100%;
  height: 3px;
  background-color: #1890ff;
  transition: all 0.3s ease;
}

.tabs-content {
  position: relative;
}

.tab-pane {
  display: none;
  animation: fadeIn 0.5s ease forwards;
}

.tab-pane.active {
  display: block;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}

.services-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 30px;
  margin: 0 auto;
}

.service-card {
  background-color: #fff;
  padding: 30px;
  border-radius: 10px;
  box-shadow: 0 3px 15px rgba(0, 0, 0, 0.08);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
  border: 1px solid #f0f0f0;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.service-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 15px 30px rgba(24, 144, 255, 0.15);
  border-color: rgba(24, 144, 255, 0.3);
}

.service-icon {
  font-size: 3rem;
  color: #fff;
  margin-bottom: 20px;
  background: linear-gradient(135deg, #1890ff 0%, #096dd9 100%);
  width: 70px;
  height: 70px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s ease;
  box-shadow: 0 5px 15px rgba(24, 144, 255, 0.2);
}

.service-card:hover .service-icon {
  transform: translateY(-5px) rotate(5deg);
  box-shadow: 0 8px 20px rgba(24, 144, 255, 0.3);
}

.service-card h3 {
  color: #333;
  margin-top: 0;
  margin-bottom: 15px;
  font-size: 1.4rem;
  font-weight: 600;
  position: relative;
  padding-bottom: 12px;
}

.service-card h3::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  width: 40px;
  height: 2px;
  background-color: #1890ff;
  transition: width 0.3s ease;
}

.service-card:hover h3::after {
  width: 60px;
}

.service-card p {
  color: #555;
  line-height: 1.6;
  flex-grow: 1;
}

/* 创新项目介绍部分样式 */
.innovation-section {
  padding: 50px 30px;
  background: linear-gradient(135deg, #f0f7ff 0%, #e6f7ff 100%);
  border-radius: 12px;
  margin-bottom: 60px;
  position: relative;
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.05);
}

.innovation-container {
  margin-top: 40px;
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.innovation-block {
  background-color: #fff;
  border-radius: 12px;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.innovation-title {
  background: linear-gradient(135deg, #1890ff 0%, #096dd9 100%);
  color: white;
  margin: 0;
  padding: 20px;
  font-size: 1.4rem;
  display: flex;
  align-items: center;
  gap: 15px;
}

.innovation-icon {
  background-color: rgba(255, 255, 255, 0.2);
  width: 40px;
  height: 40px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 1.2rem;
}

.innovation-content {
  padding: 25px;
}

.innovation-content p {
  margin: 0;
  color: #444;
  line-height: 1.8;
  font-size: 1.05rem;
}

/* 优势部分样式 */
.advantages-container {
  margin-top: 50px;
}

.advantages-title {
  text-align: center;
  font-size: 1.8rem;
  color: #333;
  margin-bottom: 30px;
  position: relative;
}

.advantages-title::after {
  content: '';
  position: absolute;
  bottom: -10px;
  left: 50%;
  transform: translateX(-50%);
  width: 60px;
  height: 3px;
  background-color: #1890ff;
  border-radius: 3px;
}

.advantages-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 25px;
  margin-top: 40px;
}

.advantage-item {
  background: white;
  border-radius: 12px;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
  padding: 25px;
  display: flex;
  gap: 20px;
  transition: all 0.3s ease;
}

.advantage-item:hover {
  transform: translateY(-5px);
  box-shadow: 0 15px 30px rgba(24, 144, 255, 0.1);
}

.advantage-number {
  font-size: 2.5rem;
  font-weight: bold;
  color: #1890ff;
  opacity: 0.8;
  line-height: 1;
}

.advantage-content h4 {
  margin: 0 0 10px;
  color: #333;
  font-size: 1.3rem;
}

.advantage-content p {
  margin: 0;
  color: #666;
  line-height: 1.6;
}

/* 服务信息样式 */
.service-info {
  margin-top: 50px;
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 30px;
}

.service-info-item {
  background-color: #fff;
  border-radius: 12px;
  padding: 25px;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
}

.service-info-item h4 {
  margin: 0 0 15px;
  color: #1890ff;
  font-size: 1.2rem;
  position: relative;
  padding-left: 15px;
}

.service-info-item h4::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  height: 100%;
  width: 4px;
  background-color: #1890ff;
  border-radius: 2px;
}

.service-info-item p {
  margin: 0;
  color: #444;
  line-height: 1.6;
}

/* 响应式设计优化 */
@media (min-width: 1200px) {
  .services-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .experts-container {
    grid-template-columns: 1fr;
  }
  
  .expert-card {
    max-width: 500px;
    margin: 0 auto;
  }
  
  .team-section {
    padding: 40px 20px;
  }
  
  .section-header h2 {
    font-size: 2rem;
  }

  .business-item {
    flex-direction: column;
  }
  
  .business-icon {
    padding: 20px;
    min-width: auto;
  }
  
  .business-number {
    top: 15px;
    right: 15px;
  }

  .innovation-section {
    padding: 40px 20px;
  }
  
  .advantages-grid {
    grid-template-columns: 1fr;
  }
  
  .service-info {
    grid-template-columns: 1fr;
  }
  
  .tabs-header {
    grid-template-columns: repeat(2, 1fr);
    gap: 10px;
  }
  
  .tab-btn {
    padding: 10px 5px;
    font-size: 1rem;
    border-bottom: 1px solid #f0f0f0;
  }
  
  .tab-btn.active::after {
    bottom: -1px;
  }
  
  .services-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 480px) {
  .expert-header {
    flex-direction: column;
    text-align: center;
    padding: 20px 15px;
    gap: 15px;
  }
  
  .expert-avatar {
    width: 100px;
    height: 100px;
  }
  
  .expert-info {
    padding: 20px 15px;
  }
  
  .tabs-header {
    grid-template-columns: 1fr;
  }
  
}
</style>