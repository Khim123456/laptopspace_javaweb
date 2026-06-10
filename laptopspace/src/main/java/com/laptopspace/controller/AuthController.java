package com.laptopspace.controller;

import com.laptopspace.entity.User;
import com.laptopspace.repository.UserRepository;
import com.laptopspace.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    // 1. Mở trang Đăng nhập
    @GetMapping("/login")
    public String login() {
        return "login"; // Trỏ tới file templates/login.html
    }

    // 2. Mở trang Đăng ký
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register"; // Trỏ tới file templates/register.html
    }

    // 3. Xử lý form Đăng ký
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user, Model model) {
        // Kiểm tra xem tên đăng nhập hoặc email đã tồn tại chưa
        if (userRepository.existsByUsername(user.getUsername())) {
            model.addAttribute("error", "Tên đăng nhập đã tồn tại!");
            return "register";
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "Email đã được sử dụng!");
            return "register";
        }

        // Lưu tài khoản mới
        userService.registerUser(user);
        
        // Đăng ký xong chuyển hướng về trang đăng nhập kèm thông báo
        return "redirect:/login?registered=true";
    }
}