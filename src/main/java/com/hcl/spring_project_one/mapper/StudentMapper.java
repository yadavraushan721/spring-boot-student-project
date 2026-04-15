package com.hcl.spring_project_one.mapper;

import com.hcl.spring_project_one.dto.StudentRequestDTO;
import com.hcl.spring_project_one.dto.StudentResponseDTO;
import com.hcl.spring_project_one.model.Student;

public class StudentMapper {//Mapper class is used to coverts DTO objects to Entity and Entity to DTO
	// DTO -> Entity
	public static Student toEntity(StudentRequestDTO dto) {
		Student s = new Student();
		s.setName(dto.getName());
		s.setAge(dto.getAge());
		return s;
	}

	// Entity -> DTO
	public static StudentResponseDTO toDTO(Student s) {
		StudentResponseDTO dto = new StudentResponseDTO();
		dto.setId(s.getId());
		dto.setName(s.getName());
		dto.setAge(s.getAge());
		return dto;
	}
}
