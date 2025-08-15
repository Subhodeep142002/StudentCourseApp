package com.hcl.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.dto.CourseDTO;
import com.hcl.entity.Course;
import com.hcl.entity.Student;
import com.hcl.mapper.CourseMapper;
import com.hcl.repository.CourseRepository;
import com.hcl.repository.StudentRepository;

@Service
public class CourseService {
	
	@Autowired
	private StudentRepository studentRepo;
	
	@Autowired
	private CourseRepository courseRepo;
	
	public CourseDTO createCourse(CourseDTO dto) {
		Student student = studentRepo.findById(dto.getStudentId()).orElseThrow();
		Course course = CourseMapper.toEntity(dto, student);
		return CourseMapper.toDTO(courseRepo.save(course));
	}
	
	public List<CourseDTO> getAllCourses(){
		return courseRepo.findAll()
				.stream()
				.map(CourseMapper::toDTO)
				.collect(Collectors.toList());
	}
	
	public CourseDTO findCourseById(Long id) {
		Course course = courseRepo.findById(id).orElseThrow(()-> new RuntimeException("Course Not Found with Id: "+ id));
		return CourseMapper.toDTO(course);
	}
	
	public CourseDTO updateCourse(Long id, CourseDTO dto) {
		Course existing = courseRepo.findById(id).orElseThrow(()-> new RuntimeException("Course Not Found with Id: "+ id));
		Student student = studentRepo.findById(dto.getStudentId()).orElseThrow();
		existing.setCourseName(dto.getCourseName());
		existing.setDescription(dto.getDescription());
		existing.setStudent(student);
		return CourseMapper.toDTO(courseRepo.save(existing));
	}
	
	public void deleteCourse(Long id) {
		Course isPresent = courseRepo.findById(id).orElseThrow(()-> new RuntimeException("Course Not Found with Id: "+ id));
		courseRepo.deleteById(isPresent.getCourseId());
	}

}
