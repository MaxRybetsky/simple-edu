package com.example.simpleEdu.controller;

import com.example.simpleEdu.entity.Course;
import com.example.simpleEdu.repo.CoursesRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@Transactional
@RequiredArgsConstructor
@Slf4j
public class CoursesController {
    private final CoursesRepo coursesRepo;

    @PostMapping("/courses")
    public Course create(Course course) {
        log.info("Creating course {}", course);

        return coursesRepo.save(course);
    }

    @PutMapping("/courses")
    public Course update(Course course) {
        log.info("Updating course {}", course);

        coursesRepo.findById(course.getId()).orElseThrow();

        return coursesRepo.save(course);
    }

    @DeleteMapping("/courses/{id}")
    public Course delete(@PathVariable UUID id) {
        log.info("Deleting course with id={}", id);

        Course course = coursesRepo.findById(id).orElseThrow();

        coursesRepo.deleteById(id);

        return course;
    }

    @GetMapping("/courses")
    @Transactional(readOnly = true)
    public List<Course> getAll() {
        log.info("Retrieving all courses");

        return coursesRepo.findAll();
    }

    @GetMapping("/courses/{id}")
    @Transactional(readOnly = true)
    public Course getById(@PathVariable UUID id) {
        log.info("Retrieving course with id={}", id);

        return coursesRepo.findById(id).orElseThrow();
    }
}
