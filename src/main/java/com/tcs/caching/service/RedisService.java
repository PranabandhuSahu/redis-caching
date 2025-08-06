package com.tcs.caching.service;

import java.util.*;

public interface RedisService {
	Object getCache(String key);
	boolean saveCache(Map<String,Object> jsonData);
	boolean updateCache(String key,Map<String,Object> jsonData);
	boolean deleteCache(String key);
	boolean isKeyPresent(String key);
}
