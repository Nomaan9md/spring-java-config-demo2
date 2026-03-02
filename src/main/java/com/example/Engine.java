package com.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


public class Engine {
    private String engineType;
    private String enginePower;

    public Engine(String engineType,  String enginePower) {
        this.engineType = engineType;
        this.enginePower = enginePower;
    }
    public void printEngine() {
        System.out.println("engineType: " + engineType);
        System.out.println("enginePower: " + enginePower);
    }

    public void start() {
        System.out.println("Engine Started 🚀");
    }
}