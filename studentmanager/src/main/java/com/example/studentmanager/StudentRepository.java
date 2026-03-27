package com.example.studentmanager;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository; // <--- ĐÂY LÀ DÒNG CHỮA LỖI NÈ

public interface StudentRepository extends JpaRepository<Student, Integer> {
    
    // Thêm hàm tìm sinh viên có tên chứa từ khóa (không phân biệt chữ hoa/thường)
    List<Student> findByNameContainingIgnoreCase(String keyword);
    
}