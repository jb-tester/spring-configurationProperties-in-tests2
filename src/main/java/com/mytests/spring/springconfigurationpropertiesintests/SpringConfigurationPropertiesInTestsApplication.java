package com.mytests.spring.springconfigurationpropertiesintests;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties({SrcRecordConfigPropEnabledByApp.class, SpringConfigurationPropertiesInTestsApplication.SrcInnerRecordConfigPropEnabledByApp.class})
@ConfigurationPropertiesScan("com.mytests.spring.src_scanned")
public class SpringConfigurationPropertiesInTestsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringConfigurationPropertiesInTestsApplication.class, args);
    }
     @Bean
         public CommandLineRunner commandLineRunner(InjectConfigProperties injectConfigProperties) {
             return args -> {
                 injectConfigProperties.displayProps();
             };
         }

    // bean gutter icon is shown - ok:
    @ConfigurationProperties(prefix = "src.app-enabled.inner.props")
    record SrcInnerRecordConfigPropEnabledByApp(String p1) {
        // no gutter icon that navigates to application.properties - bug
    }

}
