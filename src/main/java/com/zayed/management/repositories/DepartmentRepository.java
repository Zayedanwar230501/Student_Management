package com.zayed.management.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zayed.management.entities.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
