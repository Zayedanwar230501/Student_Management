package com.zayed.management.service;

import java.util.List;
import java.util.Map;

import com.zayed.management.dto.StudentDTO;


public interface StudentService {
	public StudentDTO findStudentByID(Long id);

	public StudentDTO createNewStudent(StudentDTO inputStudent);
	
	public List<StudentDTO> listOfAllStudents();
	
	public StudentDTO updateStudentById(StudentDTO studentDTO,Long id);
	
	public boolean deleteStudentById(Long id);
	
	public StudentDTO updateStudentPartially(Long id,Map<String,Object> updates);
}
