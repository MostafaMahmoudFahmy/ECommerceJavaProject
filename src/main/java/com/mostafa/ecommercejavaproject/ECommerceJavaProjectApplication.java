package com.mostafa.ecommercejavaproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@ConfigurationPropertiesScan
@SpringBootApplication
public class ECommerceJavaProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(ECommerceJavaProjectApplication.class, args);
    }

}
