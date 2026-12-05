package org.aerobook;

import org.springframework.boot.SpringApplication;

public class TestAerobookApplication {

	public static void main(String[] args) {
		SpringApplication.from(AerobookApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
