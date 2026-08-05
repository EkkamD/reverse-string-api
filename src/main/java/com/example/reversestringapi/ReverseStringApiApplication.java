package com.example.reversestringapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Reverse String API.
 *
 * Spring Boot auto-configures the embedded Tomcat server and Spring MVC
 * dispatcher, removing the boilerplate XML/Java config that plain Spring MVC
 * would otherwise require (web.xml, DispatcherServlet registration, component
 * scanning setup, etc.).
 */
@SpringBootApplication
public class ReverseStringApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReverseStringApiApplication.class, args);
    }
}
