package com.zayed.management.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zayed.management.dto.StudentDTO;
import com.zayed.management.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping(path = "/{id}")
	public ResponseEntity<StudentDTO> findByID(@PathVariable Long id) {
		StudentDTO found = studentService.findStudentByID(id);
		if (found == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(found);
	}

	@PostMapping("/create")
	public ResponseEntity<StudentDTO> createNewStudent(@Valid @RequestBody StudentDTO inputStudent) {
		return ResponseEntity.ok(studentService.createNewStudent(inputStudent));
	}

	@GetMapping("/findAll")
	public ResponseEntity<List<StudentDTO>> findAllStudent() {
		return ResponseEntity.ok(studentService.listOfAllStudents());
	}

	@PutMapping(path = "/{id}")
	public ResponseEntity<StudentDTO> updateStudentById(@Valid @RequestBody StudentDTO studentDTO,
			@PathVariable Long id) {
		return ResponseEntity.ok(studentService.updateStudentById(studentDTO, id));
	}

	@DeleteMapping(path = "/{id}")
	public ResponseEntity<Boolean> deleteStudentById(@PathVariable Long id) {
		StudentDTO found = studentService.findStudentByID(id);
		if (found == null)
			return ResponseEntity.notFound().build();

		studentService.deleteStudentById(id);
		return ResponseEntity.ok(true);
	}

	@PatchMapping(path = "/{id}")
	public ResponseEntity<StudentDTO> updateStudentPartially(@PathVariable Long id,
			@RequestBody Map<String, Object> updates) {
		StudentDTO found = studentService.findStudentByID(id);
		if (found == null)
			return ResponseEntity.notFound().build();

		StudentDTO updatedStudent = studentService.updateStudentPartially(id, updates);
		return ResponseEntity.ok(updatedStudent);

	}
}
