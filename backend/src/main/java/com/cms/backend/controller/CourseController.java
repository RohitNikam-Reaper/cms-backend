package com.cms.backend.controller;

import com.cms.backend.model.*;
import com.cms.backend.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired private CourseService courseService;

    @GetMapping
    public List<Course> getAll(@RequestParam(required = false) String search) {
        if (search != null && !search.isBlank())
            return courseService.search(search);
        return courseService.getAll();
    }

    @GetMapping("/{id}")
    public Course getOne(@PathVariable Long id) {
        return courseService.getById(id);
    }

    @PostMapping
    public Course create(@Valid @RequestBody Course course) {
        return courseService.save(course);
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @Valid @RequestBody Course course) {
        return courseService.update(id, course);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/enroll")
    public Enrollment enroll(@RequestParam Long studentId, @RequestParam Long courseId) {
        return courseService.enroll(studentId, courseId);
    }

    @DeleteMapping("/enrollment/{id}")
    public ResponseEntity<Void> drop(@PathVariable Long id) {
        courseService.dropEnrollment(id);
        return ResponseEntity.noContent().build();
    }
}