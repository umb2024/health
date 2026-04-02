package com.example.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component("custom")
public class Simple2HealthIndicator implements HealthIndicator {

    // always reports UP
    @Override
    public Health health() {

        Map<String,String> map = new HashMap<String,String>();
        map.put("foo","bar");
        map.put("my","value");
//        return new Health.Builder().down().withDetails(map).build();
//        return new Health.Builder().up().withDetail("simple2", map).build();
//        return new Health.Builder().down().withDetail("simple", map).build();
        return Health.down().withDetail("redis", map).build();
    }

}