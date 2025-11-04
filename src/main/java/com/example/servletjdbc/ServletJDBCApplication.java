package com.example.servletjdbc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan(basePackages = "com.example.servletjdbc.controller")
public class ServletJDBCApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServletJDBCApplication.class, args);
    }
}
