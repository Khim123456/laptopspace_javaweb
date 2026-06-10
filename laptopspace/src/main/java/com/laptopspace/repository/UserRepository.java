package com.laptopspace.repository;

import com.laptopspace.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Hàm tìm kiếm người dùng bằng Username (Phục vụ cho luồng xử lý đăng nhập)
    Optional<User> findByUsername(String username);
    
    // Hàm kiểm tra xem email đã có ai đăng ký chưa (Phục vụ cho luồng Đăng ký)
    boolean existsByEmail(String email);
    
    // Hàm kiểm tra xem tên tài khoản đã tồn tại chưa
    boolean existsByUsername(String username);
}