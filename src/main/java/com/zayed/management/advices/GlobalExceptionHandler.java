package com.zayed.management.advices;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.zayed.management.exception.DuplicateStudentException;
import com.zayed.management.exception.InvalidStudentException;
import com.zayed.management.exception.StudentNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ApiError> handleStudentNotFoundException(StudentNotFoundException ex){
		ApiError apiError = ApiError
				.builder()
				.status(HttpStatus.NOT_FOUND)
				.message(ex.getMessage())
				.timestamp(LocalDateTime.now())
				.build();
		
		return new ResponseEntity<>(apiError,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidStudentException.class)
	public ResponseEntity<ApiError> handlesInvalidStudentException(InvalidStudentException ex){
		ApiError apiError = ApiError
				.builder()
				.status(HttpStatus.BAD_REQUEST)
				.message(ex.getMessage())
				.timestamp(LocalDateTime.now())
				.build();
		
		return new ResponseEntity<>(apiError,HttpStatus.BAD_REQUEST);
	}
	
	
	@ExceptionHandler(DuplicateStudentException.class)
	public ResponseEntity<ApiError> handlesDuplicateStudentException(DuplicateStudentException ex){
		ApiError apiError = ApiError
				.builder()
				.status(HttpStatus.CONFLICT)
				.message(ex.getMessage())
				.timestamp(LocalDateTime.now())
				.build();
		
		return new ResponseEntity<>(apiError,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handlesGenericException(Exception ex){
		ApiError apiError = ApiError
				.builder()
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.message("An unexpected error occured")
				.timestamp(LocalDateTime.now())
				.build();
		
		return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidationErrors(MethodArgumentNotValidException ex){
		List<ApiSubError> subErrors = ex.getBindingResult()
										.getFieldErrors()
										.stream()
										.map(fieldError -> 
										new ApiSubError(fieldError.getField(),fieldError.getDefaultMessage()))
										.toList();
		ApiError apiError = ApiError
				.builder()
				.status(HttpStatus.BAD_REQUEST)
				.message("Validation Failed")
				.timestamp(LocalDateTime.now())
				.subErrors(subErrors)
				.build();
		
		return new ResponseEntity<>(apiError,HttpStatus.BAD_REQUEST);
	}
	
}
