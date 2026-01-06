package com.example.simpleEdu.repo;

import com.example.simpleEdu.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CoursesRepo extends JpaRepository<Course, UUID> {
}
