package com.sit.advice;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	@ExceptionHandler
	public Map<String, String> handleCustomeExceptions(NoSuchElementException exception)
	{
		Map<String, String> error = new HashMap<>();
		error.put("Error", exception.getMessage());
		return error;
	}

}
