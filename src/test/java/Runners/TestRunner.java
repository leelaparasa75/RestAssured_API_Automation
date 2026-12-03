package Runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


    @CucumberOptions (
        features= "src/test/java/Features/Booking.feature",
        glue="tests.StepDefnitions",
        plugin={"pretty"}
    )
public class TestRunner extends AbstractTestNGCucumberTests{



}

