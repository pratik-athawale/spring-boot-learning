package com.example.springbootplay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootPlayApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext container = SpringApplication.run(SpringBootPlayApplication.class, args);

//		--------
		Alien a1 = container.getBean(Alien.class);
//		Alien a2 = container.getBean(Alien.class);	// bean wont be created 2nd time

		a1.show();

//		--------
		Alien a3 = new Alien();		// this works
//		a3.show();					// but this doesn't
//		-------

	}

}
