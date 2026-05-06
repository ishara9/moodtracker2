package com.food.moodtracker.strategy;

import org.springframework.stereotype.Component;

@Component
public class StudentPricingStrategy implements PricingStrategy{
    @Override
    public String getType() {
        return "STUDENT";
    }

    @Override
    public double calculatePrice(double price) {
        return price * 0.9;
    }
}
