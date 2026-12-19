package com.redis.redis_product_service.controller;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/redis")
public class RedisOperationsController {

    private final StringRedisTemplate redisTemplate;

    public RedisOperationsController(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @PostMapping("/string")
    public String setValue(
            @RequestParam String key,
            @RequestParam String value) {

        redisTemplate.opsForValue().set(key, value);

        return "Value stored successfully";
    }

    @GetMapping("/string/{key}")
    public String getValue(@PathVariable String key) {

        String value = redisTemplate.opsForValue().get(key);

        return value != null ? value : "Key not found";
    }

    @DeleteMapping("/string/{key}")
    public String deleteValue(@PathVariable String key) {

        Boolean deleted = redisTemplate.delete(key);

        return Boolean.TRUE.equals(deleted)
                ? "Key deleted successfully"
                : "Key not found";
    }
}
