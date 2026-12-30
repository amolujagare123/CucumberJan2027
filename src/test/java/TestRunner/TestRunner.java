package TestRunner;


import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.*;

@Suite
@SelectClasspathResource("Features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME,value = "stepdefinitions")
@ConfigurationParameter(key =  FILTER_TAGS_PROPERTY_NAME , value = "@maxAmount")
@ConfigurationParameter(key = EXECUTION_DRY_RUN_PROPERTY_NAME,value = "false")

public class TestRunner {
}
