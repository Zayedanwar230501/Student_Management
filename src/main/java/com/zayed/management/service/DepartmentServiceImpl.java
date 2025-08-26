package com.zayed.management.service;

import org.modelmapper.ModelMapper;

import com.zayed.management.dto.DepartmentDTO;
import com.zayed.management.entities.Department;
import com.zayed.management.exception.DepartmentNotFoundException;
import com.zayed.management.repositories.DepartmentRepository;

public class DepartmentServiceImpl implements DepartmentService {

	private final DepartmentRepository departmentRepository;
	private final ModelMapper modelMapper;

	public DepartmentServiceImpl(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
		super();
		this.departmentRepository = departmentRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	public DepartmentDTO getDepartmentById(Long id) {
		Department searched = departmentRepository.findById(id).orElseThrow(() -> new DepartmentNotFoundException(id));
		return modelMapper.map(searched, DepartmentDTO.class);
	}

}
