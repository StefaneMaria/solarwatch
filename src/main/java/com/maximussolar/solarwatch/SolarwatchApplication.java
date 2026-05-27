package com.maximussolar.solarwatch;

import me.paulschwarz.springdotenv.spring.DotenvApplicationInitializer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SolarwatchApplication {

	public static void main(String[] args) {
		SpringApplication application = new SpringApplication(SolarwatchApplication.class);

		application.addInitializers(new DotenvApplicationInitializer());

		application.run(args);
	}

}
