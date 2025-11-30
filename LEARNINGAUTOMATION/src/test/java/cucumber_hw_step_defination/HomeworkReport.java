package cucumber_hw_step_defination;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("CucumberHomework")
@ConfigurationParameter(key = "cucumber.glue", value = "cucumber_hw_step_defination")
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty, html:target/cucumber-report.html")


public class HomeworkReport {

}
