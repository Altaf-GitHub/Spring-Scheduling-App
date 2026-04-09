package com.erdinfotech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringSchedulingAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSchedulingAppApplication.class, args);
	}

}
