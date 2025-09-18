package hooks;

import com.aventstack.extentreports.ExtentReports;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import utils.ExtentManager;

public class ExtentHooks {
    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void beforeScenario(Scenario scenario) {
        ExtentTest extentTest = extent.createTest(scenario.getName());
        test.set(extentTest);
        System.out.println(">>> Starting Scenario: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            test.get().log(Status.FAIL, "Scenario Failed: " + scenario.getName());
        } else {
            test.get().log(Status.PASS, "Scenario Passed: " + scenario.getName());
        }

        // Add captured console output to report
        test.get().log(Status.INFO, "Console Output: <br>" + getConsoleOutput());

        extent.flush();
        System.out.println(">>> Finished Scenario: " + scenario.getName());
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    // Dummy console collector (replace with your own if needed)
    private String getConsoleOutput() {
        // Example: Could integrate with a logger or capture from System.out
        return "Console logs captured for this scenario...";
    }
}
