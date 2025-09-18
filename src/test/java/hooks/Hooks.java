package hooks;

import DriverFactory.DriverFactory;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.ScreenShots;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.nio.file.Files;

public class Hooks {

    private WebDriver driver;
    private ByteArrayOutputStream consoleContent;
    private PrintStream originalOut;

    @Before
    public void setUp(Scenario scenario) {
        // ✅ Setup driver
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();

        // ✅ Capture System.out.print logs
        originalOut = System.out;
        consoleContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(consoleContent));
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            driver = DriverFactory.getDriver();

            // ✅ Take screenshot if scenario failed
            if (scenario.isFailed()) {
                String screenshotName = scenario.getName().replaceAll(" ", "_");
                ScreenShots.takeScreenshot(driver, scenario.getName());

                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", screenshotName);
            }

            // ✅ Attach execution log file (clean ANSI codes)
            File logFile = new File("logs/execution.log");
            if (logFile.exists()) {
                String rawLogs = new String(Files.readAllBytes(logFile.toPath()));
                String cleanedLogs = stripAnsiCodes(rawLogs);

                String formattedLogs = "<pre>" + cleanedLogs + "</pre>";
                scenario.attach(formattedLogs.getBytes(), "text/html", "Execution Logs");
            } else {
                scenario.log("No execution.log file found to attach.");
            }

            // ✅ Attach captured System.out logs (clean ANSI codes)
            System.setOut(originalOut); // restore original console
            String logs = consoleContent.toString();
            if (!logs.isEmpty()) {
                String cleanedLogs = stripAnsiCodes(logs);
                String formattedLogs = "<pre>" + cleanedLogs + "</pre>"; // preserve line breaks
                scenario.attach(formattedLogs.getBytes(), "text/html", "System.out Logs");
            }

        } catch (Exception e) {
            e.printStackTrace();
            scenario.log("Error in Hooks: " + e.getMessage());
        } finally {
            // ✅ Always quit driver
            DriverFactory.quitDriver();
        }
    }

    // 🔹 Utility method to strip ANSI escape codes
    private String stripAnsiCodes(String input) {
        return input.replaceAll("\u001B\\[[;\\d]*m", "");
    }
}
