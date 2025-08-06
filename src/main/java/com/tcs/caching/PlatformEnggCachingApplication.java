package com.tcs.caching;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan
@SpringBootApplication
public class PlatformEnggCachingApplication {

	public static void main(String[] args) {
		SpringApplication.run(PlatformEnggCachingApplication.class, args);
	}

}
