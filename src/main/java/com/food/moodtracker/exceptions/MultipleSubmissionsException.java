package com.food.moodtracker.exceptions;

public class MultipleSubmissionsException extends RuntimeException {
    public MultipleSubmissionsException(String message) {
        super(message);
    }
}
