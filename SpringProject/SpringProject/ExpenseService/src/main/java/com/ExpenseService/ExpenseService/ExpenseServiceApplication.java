package com.ExpenseService.ExpenseService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExpenseServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExpenseServiceApplication.class, args);
	}
        
        @Bean
        public RestTemplate resttemplate(){
           return new RestTemplate();
        }

}
