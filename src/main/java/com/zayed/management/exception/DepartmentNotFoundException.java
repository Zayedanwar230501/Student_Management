package com.zayed.management.exception;

public class DepartmentNotFoundException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DepartmentNotFoundException(Long id) {
		super("Department with ID " + id + "not found.");
	}
}
