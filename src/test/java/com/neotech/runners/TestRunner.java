package com.neotech.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(

		features = "src/test/resources/features/", glue = "com.neotech.steps",



		dryRun = false, monochrome = false,



<<<<<<< Updated upstream
		tags = "@DisciplinaryPage", // Add your tag here to run your test ! "Eaample-----> @smoke"
=======
		tags = "@reportTo", // Add your tag here to run your test ! "Eaample-----> @smoke"
>>>>>>> Stashed changes


		plugin = {
				// Prints the run Gherkin scenario(s) steps to the console
				"pretty",

				// Creates and saves a basic html report in the target folder
				"html:target/cucumber-default-report.html",

				// Stores all the executed steps in a json file
				"json:target/cucumber.json"

		}

)
public class TestRunner {
}
