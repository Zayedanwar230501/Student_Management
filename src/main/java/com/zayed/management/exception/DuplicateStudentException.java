package com.zayed.management.exception;

public class DuplicateStudentException extends RuntimeException {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DuplicateStudentException(String email) {
		super("The Student with " + email + " already exists.");
	}
}
