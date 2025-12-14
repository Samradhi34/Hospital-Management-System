package com.hms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableAsync             //Turn on @Async - Activates asynchronous method execution
@EnableScheduling        //Enables @Scheduled tasks & Enables cron
@SpringBootApplication
public class HospitalManagementSpringJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalManagementSpringJpaApplication.class, args);
	}
	
//	@Bean
//	public Jackson2ObjectMapperBuilder jacksonBuilder() {
//	    Jackson2ObjectMapperBuilder builder = new Jackson2ObjectMapperBuilder();
//	    builder.simpleDateFormat("yyyy-MM-dd");
//	    return builder;
//	}


}
