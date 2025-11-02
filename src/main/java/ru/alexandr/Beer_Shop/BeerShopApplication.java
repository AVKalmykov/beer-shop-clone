package ru.alexandr.Beer_Shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import ru.alexandr.Beer_Shop.entity.*;

@SpringBootApplication
public class BeerShopApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(BeerShopApplication.class, args);
/*
		var array =context.getBeanDefinitionNames();
		int count=0;
		for (String name : array) {
			count++;
			System.out.println(count+". "+name);
		}

 */
	}
//TODO docker, github и создать репозиторий дописать все миграции  запушить проект в репу
}
