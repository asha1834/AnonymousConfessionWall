package com.confessionwall;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

import com.confessionwall.security.JwtFilter;


@SpringBootApplication
public class ConfessionWallApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfessionWallApplication.class, args);
	}
	


}
