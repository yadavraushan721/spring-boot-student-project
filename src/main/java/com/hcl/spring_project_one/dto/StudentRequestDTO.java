package com.hcl.spring_project_one.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentRequestDTO {
	
	@NotBlank(message = "name cannot be empty")
	@Size(min = 2, max = 20, message = "name must be 2-20 character")
	private String name;

	@Min(value = 18, message = "Age must be >= 18")
	private int age;

	// setters and getters

	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

}
