package com.sonda.mastercard.api.apiposandroidsuite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
//@ComponentScan(basePackages = {"com.sonda.mastercard.api.apiposandroidsuite.controller"})
public class ApiposandroidsuiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiposandroidsuiteApplication.class, args);
    }

}
