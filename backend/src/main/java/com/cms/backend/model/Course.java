package com.cms.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "courses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Instructor name is required")
    private String instructor;

    @NotBlank(message = "Description is required")
    private String description;

    @Min(value = 1, message = "Capacity must be at least 1")
    private int maxCapacity;

    private int currentEnrollment = 0;

    public boolean isFull() {
        return currentEnrollment >= maxCapacity;
    }
}