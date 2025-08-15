package com.hcl.mapper;

import com.hcl.dto.StudentDTO;
import com.hcl.entity.Student;

public class StudentMapper {
	public static StudentDTO toDTO(Student student) {
		return StudentDTO.builder()
				.id(student.getId())
				.name(student.getName())
				.email(student.getEmail())
				.build();
	}
	
	public static Student toEntity(StudentDTO studentDTO) {
		return Student.builder()
				.id(studentDTO.getId())
				.name(studentDTO.getName())
				.email(studentDTO.getEmail())
				.build();
	}

}
