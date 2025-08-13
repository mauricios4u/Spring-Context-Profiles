package com.example.Spring.Context.Profiles;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 *
 * @author Mauricio
 */

@Configuration
@Profile("dev")
public class ConfigDev {
    
    @Bean
    public BeanDev beanDev(){
        return new BeanDev();
    }
}
