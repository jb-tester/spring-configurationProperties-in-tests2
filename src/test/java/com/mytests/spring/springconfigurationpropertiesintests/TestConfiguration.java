package com.mytests.spring.springconfigurationpropertiesintests;

import com.mytests.spring.enabled.TestConfigPropertiesEnabledInTestConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


@Configuration
@ConfigurationPropertiesScan("com.mytests.spring.scanned")
@EnableConfigurationProperties({TestConfigPropertiesEnabledInTestConfig.class,
        SrcConfigPropsEnabledByTestConfig.class,
        TestConfiguration.InnerConfigProps.class})
public class TestConfiguration {

    @ConfigurationProperties("test.test-enabled.inner.props")
    record InnerConfigProps(String p1) {
        // no gutter for configuration property set in the test application.properties
        // same as in the src classes
    }

    @Component
    static
    class InnerComponent {
    }

}
