package com.tar611.job_radar;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class StartupRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {

        System.out.println("hello from job radar");
    }
}
