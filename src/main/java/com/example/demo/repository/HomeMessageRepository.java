package com.example.demo.repository;

import com.example.demo.model.HomeMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HomeMessageRepository extends JpaRepository<HomeMessage, Long> {//左继承了右边
    //long主键字段的数据类型
    long countByEmail(String email);
}