package com.hcl.spring_project_one.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
//	  @ExceptionHandler(StudentNotFoundException.class)  // 🔥 IMPORTANT
//	  public ResponseEntity<String> handleNotFound(StudentNotFoundException ex) {
//		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
//	}
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleNotFound(StudentNotFoundException ex) {

	    Map<String, Object> map = new HashMap<>();
	    map.put("message", ex.getMessage());
	    map.put("status", HttpStatus.NOT_FOUND.value());
	    return new ResponseEntity<>(map, HttpStatus.NOT_FOUND);
	}
	
    
}
