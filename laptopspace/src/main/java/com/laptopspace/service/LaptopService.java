package com.laptopspace.service;

import com.laptopspace.entity.Laptop;
import com.laptopspace.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LaptopService {

    @Autowired
    private LaptopRepository laptopRepository;

    // Lấy danh sách
    public List<Laptop> getAllLaptops() {
        return laptopRepository.findAll();
    }

    // Lấy 1 laptop theo ID
    public Laptop getLaptopById(Long id) {
        return laptopRepository.findById(id).orElse(null);
    }

    // Thêm mới hoặc Cập nhật
    public void saveLaptop(Laptop laptop) {
        laptopRepository.save(laptop);
    }

    // Xóa
    public void deleteLaptop(Long id) {
        laptopRepository.deleteById(id);
    }
}