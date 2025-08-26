package com.zayed.management.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StudentEmailValidator implements ConstraintValidator<StudentEmailValidation, String> {

	@Override
	public boolean isValid(String email, ConstraintValidatorContext context) {

		return email != null && email.endsWith("@hcltech.com");
	}

}
