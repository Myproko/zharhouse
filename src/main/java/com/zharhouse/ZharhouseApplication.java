package com.zharhouse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ZharhouseApplication {

	public static void main(String[] args) {

		SpringApplication.run(ZharhouseApplication.class, args);

		CollectiblesManager manager = new CollectiblesManager();

		manager.loadFromCSV("collection_Russian.csv");

		System.out.println("Данные загружены:");

		manager.getAllCollectibles().forEach(System.out::println);

		String stats = YearEstimate.statistics(manager.getAllCollectibles());

		System.out.println(stats);
	}
}