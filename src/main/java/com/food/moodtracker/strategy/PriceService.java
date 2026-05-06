package com.food.moodtracker.strategy;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PriceService {

    Map<String, PricingStrategy> strategyMap;

    public PriceService(List<PricingStrategy> pricingStrategies) {

        strategyMap = pricingStrategies.stream()
                .collect(Collectors.toMap(
                        PricingStrategy::getType,
                        pricingStrategy -> pricingStrategy
                ));
    }

    public double calculatePrice(String type, double price) {
        return strategyMap.get(type).calculatePrice(price);
    }
}
