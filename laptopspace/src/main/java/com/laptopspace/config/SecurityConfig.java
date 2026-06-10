package com.laptopspace.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Khai báo công cụ mã hóa mật khẩu (BCrypt)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Cấu hình phân quyền đường dẫn
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // 1. Những đường dẫn ai cũng vào được (Khách vãng lai)
                .requestMatchers("/", "/laptop/**", "/images/**", "/css/**", "/js/**").permitAll()
                
                // 2. Những đường dẫn bắt buộc phải là ADMIN mới được vào
                .requestMatchers("/admin/**").hasRole("ADMIN")
                
                // 3. Các đường dẫn còn lại (nếu có) thì chỉ cần đăng nhập là được (User/Admin đều ok)
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                    .loginPage("/login") // Đường dẫn trỏ tới trang UI của chúng ta
                    .loginProcessingUrl("/login") // Spring Security sẽ tự động hứng data từ form submit vào đây
                    .defaultSuccessUrl("/", true) // Đăng nhập thành công thì đá về trang chủ
                    .failureUrl("/login?error=true") // Đăng nhập sai thì load lại trang kèm tham số báo lỗi
                    .permitAll()
                )
            .logout(logout -> logout
                // Đăng xuất thành công thì đá về trang chủ
                .logoutSuccessUrl("/")
                .permitAll()
            )
            // Tắt CSRF tạm thời để dễ test form (Khi làm thực tế / bảo vệ đồ án có thể bật lại)
            .csrf(csrf -> csrf.disable());

        return http.build();
    }
}