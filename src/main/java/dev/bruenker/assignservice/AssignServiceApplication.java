package dev.bruenker.assignservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AssignServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AssignServiceApplication.class, args);
    }

}
