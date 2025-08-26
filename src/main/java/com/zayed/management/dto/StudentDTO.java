package com.zayed.management.dto;

import java.time.LocalDate;

import com.zayed.management.annotations.StudentEmailValidation;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
	private Long id;
	@NotBlank(message = "First name is required")
	@Size(min = 2, max = 30, message = "First name should be between 2 and 30 characters")
	private String firstName;
	@NotBlank(message = "Last name is required")
	@Size(min = 2, max = 30, message = "Last name should be between 2 and 30 characters")
	private String lastName;
	@DecimalMax(value = "100", inclusive = true, message = "Marks cannot exceed 100")
	@DecimalMin(value = "0.0", inclusive = true, message = "Marks must be greater than 0")
	private double marks;
	@Max(value = 100, message = "Age cannot exceed 100")
	@Min(value = 0, message = "Age must be greater than 0")
	private int age;
	@Email(message = "Email must be a valid email")
	@NotBlank(message = "Email is required")
	@StudentEmailValidation
	private String email;
	@NotNull(message = "Date of joining is required")
	@PastOrPresent(message = "Date of joining cannot be in future")
	private LocalDate dateOfJoining;

	private AddressDTO address;
	private Long departmentId;
	private String departmentName;
}
