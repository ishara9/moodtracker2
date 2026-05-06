package com.food.moodtracker.controller;

import com.food.moodtracker.observers.Channel;
import com.food.moodtracker.observers.Subscriber;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/channels")
@RequiredArgsConstructor
public class ChannelController {


    private final Channel channel;

    @PostMapping("/subscribe")
    public ResponseEntity<String> subscribeChannel(@RequestParam String subscriber){
        channel.addObserver(new Subscriber(subscriber));
        return ResponseEntity.status(HttpStatus.CREATED).body("Subscriber \""+ subscriber+"\" has been added");
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@RequestParam String publish){
        channel.notifyAllObservers(publish);
        return ResponseEntity.status(HttpStatus.CREATED).body("Subscriber \""+ publish+"\" has been notified");
    }

}
