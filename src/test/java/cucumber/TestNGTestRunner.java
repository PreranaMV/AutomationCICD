package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//In order to run the feature file we are using testNG Runner

//tell the runner where the feature files are to run and 
//step definitions files for mapping into feature files
//monochrome to get the report in readable format, plugin to reporting and where it has to be stored

@CucumberOptions(features="src/test/java/cucumber",glue="seleniumFrameworkDesign.stepDefinitions",
monochrome=true,plugin= {"html:target/cucumber.html"}) 
public class TestNGTestRunner extends AbstractTestNGCucumberTests{
//cucumber will not be able to scan testNG assertions and libraries so extends AbstractTEstCucum......
	
	
}
