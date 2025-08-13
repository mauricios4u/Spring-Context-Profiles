package com.example.Spring.Context.Profiles;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 *
 * @author Mauricio
 */
@Component
@Qualifier("bikeBean")
public class Bike implements Vehicle{

    @Override
    public void start() {
        System.out.println("Bike started");
    }

    @Override
    public void stop() {
        System.out.println("Bike stoped");
    }
    
}
