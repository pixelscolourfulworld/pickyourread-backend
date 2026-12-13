package de.htw_berlin.pickyourread;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PickyourreadApplication {

	public static void main(String[] args) {
		
		System.out.println(System.getenv("db_url"));
		System.out.println(System.getenv("db_user"));
		System.out.println(System.getenv("db_password"));

		SpringApplication.run(PickyourreadApplication.class, args);
	}

}
