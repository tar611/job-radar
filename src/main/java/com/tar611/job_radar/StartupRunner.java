package com.tar611.job_radar;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import org.springframework.web.client.RestClient;

import com.tar611.job_radar.GreenHouseJob;


@Component
public class StartupRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {

        RestClient client = RestClient.create();

        GreenHouseJobResponse response = client.get()

            .uri("https://boards-api.greenhouse.io/v1/boards/stripe/jobs")
            .retrieve()
            .body(GreenHouseJobResponse.class);
        
        System.out.println("Found " + response.jobs().size() + " jobs");

        for (GreenHouseJob job : response.jobs()) {

            //List = key_terms;


            if (job.title().contains("New Grad") || job.title().contains("Junior") || job.title().contains("Associate") || job.title().contains("Entry")) {
                System.out.println(job.title() + "|" + job.first_published().substring(0,10) + "|" + job.location().name() + "|" + job.absolute_url());
            }
        }
    }
}
