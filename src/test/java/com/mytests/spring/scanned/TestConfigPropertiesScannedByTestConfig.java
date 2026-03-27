package com.mytests.spring.scanned;

import org.springframework.boot.context.properties.ConfigurationProperties;

// scanned by TestConfiguration class; no errors, but no bean gutter icon. The class is not recognized as test bean
@ConfigurationProperties(prefix = "test.test-scanned.props")
public class TestConfigPropertiesScannedByTestConfig {
    String p1;
    public String getP1() {
        return p1;
    }
    // gutter is ok
    public void setP1(String p1) {
        this.p1 = p1;
    }

}
