package com.example.health;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.boot.jdbc.metadata.DataSourcePoolMetadataProvider;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component("info")
public class InfoHealthIndicator implements HealthIndicator {

    public InfoHealthIndicator() {
    }
    // always reports UP
    @Override
    public Health health() {

        Map<String,String> map = new HashMap<String,String>();
        map.put("foo","bar");
        map.put("my","value");
        return new Health.Builder().up()
            .withDetail("nome applicazione", "<applicazione>")
            .withDetail("team di riferimento", "<indirizzo mail>")
            .withDetail("referente applicazione", "<indirizzo mail>")
            .build();
        //return new Health.Builder().down().withDetail("team di riferimento", map).build();
    }

}
