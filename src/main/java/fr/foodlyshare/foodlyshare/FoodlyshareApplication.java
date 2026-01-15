package fr.foodlyshare.foodlyshare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableJpaRepositories
public class FoodlyshareApplication {

	public static void main(String[] args) {
		SpringApplication.run(FoodlyshareApplication.class, args);
	}

}
