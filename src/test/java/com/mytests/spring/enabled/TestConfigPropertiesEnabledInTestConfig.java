package com.mytests.spring.enabled;

import org.springframework.boot.context.properties.ConfigurationProperties;

// enabled by TestConfiguration class; no error
@ConfigurationProperties("test.test-enabled.props")
public class TestConfigPropertiesEnabledInTestConfig {
   String p1;

    public String getP1() {
        return p1;
    }

    // gutter is ok
    public void setP1(String p1) {
        this.p1 = p1;
    }
}