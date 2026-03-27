package com.mytests.spring.src_scanned;

import org.springframework.boot.context.properties.ConfigurationProperties;

// CP defined in test root, but scanned by the main Application class: no errors
@ConfigurationProperties(prefix = "test.src-scanned.props")
public class TestConfigPropsScannedByApp {

    String p1;

    public String getP1() {
        return p1;
    }

    public void setP1(String p1) {
        this.p1 = p1;
    }
}
