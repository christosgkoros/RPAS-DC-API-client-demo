package org.cgoro.rpas.dc.demo.simulation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SimulationApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimulationApplication.class, args);
	}
	//pending WS
	//TODO: /sensors/imagery (multipart)
	//TODO: /reports/shipemmisions (multipart)
	//TODO: /reports/annotations (bad request)
	//Pending general
	//TODO: get sync via telemetry data and not measurements
	//TODO: split integration routes from ingestion routes to different modules
	//TODO: unit testing
}

