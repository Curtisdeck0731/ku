package com.example.demo.repository;

import com.example.demo.model.HrConsultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HrConsultationRepository extends JpaRepository<HrConsultation, Long> {
    long countByEmail(String email);
}