package com.spring;


//Create sample class which uses Annotation based wiring.
/*package com.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    @Autowired
    private Engine engine;

    public void drive() {
        engine.start();
        System.out.println("Car is moving...");
    }
}*/


//Practice JSR annotations.



import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;

import org.springframework.stereotype.Component;

@Component
public class Car {

    @Resource
    private Engine engine;

    @PostConstruct
    public void init() {
        System.out.println("Car Bean Initialized");
    }

    public void drive() {
        engine.start();
        System.out.println("Car is moving...");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Car Bean Destroyed");
    }
}