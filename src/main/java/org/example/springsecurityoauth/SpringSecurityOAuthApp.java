package org.example.springsecurityoauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SpringSecurityOAuthApp {

    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityOAuthApp.class, args);
    }
}
