package com.cms.backend.service;

import com.cms.backend.model.*;
import com.cms.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {

    @Autowired private CourseRepository courseRepo;
    @Autowired private StudentRepository studentRepo;
    @Autowired private EnrollmentRepository enrollmentRepo;

    public List<Course> getAll() {
        return courseRepo.findAll();
    }

    public Course getById(Long id) {
        return courseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found: " + id));
    }

    public Course save(Course course) {
        return courseRepo.save(course);
    }

    public Course update(Long id, Course updated) {
        Course existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setInstructor(updated.getInstructor());
        existing.setDescription(updated.getDescription());
        existing.setMaxCapacity(updated.getMaxCapacity());
        return courseRepo.save(existing);
    }

    public void delete(Long id) {
        courseRepo.deleteById(id);
    }

    public List<Course> search(String keyword) {
        return courseRepo.findByTitleContainingIgnoreCase(keyword);
    }

    public Enrollment enroll(Long studentId, Long courseId) {
        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (course.isFull())
            throw new RuntimeException("Course is at full capacity");
        if (enrollmentRepo.existsByStudentAndCourse(student, course))
            throw new RuntimeException("Student is already enrolled");

        course.setCurrentEnrollment(course.getCurrentEnrollment() + 1);
        courseRepo.save(course);

        Enrollment e = new Enrollment();
        e.setStudent(student);
        e.setCourse(course);
        return enrollmentRepo.save(e);
    }

    public void dropEnrollment(Long enrollmentId) {
        Enrollment e = enrollmentRepo.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        Course course = e.getCourse();
        course.setCurrentEnrollment(course.getCurrentEnrollment() - 1);
        courseRepo.save(course);
        enrollmentRepo.delete(e);
    }
}