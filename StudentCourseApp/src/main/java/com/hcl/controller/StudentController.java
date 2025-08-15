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

import com.hcl.dto.StudentDTO;
import com.hcl.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {
	
	@Autowired
	private StudentService studService; 
	
	@PostMapping("/addStudent")
	public ResponseEntity<StudentDTO> create(@RequestBody StudentDTO dto) {
		StudentDTO savedStudentdto = studService.create(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedStudentdto);
	}
	
	@GetMapping("/allStudents")
	public ResponseEntity<List<StudentDTO>> getAllStudents(){
		return new ResponseEntity<List<StudentDTO>>(
				studService.getAllStudents(), HttpStatus.OK);
	}
	
	@GetMapping("/student/{id}")
	public ResponseEntity<StudentDTO> findById(@PathVariable Long id) {
		return new ResponseEntity<StudentDTO>(
				studService.findById(id), HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id, @RequestBody StudentDTO dto){
		return ResponseEntity.ok(studService.updateStudent(id, dto));
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
		studService.deleteStudent(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
}
