package Test_Runner;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import com.Base_Class.Base_Class;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\hp\\eclipse-workspace\\Democucumber\\src\\test\\java\\com\\Featurefile\\PdpPage.feature", publish = true, plugin = {
		"pretty", "html:target/CucumberReport.html", "json:target/Cucumber.json",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }, dryRun = false, monochrome = false)

public class Test_Runner extends Base_Class {

	@BeforeClass
	public static void Startup() {
		browserLaunch();
		maximize();
	}

	@AfterClass
	public static void end() {
		quit();
	}
}
