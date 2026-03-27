# @ConfigurationProperties classes in the test roots: using configuration class imported by test class


1. the classes annotated with `@ConfigurationProperties` are not recognized as test context beans 
if they are enabled by test configuration class via `@ConfigurationPropertiesScan` annotation.
Enabling via `@EnableConfigurationProperties` works.
However, the configuration properties defined by these classes are resolved


See the class `com.mytests.spring.scanned.TestConfigPropertiesScannedByTestConfig`:
- it has no bean gutter icon
- injecting it into the test class `com.mytests.spring.springconfigurationpropertiesintests.SpringConfigurationPropertiesInTestsApplicationTests`
 is shown as error.

https://youtrack.jetbrains.com/issue/IDEA-377240

2. Inner `@ConfigurationProperties` record doesn't have gutter for assigned properties
      (see `com.mytests.spring.springconfigurationpropertiesintests.SpringConfigurationPropertiesInTestsApplication` class)
   https://youtrack.jetbrains.com/issue/IDEA-387678/Spring-Boot-inner-ConfigurationProperties-record-properties-dont-have-the-gutter-icons

3. The configuration properties defined in the test CP classes are resolved in the src `application.properties`
   https://youtrack.jetbrains.com/issue/IDEA-387679/Spring-Boot-configuration-properties-defined-in-the-test-ConfigurationProperties-should-not-be-available-in-the-src
