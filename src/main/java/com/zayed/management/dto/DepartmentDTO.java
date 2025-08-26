package com.zayed.management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {
	private Long id;
	@NotBlank(message = "Name field cannot be empty")
	@Size(min = 2, max = 30, message = "Name should be between 2 and 30 characters")
	private String name;
	@NotBlank(message = "Description field cannot be empty")
	@Size(min = 2, max = 15, message = "Description should be between 2 and 30 characters")
	private String description;
}
