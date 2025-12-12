package com.example.adw;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@MapperScan("com.example.adw.mapper")
@EntityScan(basePackages = {"com.example.adw.dao"})
@EnableJpaRepositories(basePackages = {"com.example.adw.repository"})
public class AdwApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdwApplication.class, args);
	}

}
