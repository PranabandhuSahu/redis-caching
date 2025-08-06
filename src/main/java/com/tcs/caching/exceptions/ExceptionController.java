package com.tcs.caching.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class ExceptionController {

	@ExceptionHandler(CacheNotFoundException.class)
	public ResponseEntity<String> handleCacheNotfoundException() {
		return new ResponseEntity<>("Cache Not found with given key",HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(CacheAlreadyPresentException.class)
	public ResponseEntity<String> handleCacheAlreadyPresentException(){
		return new ResponseEntity<String>("Cache Already Present with given key",HttpStatus.CONFLICT);
	}
}
