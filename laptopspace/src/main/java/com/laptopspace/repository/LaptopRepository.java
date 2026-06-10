package com.laptopspace.repository;

import com.laptopspace.entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaptopRepository extends JpaRepository<Laptop, Long> {
    // Để trống, Spring sẽ tự động cung cấp các hàm CRUD cơ bản
}