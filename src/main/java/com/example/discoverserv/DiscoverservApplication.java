package com.example.discoverserv;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;


@SpringBootApplication
@EnableEurekaServer
public class DiscoverservApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiscoverservApplication.class, args);
	}

}
