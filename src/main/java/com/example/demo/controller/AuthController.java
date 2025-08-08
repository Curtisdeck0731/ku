package com.example.demo.controller;

import com.example.demo.dto.ContactDTO;
import com.example.demo.dto.HrConsultationDTO;
import com.example.demo.dto.ResponseResult;
import com.example.demo.model.ContactMessage;
import com.example.demo.model.HomeMessage;
import com.example.demo.model.HrConsultation;
import com.example.demo.service.ContactService;
import org.springframework.web.bind.annotation.*;

import java.util.List;//引入List接口

@RestController
@RequestMapping("/api")//自动生成api，这里api的门牌号就是api三个字母真抽象
@CrossOrigin("*")//跨域请求
public class AuthController {
    
    private final ContactService contactService;
    
    public AuthController(ContactService contactService) {
        this.contactService = contactService;
    }
    
    // 为Home.vue添加新的API端点
    @PostMapping("/home")
    public ResponseResult contactFromHome(@RequestBody ContactDTO contactDTO) {
        // 验证必填字段
        if (contactDTO.getName() == null || contactDTO.getName().isEmpty()) {
            return new ResponseResult(false, "用户名不能为空");
        }
        
        if (contactDTO.getMessage() == null || contactDTO.getMessage().isEmpty()) {
            return new ResponseResult(false, "留言不能为空");
        }
        
        // 检查同一邮箱发送次数是否超过5次
        if (contactDTO.getEmail() != null && !contactDTO.getEmail().isEmpty()) {
            long count = contactService.countHomeMessagesByEmail(contactDTO.getEmail());
            if (count >= 5) {
                return new ResponseResult(false, "您的邮箱发送次数不能超过5次");//同一邮箱发送次数不能超过5次
            }
        }
        
        // 保存到数据库
        HomeMessage message = new HomeMessage(contactDTO.getName(), contactDTO.getEmail(), contactDTO.getMessage());
        contactService.saveHomeMessage(message);
        
        // 返回成功消息
        return new ResponseResult(true, "感谢您的留言，我们会尽快回复您！");
    }
    
    // 为ContactUs.vue添加API端点
    @PostMapping("/contact")
    public ResponseResult contactFromContactUs(@RequestBody ContactDTO contactDTO) {
        // 验证必填字段
        if (contactDTO.getName() == null || contactDTO.getName().isEmpty()) {
            return new ResponseResult(false, "姓名不能为空");
        }
        
        if (contactDTO.getMessage() == null || contactDTO.getMessage().isEmpty()) {
            return new ResponseResult(false, "留言不能为空");
        }
        
        // 检查同一邮箱发送次数是否超过5次
        if (contactDTO.getEmail() != null && !contactDTO.getEmail().isEmpty()) {
            long count = contactService.countContactMessagesByEmail(contactDTO.getEmail());
            if (count >= 5) {
                return new ResponseResult(false, "您的邮箱发送次数不能超过5次");
            }
        }
        
        // 保存到数据库
        ContactMessage message = new ContactMessage(
            contactDTO.getName(), 
            contactDTO.getPhone(), 
            contactDTO.getEmail(), 
            contactDTO.getMessage()
        );
        contactService.saveContactMessage(message);
        
        // 返回成功消息
        return new ResponseResult(true, "感谢您的留言，我们会尽快回复您！");
    }
    
    // 为Hr.vue添加API端点
    @PostMapping("/hr")
    public ResponseResult contactFromHr(@RequestBody HrConsultationDTO consultationDTO) {
        // 验证必填字段
        if (consultationDTO.getCompanyName() == null || consultationDTO.getCompanyName().isEmpty()) {
            return new ResponseResult(false, "公司名称不能为空");
        }
        
        if (consultationDTO.getUsername() == null || consultationDTO.getUsername().isEmpty()) {
            return new ResponseResult(false, "联系人不能为空");
        }
        
        if (consultationDTO.getPhone() == null || consultationDTO.getPhone().isEmpty()) {
            return new ResponseResult(false, "联系电话不能为空");
        }
        
        if (consultationDTO.getServiceType() == null || consultationDTO.getServiceType().isEmpty()) {
            return new ResponseResult(false, "服务类型不能为空");
        }
        
        // 检查同一邮箱发送次数是否超过5次
        if (consultationDTO.getEmail() != null && !consultationDTO.getEmail().isEmpty()) {
            long count = contactService.countHrConsultationsByEmail(consultationDTO.getEmail());
            if (count >= 5) {
                return new ResponseResult(false, "您的邮箱发送次数不能超过5次");
            }
        }
        
        // 保存到数据库
        HrConsultation consultation = new HrConsultation(
            consultationDTO.getCompanyName(),
            consultationDTO.getUsername(),
            consultationDTO.getPhone(),
            consultationDTO.getEmail(),
            consultationDTO.getRequirements(),
            consultationDTO.getServiceType()
        );
        contactService.saveHrConsultation(consultation);
        
        // 返回成功消息
        return new ResponseResult(true, "感谢您的咨询预约，我们的顾问将在24小时内与您联系！");
    }
    
    // 获取所有留言（用于管理界面）
    @GetMapping("/messages/home")
    public List<HomeMessage> getAllHomeMessages() {
        return contactService.getAllHomeMessages();
    }
    
    @GetMapping("/messages/contact")
    public List<ContactMessage> getAllContactMessages() {
        return contactService.getAllContactMessages();
    }
    
    @GetMapping("/messages/hr")
    public List<HrConsultation> getAllHrConsultations() {
        return contactService.getAllHrConsultations();
    }
}