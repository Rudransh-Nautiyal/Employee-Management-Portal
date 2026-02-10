package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages="com.demo")
public class Application
{
	static final Logger logger=Logger.getLogger(Application.class.getName());
	public static void main(String args[])
	{
		Logger.info("Application Running");
		SpringApplication.run(Application.class, args);
	}
}
