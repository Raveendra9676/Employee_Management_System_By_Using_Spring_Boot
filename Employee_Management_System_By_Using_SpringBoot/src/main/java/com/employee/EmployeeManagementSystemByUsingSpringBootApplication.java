package com.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
/*@SpringBootApplication is  the combination of @SpringBootConfiguration,@EnableAutoConfiguration,@ComponentScan
 * it is used to run the spring boot project
 * it is used to enable the autoconfiguration
 * it is used to run the spring boot configuration
 * it is used to show the path of component classes
 * 
 * note:-if the @SpringBootApplication is not used manually we need to make use 
 * @SpringBootConfiguration,@EnableAutoConfiguration,@ComponentScan
 * to run the spring boot project,to enable spring auto configuration 
 * */


@SpringBootApplication
//@SpringBootConfiguration
//@EnableAutoConfiguration
//@ComponentScan(basePackages = "com.employee")

public class EmployeeManagementSystemByUsingSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementSystemByUsingSpringBootApplication.class, args);
	}

}
