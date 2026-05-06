package com.food.moodtracker.strategy;

import org.springframework.stereotype.Component;

@Component
public class MembersPricingStrategy implements PricingStrategy{
    @Override
    public String getType() {
        return "MEMBER";
    }

    @Override
    public double calculatePrice(double price) {
        return price*0.8;
    }
}
