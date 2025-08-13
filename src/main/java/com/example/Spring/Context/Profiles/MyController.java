package com.example.Spring.Context.Profiles;

import org.springframework.stereotype.Controller;
/**
 *
 * @author Mauricio
 */

@Controller
public class MyController {
    
    
    public String sayHello(){
        System.out.println("call: sayHello");
        return "Hello World";
    }
    
}
