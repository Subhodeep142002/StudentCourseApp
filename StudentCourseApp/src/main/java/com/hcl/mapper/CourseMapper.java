package com.hcl.mapper;

import com.hcl.dto.CourseDTO;
import com.hcl.entity.Course;
import com.hcl.entity.Student;

public class CourseMapper {
	
	public static CourseDTO toDTO(Course course) {
		return CourseDTO.builder()
				.courseId(course.getCourseId())
				.courseName(course.getCourseName())
				.description(course.getDescription())
				.studentId(course.getStudent().getId())
				.build();
	}
	
	public static Course toEntity(CourseDTO courseDTO, Student student) {
		return Course.builder()
				.courseId(courseDTO.getCourseId())
				.courseName(courseDTO.getCourseName())
				.description(courseDTO.getDescription())
				.student(student)
				.build();
	}

}
