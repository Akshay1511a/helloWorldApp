package com.user.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(ResourceNotFound.class)
	public ResponseEntity<Map<String, Object>> notFoundHandler(ResourceNotFound ex){
		Map<String, Object> map=new HashMap<>();
		map.put("message", ex.getMessage());
		map.put("success", false);
		map.put("status", HttpStatus.NOT_FOUND);
		return ResponseEntity.ok(map);
		
	}
	@ExceptionHandler(EmptyException.class)
	public ResponseEntity<Map<String, Object>> EmptyHandler(EmptyException ex){
		Map<String, Object> map=new HashMap<>();
		map.put("message", "field is empty. Please check!!");
		map.put("success", false);
		map.put("status", HttpStatus.NO_CONTENT);
		return ResponseEntity.ok(map);
		
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> globalHandler(Exception ex){
		Map<String, Object> map=new HashMap<>();
		map.put("message", ex.getMessage());
		map.put("success", false);
		map.put("status", HttpStatus.NOT_ACCEPTABLE);
		return ResponseEntity.ok(map);
		
	}
}
