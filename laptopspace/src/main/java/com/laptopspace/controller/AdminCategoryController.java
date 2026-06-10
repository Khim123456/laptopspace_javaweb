package com.laptopspace.controller;

import com.laptopspace.entity.Category;
import com.laptopspace.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/admin/categories")
public class AdminCategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/category/list"; 
    }

    // ==========================================
    // 1. Luồng GET: Hiển thị form thêm mới
    // ==========================================
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // Tạo một đối tượng Category rỗng để hứng dữ liệu từ Form HTML
        model.addAttribute("category", new Category());
        return "admin/category/add";
    }

    // ==========================================
    // 2. Luồng POST: Hứng dữ liệu và lưu vào DB
    // ==========================================
    @PostMapping("/add")
    public String saveCategory(@ModelAttribute("category") Category category) {
        categoryService.saveCategory(category);
        // Lưu xong thì tự động chuyển hướng (redirect) về lại trang danh sách
        return "redirect:/admin/categories";
    }
    
 // ... các luồng thêm mới giữ nguyên ...

    // ==========================================
    // 3. Luồng SỬA (GET): Đổ dữ liệu cũ ra Form
    // ==========================================
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        if (category != null) {
            model.addAttribute("category", category);
            return "admin/category/edit"; // Trỏ tới file edit.html
        }
        return "redirect:/admin/categories";
    }

    // Luồng SỬA (POST): Hứng dữ liệu mới và cập nhật vào DB
    @PostMapping("/edit/{id}")
    public String updateCategory(@PathVariable("id") Long id, @ModelAttribute("category") Category category) {
        // Gắn lại ID để đảm bảo JPA nhận diện đúng bản ghi cần cập nhật
        category.setId(id); 
        categoryService.saveCategory(category);
        return "redirect:/admin/categories";
    }

    // ==========================================
    // 4. Luồng XÓA (GET)
    // ==========================================
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable("id") Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/admin/categories";
    }
}