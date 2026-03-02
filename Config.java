package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
    @Bean
    public Department department() {
        return new Department("COMPUTER");
    }

    @Bean
    public Employee employee(){
       return new Employee(101, "ABC", department());
    }
}
