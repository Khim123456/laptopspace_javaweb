package com.laptopspace.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.laptopspace.entity.Laptop;
import com.laptopspace.service.CategoryService;
import com.laptopspace.service.LaptopService;

@Controller
@RequestMapping("/admin/laptops")
public class AdminLaptopController {

    @Autowired
    private LaptopService laptopService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String listLaptops(Model model) {
        model.addAttribute("laptops", laptopService.getAllLaptops());
        return "admin/laptop/list"; 
    }

    // ==========================================
    // 1. Luồng GET: Mở form thêm mới Laptop
    // ==========================================
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // Tạo đối tượng Laptop rỗng để hứng dữ liệu
        model.addAttribute("laptop", new Laptop());
        
        // CỰC KỲ QUAN TRỌNG: Lấy toàn bộ danh mục từ DB đẩy sang giao diện
        // để Thymeleaf có thể vẽ ra thẻ <select> cho Admin chọn
        model.addAttribute("categories", categoryService.getAllCategories());
        
        return "admin/laptop/add";
    }

    // ==========================================
    // 2. Luồng POST: Lưu Laptop vào DB
    // ==========================================
 // ==========================================
    // Luồng POST: Hứng dữ liệu, Lưu Ảnh và lưu DB
    // ==========================================
 // ==========================================
    // Luồng POST: Hứng dữ liệu, Xử lý ưu tiên ảnh, Lưu DB
    // ==========================================
    @PostMapping("/add")
    public String saveLaptop(@ModelAttribute("laptop") Laptop laptop,
                             @org.springframework.web.bind.annotation.RequestParam("imageFile") org.springframework.web.multipart.MultipartFile multipartFile,
                             @org.springframework.web.bind.annotation.RequestParam("imageUrlText") String imageUrlText) throws java.io.IOException {
        
        // 1. Khởi tạo đường dẫn ảnh (mặc định là cái đã có trong object nếu có)
        String finalImageUrl = laptop.getImageUrl(); 

        // 2. Logic ưu tiên: Kiểm tra tệp tải lên trước
        if (!multipartFile.isEmpty()) {
            // -- LOGIC CÁCH 1: TẢI ẢNH TỪ MÁY TÍNH --
            String fileName = org.springframework.util.StringUtils.cleanPath(multipartFile.getOriginalFilename());
            
            // Đặt tên ảnh final để lưu xuống DB (dẫn tới static/images)
            finalImageUrl = "/images/" + fileName; 

            // Logic Lưu file ảnh vật lý vào static/images
            String uploadDir = "src/main/resources/static/images/";
            java.nio.file.Path uploadPath = java.nio.file.Paths.get(uploadDir);

            if (!java.nio.file.Files.exists(uploadPath)) {
                java.nio.file.Files.createDirectories(uploadPath);
            }

            try (java.io.InputStream inputStream = multipartFile.getInputStream()) {
                java.nio.file.Path filePath = uploadPath.resolve(fileName);
                java.nio.file.Files.copy(inputStream, filePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            } catch (java.io.IOException ioe) {
                throw new java.io.IOException("Không thể lưu ảnh: " + fileName, ioe);
            }
        } else if (imageUrlText != null && !imageUrlText.trim().isEmpty()) {
            // -- LOGIC CÁCH 2: SỬ DỤNG LINK URL --
            // Nếu không có tệp, sử dụng URL được nhập
            finalImageUrl = imageUrlText.trim(); 
        }

        // Gán lại đường dẫn ảnh final vào đối tượng laptop
        laptop.setImageUrl(finalImageUrl);

        // -- LOGIC XỬ LÝ TEXT MỚI: BỔ SUNG Cổng kết nối và Đặc điểm nổi bật --
        // (JPA sẽ tự động map ports và keyFeatures nhờ name="ports" và name="keyFeatures" trong form)

        // Lưu thông tin laptop hoàn chỉnh vào Database
        laptopService.saveLaptop(laptop);
        
        return "redirect:/admin/laptops";
    }
    
 // ==========================================
    // 3. Luồng SỬA (GET): Đổ dữ liệu cũ ra Form
    // ==========================================
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Laptop laptop = laptopService.getLaptopById(id);
        if (laptop != null) {
            model.addAttribute("laptop", laptop);
            // Vẫn phải kéo danh sách danh mục lên để đổ vào Dropdown
            model.addAttribute("categories", categoryService.getAllCategories()); 
            return "admin/laptop/edit"; 
        }
        return "redirect:/admin/laptops";
    }

    // Luồng SỬA (POST): Hứng dữ liệu mới và cập nhật vào DB
    @PostMapping("/edit/{id}")
    public String updateLaptop(@PathVariable("id") Long id, @ModelAttribute("laptop") Laptop laptop) {
        laptop.setId(id); // Gắn ID để JPA hiểu là lệnh UPDATE
        laptopService.saveLaptop(laptop);
        return "redirect:/admin/laptops";
    }

    // ==========================================
    // 4. Luồng XÓA (GET)
    // ==========================================
    @GetMapping("/delete/{id}")
    public String deleteLaptop(@PathVariable("id") Long id) {
        laptopService.deleteLaptop(id);
        return "redirect:/admin/laptops";
    }
}