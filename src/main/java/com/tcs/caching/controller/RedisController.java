package com.tcs.caching.controller;

import java.util.Map;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.caching.exceptions.CacheAlreadyPresentException;
import com.tcs.caching.exceptions.CacheNotFoundException;
import com.tcs.caching.service.RedisService;

import jakarta.annotation.PostConstruct;

@RestController
@Tag(name = "Redis API", description = "caching endpoints")
public class RedisController {
	@Autowired
	private RedisService redisService;
	public RedisController(RedisService redisService) {
		this.redisService = redisService;
	}
	@PostMapping("/Platform_Caching/")
	private ResponseEntity<String> saveCache(@RequestBody Map<String,Object> json)
	{
		boolean res = redisService.saveCache(json);
		if(res) {
			return new ResponseEntity<String>("Cache Added Successfully",HttpStatus.CREATED);
		}
		else {
		 throw new CacheAlreadyPresentException();	
		}
	}
	@GetMapping("/Platform_Caching/{key}")
	@Operation(summary = "Get a get cache", description = "Returns messages")
	private ResponseEntity<Object> getCache(@PathVariable String key){
		if(!redisService.isKeyPresent(key)) {
			throw new CacheNotFoundException();
		}
		Object data = redisService.getCache(key);
		return new ResponseEntity<Object>(data,HttpStatus.OK);
	}
	@PutMapping("/Platform_Caching/{key}")
	@Operation(summary = "Get a greeting message", description = "Returns a simple greeting")
	private ResponseEntity<String> updateCache(@PathVariable String key,@RequestBody Map<String,Object> data){
		boolean res = redisService.updateCache(key, data);
		if(res) {
			return new ResponseEntity<String>("Cache Updated successfully",HttpStatus.OK);
		}
		else {
			throw new CacheNotFoundException();
		}
	}
	@DeleteMapping("/Platform_Caching/{key}")
	private ResponseEntity<String> deleteCache(@PathVariable String key){
		boolean res = redisService.deleteCache(key);
		if(res) {
			return new ResponseEntity<String>("Cache Deleted Successfully",HttpStatus.OK);
		}
		else {
			throw new CacheNotFoundException();
		}
	}
}
