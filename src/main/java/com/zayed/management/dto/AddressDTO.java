package com.zayed.management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressDTO {
	@NotBlank(message = "Street name is required")
	private String street;
	@NotBlank(message = "City name is required")
	private String city;
	@NotBlank(message = "State name is required")
	private String state;
	@NotBlank(message = "Zipcode name is required")
	@Size(min = 6, max = 6)
	private String zipcode;
}
