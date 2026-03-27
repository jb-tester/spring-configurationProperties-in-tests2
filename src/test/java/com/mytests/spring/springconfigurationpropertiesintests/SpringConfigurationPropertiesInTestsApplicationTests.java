package com.mytests.spring.springconfigurationpropertiesintests;

import com.mytests.spring.enabled.TestConfigPropertiesEnabledInTestConfig;
import com.mytests.spring.scanned.TestConfigPropertiesScannedByTestConfig;
import com.mytests.spring.src_scanned.SrcConfigPropsScannedByApp;
import com.mytests.spring.src_scanned.TestConfigPropsScannedByApp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.stereotype.Component;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(TestConfiguration.class)
class SpringConfigurationPropertiesInTestsApplicationTests {

    @Autowired // false autowiring error
    TestConfigPropertiesScannedByTestConfig testConfigPropertiesScannedByTestConfig;
    @Autowired   // ok
    SrcConfigPropsEnabledByTestConfig srcConfigPropsEnabledByTestConfig;
    @Autowired // ok
    TestConfigPropertiesEnabledInTestConfig testConfigPropertiesEnabledInTestConfig;
    @Autowired   // ok
    private TestConfigPropsScannedByApp testConfigPropsScannedByApp;
    @Autowired // ok
    private TestConfiguration.InnerConfigProps innerConfigProps;
    @Autowired   // ok
    private SrcConfigPropsScannedByApp srcConfigPropsScannedByApp;
    @Autowired   // ok
    private SrcRecordConfigPropEnabledByApp srcRecordConfigPropEnabledByApp;
    @Autowired   // ok
    private SpringConfigurationPropertiesInTestsApplication.SrcInnerRecordConfigPropEnabledByApp srcInnerRecordConfigPropEnabledByApp;


    @Autowired // ok
    TestConfiguration.InnerComponent innerComponent;
    @Autowired // ok
    OuterComponent outerComponent;

    @Test
    void testTestConfigPropsScannedByTest() {
        assertNotNull(testConfigPropertiesScannedByTestConfig);
        assertEquals("from test class scanned by test", testConfigPropertiesScannedByTestConfig.getP1());
    }
    @Test
    void testSrcConfigPropsEnabledByTest() {
        assertNotNull(srcConfigPropsEnabledByTestConfig);
        assertEquals("from src class enabled by test", srcConfigPropsEnabledByTestConfig.getP1());
    }
    @Test
    void testTestConfigPropsEnabledByTest() {
        assertNotNull(testConfigPropertiesEnabledInTestConfig);
        assertEquals("from test class enabled in test", testConfigPropertiesEnabledInTestConfig.getP1());
    }
    @Test
    void testInnerTestConfigPropsEnabledByTest() {
        assertNotNull(innerConfigProps);
        assertEquals("from inner test class enabled in test", innerConfigProps.p1());
    }
    @Test
    void testSrcRecordConfigPropsEnabledByTest() {
        assertNotNull(srcRecordConfigPropEnabledByApp);
        assertEquals("from src class enabled by app", srcRecordConfigPropEnabledByApp.p1());
    }
    @Test
    void  testSrcConfigPropsScannedByApp() {
        assertNotNull(srcConfigPropsScannedByApp);
        assertEquals("from src class scanned by app", srcConfigPropsScannedByApp.getProp1());
    }
    @Test
    void testTestConfigPropsScannedByApp() {
        assertNotNull(testConfigPropsScannedByApp);
        assertEquals("from test class scanned by app",  testConfigPropsScannedByApp.getP1());
    }

    @Test
    void testInnerTestConfigPropsScannedByApp() {
        assertNotNull(srcInnerRecordConfigPropEnabledByApp);
        assertEquals("from inner src class enabled by app", srcInnerRecordConfigPropEnabledByApp.p1());
    }
    @Test
    void testInnerComponent() {
        assertNotNull(innerComponent);
    }
    @Test
    void testOuterComponent() {
        assertNotNull(outerComponent);
    }



}
