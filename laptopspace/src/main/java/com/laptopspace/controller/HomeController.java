package com.laptopspace.controller;

import com.laptopspace.entity.Laptop;
import com.laptopspace.service.LaptopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Nhập thư viện Model của Spring UI
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    // Inject tầng Service vào để sử dụng
    @Autowired
    private LaptopService laptopService;

    @GetMapping("/")
    public String home(Model model) {
        // 1. Gọi Service để lấy toàn bộ danh sách Laptop từ Database
        List<Laptop> listLaptops = laptopService.getAllLaptops();
        
        // 2. Đẩy danh sách này vào đối tượng Model với cái tên key là "laptops"
        // Thằng "laptops" này chính là biến mà file HTML sẽ gọi tới để dùng
        model.addAttribute("laptops", listLaptops);
        
        // 3. Trả về view index.html
        return "index"; 
    }
}