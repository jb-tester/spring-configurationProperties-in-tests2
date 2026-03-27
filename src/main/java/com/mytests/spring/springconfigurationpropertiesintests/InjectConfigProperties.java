package com.mytests.spring.springconfigurationpropertiesintests;

import com.mytests.spring.src_scanned.SrcConfigPropsScannedByApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class InjectConfigProperties {
    // the only CP available for auto-injecting are the ones defined in src root
    // and enabled/scenned by main Application class - this is correct
    @Autowired
    private SrcRecordConfigPropEnabledByApp srcRecordConfigPropEnabledByApp;
    @Autowired
    private SrcConfigPropsScannedByApp srcConfigPropsScannedByApp;
    @Autowired
    private SpringConfigurationPropertiesInTestsApplication.SrcInnerRecordConfigPropEnabledByApp srcInnerRecordConfigPropEnabledByApp;


    // CP defined in src root, but enabled by test class only should be not available - ok
    // @Autowired
    // SrcConfigPropsEnabledByTestConfig srcConfigProps;

    public void displayProps() {
        System.out.println("====== Config Props: =====");
        System.out.println("SrcRecordConfigPropEnabledByApp: " + srcRecordConfigPropEnabledByApp.p1());
        System.out.println("SrcConfigPropsScannedByApp: " + srcConfigPropsScannedByApp.getProp1());
        System.out.println("SrcInnerRecordConfigPropEnabledByApp: " + srcInnerRecordConfigPropEnabledByApp.p1());
        System.out.println("===================");
    }

    ;
}
