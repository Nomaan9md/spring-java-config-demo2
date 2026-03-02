package com.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("petrolEngine")   // explicit bean name
public class PetrolEngine extends Engine {

    public PetrolEngine(
            @Value("${petrol.engineType}") String engineType,
            @Value("${petrol.enginePower}") String enginePower) {

        super(engineType, enginePower);
    }
}