package com.food.moodtracker.observers;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public record Subscriber(String name) implements Observer {

    @Override
    public void update(String message) {
        log.warn("Subscriber listening: "+ message);
    }
}
