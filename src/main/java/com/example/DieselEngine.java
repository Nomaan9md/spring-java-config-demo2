package com.example;

import com.example.Engine;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("dieselEngine")
@Primary
public class DieselEngine extends Engine {

    public DieselEngine(
            @Value("${diesel.engineType}") String engineType,
            @Value("${diesel.enginePower}") String enginePower) {

        super(engineType, enginePower);
    }
}