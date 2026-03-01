package com.job.jobapp.company;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalEx {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> validate(MethodArgumentNotValidException ex){
		
		Map<String,String> map = new HashMap<>();
		List<FieldError> list = ex.getBindingResult().getFieldErrors();
		for(FieldError error: list) {
			map.put(error.getField(), error.getDefaultMessage());
		}
		
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
	}
	
	@ExceptionHandler(CompnayNotFoundException.class)
	public ResponseEntity<Map<String,String>> companyValidate(CompnayNotFoundException ex){
		Map<String , String > map = new HashMap<>();
		map.put("Exception", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
	}
}
