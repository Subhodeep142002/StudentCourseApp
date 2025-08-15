package com.hcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.dto.CourseDTO;
import com.hcl.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
	
	@Autowired
	private CourseService courseService;
	
	@PostMapping("/addCourse")
	public ResponseEntity<CourseDTO> createCourse(@RequestBody CourseDTO dto){
		return ResponseEntity.status(HttpStatus.CREATED).
				body(courseService.createCourse(dto));
	}
	
	@GetMapping("/allCourses")
	public ResponseEntity<List<CourseDTO>> getAllCourses(){
		return new ResponseEntity<List<CourseDTO>>(
				courseService.getAllCourses(),HttpStatus.OK);
	}
	
	@GetMapping("/course/{id}")
	public ResponseEntity<CourseDTO> findByCourseId(@PathVariable Long id){
		return new ResponseEntity<CourseDTO>(courseService.findCourseById(id), HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<CourseDTO> updateCourse(@PathVariable Long id, @RequestBody CourseDTO dto){
		return new ResponseEntity<CourseDTO>(courseService.updateCourse(id, dto), HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteCourse")
	public ResponseEntity<Void> deleteCourse(Long id){
		courseService.deleteCourse(id);
		return ResponseEntity.noContent().build();
	}
}
