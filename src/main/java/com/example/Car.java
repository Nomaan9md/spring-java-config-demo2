package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Car {
    private  String color;
    private  String model;


    private Engine engine;

    public Car(@Value("${car.color}") String color, @Value("${car.model}") String model, Engine engine) {
        this.color = color;
        this.model = model;
        this.engine = engine;
    }

    public void printCar() {
        System.out.println("Color: " + color);
        System.out.println("Model: " + model);
        engine.printEngine();
    }


    public void drive() {
        engine.start();
        System.out.println("Car is Driving 🚗");
    }
}