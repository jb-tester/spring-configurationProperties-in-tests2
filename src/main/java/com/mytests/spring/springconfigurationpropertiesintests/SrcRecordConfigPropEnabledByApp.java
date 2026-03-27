package com.mytests.spring.springconfigurationpropertiesintests;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "src.app-enabled.props")
public record SrcRecordConfigPropEnabledByApp(String p1) {
    // gutter icon navigates to both src and test application.properties
}
