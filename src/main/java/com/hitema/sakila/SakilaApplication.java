package com.hitema.sakila;

import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class SakilaApplication implements CommandLineRunner {
	private static final Logger log  = LoggerFactory.getLogger(SakilaApplication.class);
	private final ServerStartUp serverStartTime = new ServerStartUp();

	public static void main(String[] args) {
		SpringApplication.run(SakilaApplication.class, args);
	}


	@Override
	public void run(String @NonNull ... args) throws Exception {
		log.info("Application Sakila started at : {}", getServerStartTime().getStartUpTime());
		log.info("Check services : http://localhost:9091/sakila");
		log.info("http://localhost:9091/sakila/swagger-ui/index.html");
	}

	@Bean
	public ServerStartUp getServerStartTime(){
		return serverStartTime;
	}
}
