package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "home_messages")
public class HomeMessage {
    
    @Id//注解是预定义的
    @GeneratedValue(strategy = GenerationType.IDENTITY)//自增长，identity是jpa的默认策略
    private Long id;//定义的主键名"id"，类型为Long
    
    @Column(name = "username", nullable = false)//Java代码里面的这个属性name在数据库里面叫做username，
    // 根据有没有双引号来区分是不是在数据库里面的，一般习惯实体类写在左边
    private String username;
    
    @Column(nullable = false)
    private String email;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    public HomeMessage() {
    }
    
    public HomeMessage(String username, String email, String message) {
        this.username = username;
        this.email = email;
        this.message = message;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}