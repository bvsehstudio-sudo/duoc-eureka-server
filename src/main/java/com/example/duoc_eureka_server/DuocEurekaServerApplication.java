package com.example.duoc_eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@EnableEurekaServer
@SpringBootApplication
public class DuocEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DuocEurekaServerApplication.class, args);
	}

}
