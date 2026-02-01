package com.example.demo;

import org.springframework.stereotype.Component;
@Component("divider")
public class divider implements Operation {

    @Override
    public double getResult(double a, double b) {
        return a / b;
    }
}