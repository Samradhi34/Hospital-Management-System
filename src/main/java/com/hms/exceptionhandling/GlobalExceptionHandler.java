package com.hms.exceptionhandling;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.persistence.EntityNotFoundException;

@ControllerAdvice // global handler for all controllers.
public class GlobalExceptionHandler {

	// Handle Entity Not Found - 404 
	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleEntityNotFoundException(EntityNotFoundException e) {
		Map<String, Object> error = new HashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("message", e.getMessage());
		error.put("status", HttpStatus.NOT_FOUND.value());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	// Handle Illegal Arguments - 400
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(IllegalArgumentException ex) {
		Map<String, Object> error = new HashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("message", ex.getMessage());
		error.put("status", HttpStatus.BAD_REQUEST.value());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	// Handle Validation Errors - from @Valid
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
		
//		Create an empty map to collect errors.
		Map<String, Object> errors = new HashMap<>();
		
		e.getBindingResult()  //Spring’s object that keeps all validation results (what failed, what messages, which fields)
		 .getFieldErrors()  //list of FieldError objects — each FieldError represents a validation problem for one field.
		 .forEach(
				 error -> 
				 //Put into the errors map a key (field name) and value (message)
				       errors.put(
				    		   error.getField(),         //This gives the name of the field that failed validation
				               error.getDefaultMessage()
		                )
	     );
		
		Map<String, Object> response = new HashMap<>();
		response.put("timestamp", LocalDateTime.now());
		response.put("status", HttpStatus.BAD_REQUEST.value());
		response.put("errors", errors);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		
	}
	
	
	// Handle Generic Exceptions - fallback for all other exceptions (500 Internal Server Error)
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleAllException(Exception e) {
		Map<String, Object> error = new HashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("message", e.getMessage());
		error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}

}

		


