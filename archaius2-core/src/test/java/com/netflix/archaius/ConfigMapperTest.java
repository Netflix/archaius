package com.netflix.archaius;

import com.netflix.archaius.api.annotations.Configuration;
import com.netflix.archaius.config.MapConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConfigMapperTest {

    @Configuration(prefix = "service")
    public static class ServiceSettings {
        private int timeout;
        private String name;

        public ServiceSettings withTimeout(int timeout) {
            this.timeout = timeout;
            return this;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    @Test
    public void mapsBothSetterAndBuilderStyleMethods() throws Exception {
        ServiceSettings settings = new ServiceSettings();

        new ConfigMapper().mapConfig(settings, MapConfig.builder()
                .put("service.timeout", 250)
                .put("service.name", "foo")
                .build());

        assertEquals(250, settings.timeout);
        assertEquals("foo", settings.name);
    }
}
