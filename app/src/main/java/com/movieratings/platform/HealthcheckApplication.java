package com.movieratings.platform;

import com.movieratings.platform.services.MovieIngestService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.event.EventListener;
import org.springframework.boot.context.event.ApplicationReadyEvent;


@SpringBootApplication(scanBasePackages = "com.movieratings.platform")
public class HealthcheckApplication {
	private final MovieIngestService movieIngestService;
	private final boolean printDataStats;

	public HealthcheckApplication(
			MovieIngestService movieIngestService,
			@Value("${app.print-data-stats:false}") boolean printDataStats) {
		this.movieIngestService = movieIngestService;
		this.printDataStats = printDataStats;
	}

	public static void main(String[] args) {
		SpringApplication.run(HealthcheckApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady(ApplicationReadyEvent event) {
		if (!printDataStats) {
			return;
		}
		System.out.println("Checking movie dataset statistics...");
		movieIngestService.printDataStats();
		System.out.println("Movie dataset statistics completed.");
	}
}
