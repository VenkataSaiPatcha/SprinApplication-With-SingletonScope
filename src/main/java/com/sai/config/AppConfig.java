package com.sai.config;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "com.sai.sbeans")
public class AppConfig 
{
	public AppConfig()
	{
		System.out.println("AppConfig.AppConfig():: 0 - param constructor");
	}
	
	@Bean(name = "lDate1")
	public LocalDate createLocalDate1()
	{
		return LocalDate.now();
	}
	
	@Bean(name = "lDate2")
	public LocalDate createLocalDate2()
	{
		return LocalDate.now();
	}
	
	@Bean(name = "lTime1")
	@Scope("singleton")
	public LocalTime createLocalTime1()
	{
		return LocalTime.now();
	}
	
	@Bean(name = "lTime2")
	@Primary
	@Scope("singleton")
	public LocalTime createLocalTime2()
	{
		return LocalTime.now();
	}

}
