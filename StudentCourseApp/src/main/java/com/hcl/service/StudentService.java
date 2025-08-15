package com.hcl.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.dto.StudentDTO;
import com.hcl.entity.Student;
import com.hcl.mapper.StudentMapper;
import com.hcl.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepo;
	
	public StudentDTO create(StudentDTO dto) {
		Student student = StudentMapper.toEntity(dto);
		return StudentMapper.toDTO(studentRepo.save(student));
	}
	
	public List<StudentDTO> getAllStudents(){
		return studentRepo.findAll()
				.stream()
				.map(StudentMapper::toDTO)
				.collect(Collectors.toList());
	}
	
	public StudentDTO findById(Long id) {
		Student searchedStudent = studentRepo.findById(id)
				.orElseThrow(()-> new RuntimeException("Student Not Found with id: " + id));
		return StudentMapper.toDTO(searchedStudent);
	}
	
	public StudentDTO updateStudent(Long id, StudentDTO studentdto) {
		Student existing = studentRepo.findById(id)
				.orElseThrow(()-> new RuntimeException("Student Not Found with id: "+ id));
		existing.setName(studentdto.getName());
		existing.setEmail(studentdto.getEmail());
		return StudentMapper.toDTO(existing);
	}
	
	public void deleteStudent(Long id) {
		Student isPresent = studentRepo.findById(id).orElseThrow(()->new RuntimeException("Student Not Found with id: "+ id));
		studentRepo.deleteById(isPresent.getId());
	}

}
