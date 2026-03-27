package com.mytests.spring.src_scanned;

import org.springframework.boot.context.properties.ConfigurationProperties;


@ConfigurationProperties(prefix = "src.app-scanned.props")
public class SrcConfigPropsScannedByApp {

    String prop1;

    public String getProp1() {
        return prop1;
    }
    // gutter icon navigates to both src and test application.properties
    public void setProp1(String prop1) {
        this.prop1 = prop1;
    }
}
