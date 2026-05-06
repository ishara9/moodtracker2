package com.food.moodtracker.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RedisCacheService {

    private final RedisTemplate<String, Object> redisTemplate;

    public void addItem(String key, Object object) {
        redisTemplate.opsForList().rightPush(key, object);
    }

    public void addItems(String key, List<Object> objects) {
        redisTemplate.delete(key);
        redisTemplate.opsForList().rightPushAll(key, objects);
    }

    public List<Object> getItems(String key){
        return redisTemplate.opsForList().range(key, 0, -1);
    }

    public void saveItem(String clientId){
        redisTemplate.opsForValue().set("clientId:"+clientId,"1", Duration.ofMinutes(5));
    }

    public boolean isItemExist(String clientId){
        return Boolean.TRUE.equals(redisTemplate.hasKey("clientId:"+clientId)); //avoid nullable boolean
    }

    public Long getRemainingTtl(String key) {
        return redisTemplate.getExpire("clientId:"+key);
    }

}
