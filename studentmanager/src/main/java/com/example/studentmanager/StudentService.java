package com.example.studentmanager;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository; // <--- Biến này phải khớp tên với chữ ở dưới

    // Hàm lấy danh sách sinh viên (Của hôm qua)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Hàm tìm 1 sinh viên theo ID (Bạn vừa thêm)
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }
    // Hàm tìm kiếm: Có từ khóa thì tìm, không có thì lấy tất cả
    public List<Student> searchStudents(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return studentRepository.findByNameContainingIgnoreCase(keyword);
        }
        return studentRepository.findAll(); // Nếu ô tìm kiếm trống thì hiện tất cả
    }
    // Hàm lưu sinh viên mới vào Database
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }
    // Hàm xóa sinh viên theo ID
    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }
}