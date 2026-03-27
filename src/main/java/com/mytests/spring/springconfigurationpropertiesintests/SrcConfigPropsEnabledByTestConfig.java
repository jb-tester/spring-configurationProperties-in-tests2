package com.mytests.spring.springconfigurationpropertiesintests;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.convert.DataSizeUnit;
import org.springframework.util.unit.DataSize;
import org.springframework.util.unit.DataUnit;

// not detected as bean: in the application context, thos bean doesn't exist.
// it is only available in the test context
@ConfigurationProperties(prefix = "src.test-enabled.props")
public class SrcConfigPropsEnabledByTestConfig {

    String p1;
    @DataSizeUnit(DataUnit.MEGABYTES)
    private DataSize size = DataSize.ofMegabytes (2);

    public String getP1() {
        return p1;
    }

    // gutter navigates to both src and test application.properties;
    // actually, can't be set in src application.properties, if test application.properties exists
    public void setP1(String p1) {
        this.p1 = p1;
    }

    public DataSize getSize() {
        return size;
    }

    public void setSize(DataSize size) {
        this.size = size;
    }
}
