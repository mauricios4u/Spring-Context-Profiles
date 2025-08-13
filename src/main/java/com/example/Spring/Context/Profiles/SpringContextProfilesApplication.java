package com.example.Spring.Context.Profiles;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringContextProfilesApplication {

	public static void main(String[] args) {
            ApplicationContext ctx = SpringApplication.run(SpringContextProfilesApplication.class, args);
            
            VehicleComponent component = (VehicleComponent) ctx.getBean("vehicleComponent");
            component.service();
            
            
	}

}
