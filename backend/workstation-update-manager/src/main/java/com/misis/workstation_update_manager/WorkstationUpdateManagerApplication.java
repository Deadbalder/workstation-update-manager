package com.misis.workstation_update_manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WorkstationUpdateManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkstationUpdateManagerApplication.class, args);
	}

}
