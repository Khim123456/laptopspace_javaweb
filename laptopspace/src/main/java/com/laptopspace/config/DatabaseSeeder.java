package com.laptopspace.config;

import com.laptopspace.entity.User;
import com.laptopspace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Kiểm tra xem database đã có tài khoản admin chưa
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            // Mật khẩu "123456" sẽ được mã hóa BCrypt ngay tại đây trước khi lưu
            admin.setPassword(passwordEncoder.encode("123456")); 
            admin.setFullName("Quản trị viên Hệ thống");
            admin.setEmail("admin@laptopspace.com");
            admin.setPhone("0987654321");
            admin.setAddress("Hà Nội");
            admin.setRole("ROLE_ADMIN"); // Bắt buộc phải có chữ ROLE_ ở trước

            userRepository.save(admin);
            System.out.println("====== TẠO THÀNH CÔNG TÀI KHOẢN ADMIN MẶC ĐỊNH ======");
        }
    }
}