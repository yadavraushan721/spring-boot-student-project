package com.hcl.spring_project_one.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.spring_project_one.dto.StudentRequestDTO;
import com.hcl.spring_project_one.dto.StudentResponseDTO;
import com.hcl.spring_project_one.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class MyController {
	
	@GetMapping("/hello")
	public String hello() {
		return "hello for HCL Project";
	}
	
	@GetMapping("/hello/{name}")
	public String helloName(@PathVariable String name) {
		return "Hello " +name; 
	}
//	@PostMapping("/student")
//	public String addStudent(@RequestBody Student student) {
//		System.out.println("Student name is : "+student.getName());
//		return "Student saved : "+student.getName();
//	}
	
	@Autowired
	StudentService service;
	
	@PostMapping("/student")
	public ResponseEntity<StudentResponseDTO> addStudent(@Valid @RequestBody StudentRequestDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
	}
	
	@GetMapping("/students")
	public ResponseEntity<List<StudentResponseDTO>> getAllStudents(){
		return  ResponseEntity.ok(service.getAll());
	}
	
	@GetMapping("/student/{id}")
	public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable int id) {
		return ResponseEntity.ok(service.getById(id));
	}
	
	
	
	@DeleteMapping("/student/{id}")
	public ResponseEntity<?> deleteById(@PathVariable int id){
		service.delete(id);
		Map<String,Object> response = new HashMap<>();
		response.put("message", "Deleted Successfully id : "+id);
		response.put("status", 200);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/student/{id}")
	public ResponseEntity<?> updateStudent(@PathVariable int id,@Valid @RequestBody StudentRequestDTO dto){
		StudentResponseDTO updated = service.update(id, dto);
		Map<String,Object> response = new HashMap<>();
		response.put("message", "Updated Successfully");
		response.put("data",updated);
		return ResponseEntity.ok(response);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// WITHOUT DTO
/*
	@PostMapping("/student")
	public Student addStudent(@Valid @RequestBody Student student) {
		return service.saveStudent(student);
	}
	
//	@GetMapping("/students")
//	public List<Student> getAllStudents(){
//		return service.getAllStudents();
//	}
	
	@GetMapping("/student/{id}")
	public Student getStudentById(@PathVariable int id) {
		return service.getStudentById(id);
	}
//	@GetMapping("/student/{id}")
//	public ResponseEntity<?> getStudentById(@PathVariable int id) {
//		Student student = service.getStudentById(id);
//		if(student != null)
//			return ResponseEntity.ok(student);
//		
//		return ResponseEntity.ok("Given id is Not found "+id);
//	}
	
	@PutMapping("/student/{id}")
	public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
		return service.updateStudent(id, student);
	}

	@DeleteMapping("/student/{id}")
	public String deleteStudnetById(@PathVariable int id) {
		return service.deleteStudentById(id);
	}
	
//	//exact name
//	@GetMapping("/student/name/{name}")
//	public List<Student> getStudentByName(@PathVariable String name){
//		return service.findByName(name);
//	}
	
*/
	/**
	 * Optional Parameter
	 * @RequestBody : JSON to Object
	 * @PathVariable : extract value from URL
	 * @RequestParam : read query parameter
	 * 
	 * 
	 * Fetches students based on the provided name.
	 * 
	 * If the 'name' parameter is present and not empty,
	 * it returns the list of students matching that name.
	 * Otherwise, it returns all students from the database.
	 * 
	 * @param name the name of the student (optional query parameter)
	 * @return list of students filtered by name or all students if name is not provided
	 */
/*
	@GetMapping("/students")
	public List<Student> getStudentByName(@RequestParam(required=false) String name){
		if(name !=null && !name.trim().isEmpty())
			return service.findByName(name.toLowerCase());
		return service.getAllStudents();
	}
	
	@GetMapping("/students/search")
	public List<Student> searchLikeName(@RequestParam(required=false) String name){
		return service.searchByName(name);
	}
	
	@GetMapping("/students/age/{age}")
	public List<Student> findByAge(@PathVariable int age){
	    return service.findByAge(age);
	}
*/
	
}
