package com.zayed.management.service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import com.zayed.management.dto.StudentDTO;
import com.zayed.management.entities.Address;
import com.zayed.management.entities.Department;
import com.zayed.management.entities.Student;
import com.zayed.management.exception.DepartmentNotFoundException;
import com.zayed.management.exception.DuplicateStudentException;
import com.zayed.management.exception.StudentNotFoundException;
import com.zayed.management.repositories.DepartmentRepository;
import com.zayed.management.repositories.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;
	private final DepartmentRepository departmentRepository;
	private final ModelMapper modelMapper;

	public StudentServiceImpl(StudentRepository studentRepository, DepartmentRepository departmentRepository,
			ModelMapper modelMapper) {
		super();
		this.studentRepository = studentRepository;
		this.departmentRepository = departmentRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	public StudentDTO findStudentByID(Long id) {
		Student found = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
		return modelMapper.map(found, StudentDTO.class);
	}

	@Override
	public StudentDTO createNewStudent(StudentDTO inputStudent) {
		if (studentRepository.findByEmail(inputStudent.getEmail()).isPresent()) {
			throw new DuplicateStudentException(inputStudent.getEmail());
		}
		Address address = modelMapper.map(inputStudent.getAddress(), Address.class);
		
		Department department = departmentRepository.findById(inputStudent.getDepartmentId())
				.orElseThrow(() -> new DepartmentNotFoundException(inputStudent.getDepartmentId()));
		
		Student tobeCreated = modelMapper.map(inputStudent, Student.class);
		
		tobeCreated.setAddress(address);
		tobeCreated.setDepartment(department);
		Student savedStudent = studentRepository.save(tobeCreated);
		return modelMapper.map(savedStudent, StudentDTO.class);
	}

	@Override
	public List<StudentDTO> listOfAllStudents() {
		List<Student> allStudents = studentRepository.findAll();
		return allStudents.stream().map(student -> modelMapper.map(student, StudentDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public StudentDTO updateStudentById(StudentDTO studentDTO, Long id) {
		Student existingStudent = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));

		Optional<Student> studentWithSameEmail = studentRepository.findByEmail(studentDTO.getEmail());

		if (studentWithSameEmail.isPresent() && !studentWithSameEmail.get().getId().equals(id)) {
			throw new DuplicateStudentException(studentDTO.getEmail());
		}

		Student toBeUpdated = modelMapper.map(studentDTO, Student.class);
		toBeUpdated.setId(id);
		Student updatedStudent = studentRepository.save(toBeUpdated);
		return modelMapper.map(updatedStudent, StudentDTO.class);
	}

	@Override
	public boolean deleteStudentById(Long id) {
		boolean exists = studentRepository.existsById(id);
		if (!exists)
			throw new StudentNotFoundException(id);
		studentRepository.deleteById(id);
		return true;
	}

	@Override
	public StudentDTO updateStudentPartially(Long id, Map<String, Object> updates) {
		boolean exists = studentRepository.existsById(id);
		if (!exists)
			throw new StudentNotFoundException(id);
		Student studentEntity = studentRepository.findById(id).get();
		updates.forEach((field, value) -> {
			Field fieldToBeUpdated = ReflectionUtils.findRequiredField(Student.class, field);
			fieldToBeUpdated.setAccessible(true);
			ReflectionUtils.setField(fieldToBeUpdated, studentEntity, value);
		});
		return modelMapper.map(studentRepository.save(studentEntity), StudentDTO.class);
	}

}
