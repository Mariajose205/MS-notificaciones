package com.fitlife.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.fitlife.notification")
public class NotificationManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationManagementApplication.class, args);
    }
}
