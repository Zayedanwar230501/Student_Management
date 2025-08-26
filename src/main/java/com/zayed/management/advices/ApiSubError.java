package com.zayed.management.advices;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ApiSubError {
	private String field;
	private String error;
}
