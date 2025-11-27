package com.ksr.busapp.repository;

import com.ksr.busapp.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Admin findByPhoneNumber(String phoneNumber);
    Admin findByEmail(String email);
}
