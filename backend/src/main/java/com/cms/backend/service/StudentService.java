package com.cms.backend.service;

import com.cms.backend.model.Student;
import com.cms.backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired private StudentRepository studentRepo;

    public List<Student> getAll() {
        return studentRepo.findAll();
    }

    public Student getById(Long id) {
        return studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    public Student save(Student student) {
        if (studentRepo.existsByEmail(student.getEmail()))
            throw new RuntimeException("Email already exists");
        return studentRepo.save(student);
    }

    public Student update(Long id, Student updated) {
        Student existing = getById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        return studentRepo.save(existing);
    }

    public void delete(Long id) {
        studentRepo.deleteById(id);
    }
}