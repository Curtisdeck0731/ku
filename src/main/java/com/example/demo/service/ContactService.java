package com.example.demo.service;

import com.example.demo.model.ContactMessage;
import com.example.demo.model.HomeMessage;
import com.example.demo.model.HrConsultation;
import com.example.demo.repository.ContactMessageRepository;
import com.example.demo.repository.HomeMessageRepository;
import com.example.demo.repository.HrConsultationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {
    
    private final HomeMessageRepository homeMessageRepository;
    private final HrConsultationRepository hrConsultationRepository;
    private final ContactMessageRepository contactMessageRepository;
    
    public ContactService(HomeMessageRepository homeMessageRepository,
                         HrConsultationRepository hrConsultationRepository,
                         ContactMessageRepository contactMessageRepository) {
        this.homeMessageRepository = homeMessageRepository;
        this.hrConsultationRepository = hrConsultationRepository;
        this.contactMessageRepository = contactMessageRepository;
    }
    
    // Home页面留言相关方法
    public HomeMessage saveHomeMessage(HomeMessage message) {
        return homeMessageRepository.save(message);
    }
    
    public long countHomeMessagesByEmail(String email) {
        return homeMessageRepository.countByEmail(email);
    }
    
    // HR咨询相关方法
    public HrConsultation saveHrConsultation(HrConsultation consultation) {
        return hrConsultationRepository.save(consultation);
    }
    
    public long countHrConsultationsByEmail(String email) {
        return hrConsultationRepository.countByEmail(email);
    }
    
    // ContactUs页面留言相关方法
    public ContactMessage saveContactMessage(ContactMessage message) {
        //调用repository的save方法保存留言
        return contactMessageRepository.save(message);
    }
    
    public long countContactMessagesByEmail(String email) {
        return contactMessageRepository.countByEmail(email);
    }
    
    // 获取所有留言（用于管理界面）
    public List<HomeMessage> getAllHomeMessages() {
        return homeMessageRepository.findAll();
    }
    
    public List<HrConsultation> getAllHrConsultations() {
        return hrConsultationRepository.findAll();
    }
    
    public List<ContactMessage> getAllContactMessages() {
        return contactMessageRepository.findAll();
    }
}