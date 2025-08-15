package com.hcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long>{

}
