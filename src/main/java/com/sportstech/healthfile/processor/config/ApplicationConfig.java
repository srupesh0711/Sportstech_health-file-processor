package com.sportstech.healthfile.processor.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@ComponentScan(basePackages = { "com.sportstech.config" })
@EnableJpaRepositories(basePackages = { "com.sportstech.healthfile.processor.jpa.repository" })
public class ApplicationConfig {}
