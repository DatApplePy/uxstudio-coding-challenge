package com.github.datapplepy.contact_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ContactAppApplication {

  public static void main(String[] args) {
		SpringApplication.run(ContactAppApplication.class, args);
	}



}
