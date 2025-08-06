package com.tcs.caching.service;

import java.sql.Time;
import java.time.Duration;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisServiceImpl implements RedisService {
	
	@Autowired
	private RedisTemplate redisTemplate;
	@Value("${caching.expiry.time}")
	private int expiryDuration;
	public RedisServiceImpl(RedisTemplate redisTemplate) {
		this.redisTemplate = redisTemplate;
	}

	@Override
	public Object getCache(String key) {
		// TODO Auto-generated method stub
		return redisTemplate.opsForValue().get(key);
	}

	@Override
	public boolean saveCache(Map<String, Object> jsonData) {
		// TODO Auto-generated method stub
		String key = jsonData.get("key").toString();
		if(isKeyPresent(key)) {
			return false;
		}
		else {
			redisTemplate.opsForValue().set(key,jsonData.get("data"));
			redisTemplate.expire(key,Duration.ofMinutes(expiryDuration));
			return true;
		}
	}

	@Override
	public boolean updateCache(String key, Map<String, Object> jsonData) {
		// TODO Auto-generated method stub
		if(!isKeyPresent(key)){
			return false;
		}
		else {
			redisTemplate.opsForValue().set(key, jsonData.get("data"));
			redisTemplate.expire(key,Duration.ofMinutes(expiryDuration));
			return true;
		}
	}

	@Override
	public boolean deleteCache(String key) {
		// TODO Auto-generated method stub
		if(!isKeyPresent(key)){
			return false;
		}
		redisTemplate.delete(key);
		return true;
	}

	@Override
	public boolean isKeyPresent(String key) {
		// TODO Auto-generated method stub
		return redisTemplate.hasKey(key);
	}

}
