package com.job.jobapp.exception;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AllExceptions {

	@ExceptionHandler(JobNotFoundException.class)
	public ResponseEntity<Map<String, String>> jobNotFoundException(JobNotFoundException ex){
		
		Map<String , String> map = new HashMap<>();
		map.put("Exception", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> methodArgumentNotValidException(MethodArgumentNotValidException ex){
		
		Map<String , String> map = new HashMap<>();
		 ex.getBindingResult()
         .getFieldErrors()
         .forEach(error ->
             map.put(error.getField(), error.getDefaultMessage())
         );
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
	}
}
