package com.zayed.management.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target(ElementType.FIELD)
@Constraint(validatedBy = {StudentEmailValidator.class})
@Retention(RetentionPolicy.RUNTIME)
public @interface StudentEmailValidation {
	String message() default "Email type must be @hcltech.com";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
