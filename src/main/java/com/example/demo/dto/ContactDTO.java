package com.example.demo.dto;//step3接收数据

import com.fasterxml.jackson.annotation.JsonProperty;

public class ContactDTO {
    // 为了兼容前端不同的字段名，使用JsonProperty注解
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("username")
    private String username;
    
    private String email;
    private String message;
    private String phone;

    public ContactDTO() {
    }

    public ContactDTO(String name, String email, String message, String phone) {
        this.name = name;
        this.email = email;
        this.message = message;
        this.phone = phone;
    }

    // getName方法会优先返回name字段，如果没有则返回username字段的值
    public String getName() {
        if (name != null && !name.isEmpty()) {
            return name;
        }
        return username;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }//转化实体对象
}