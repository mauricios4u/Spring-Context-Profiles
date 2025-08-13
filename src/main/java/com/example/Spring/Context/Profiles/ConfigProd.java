package com.example.Spring.Context.Profiles;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 *
 * @author Mauricio
 */

@Configuration
@Profile("prod")
public class ConfigProd {
    
    @Bean
    public BeanProd beanDev(){
        return new BeanProd();
    }
}
