package com.food.moodtracker.strategy;

public interface PricingStrategy {
    String getType();
    double calculatePrice(double price);
}
