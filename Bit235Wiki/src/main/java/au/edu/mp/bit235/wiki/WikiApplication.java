/*
 * Student Name : XUELIJIE
 * Student ID   : 1580892
 * Subject      : BIT235
 * Assessment   : Assessment 2 - Part A - Wiki Administrator Login
 * File         : WikiApplication.java - Spring Boot entry point
 */
package au.edu.mp.bit235.wiki;                      // package declaration: this class lives in the root package of the app

import org.springframework.boot.SpringApplication;   // SpringApplication bootstraps the embedded Tomcat server
import org.springframework.boot.autoconfigure.SpringBootApplication; // turns on auto-configuration + component scanning

/**
 * Entry point of the Wiki application.
 *
 * @SpringBootApplication is a shortcut for three annotations:
 *   @Configuration      - this class may declare extra Spring beans,
 *   @EnableAutoConfiguration - Spring Boot configures Tomcat, Thymeleaf, etc. for us,
 *   @ComponentScan      - everything under au.edu.mp.bit235.wiki is scanned, which is why
 *                         the @Controller / @Service / @Repository classes in the
 *                         sub-packages are found without any extra XML configuration.
 */
@SpringBootApplication
public class WikiApplication {

    /**
     * Main method - the JVM starts here when the jar (or "mvn spring-boot:run") is launched.
     *
     * @param args command line arguments (not used in this assessment)
     */
    public static void main(String[] args) {
        // Start the Spring container and the embedded Tomcat server on port 8080 (see application.properties)
        SpringApplication.run(WikiApplication.class, args);
    }
}
