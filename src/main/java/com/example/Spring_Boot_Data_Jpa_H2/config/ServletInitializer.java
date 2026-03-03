package com.example.Spring_Boot_Data_Jpa_H2.config;

import com.example.Spring_Boot_Data_Jpa_H2.SpringBootDataJpaH2Application;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(SpringBootDataJpaH2Application.class);
	}

}
