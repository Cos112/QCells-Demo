package com.neotech.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(

		features = "src/test/resources/features/",

		glue = "com.neotech.steps",

		dryRun = false,

		monochrome = true,

		tags = "", // we will add regression tag here later on !

		plugin = {

				"html:target/cucumber-default-report.html", "json:target/cucumber.json", "rerun:target/failed.txt" }

)

public class RegressionRunner {

}
