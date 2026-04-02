
package com.example.health;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.boot.jdbc.metadata.DataSourcePoolMetadataProvider;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class SimpleHealthIndicator implements HealthIndicator {

    private final DataSourcePoolMetadataProvider dataSourcePoolMetadataProvider;
    public SimpleHealthIndicator(DataSourcePoolMetadataProvider dataSourcePoolMetadataProvider) {
        this.dataSourcePoolMetadataProvider = dataSourcePoolMetadataProvider;
    }
    // always reports UP
    @Override
    public Health health() {
        String s = dataSourcePoolMetadataProvider.toString();
        Map<String,String> map = new HashMap<String,String>();
        map.put("foo","bar");
        map.put("my","value");
        return new Health.Builder().up().withDetail("simple", map).build();
        //return new Health.Builder().down().withDetail("simple", map).build();
    }

}
