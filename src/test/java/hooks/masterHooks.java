package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utilities.driver_factory;

public class masterHooks {
    @After
    public void takeScreenshotOnFailure(Scenario sc) throws InterruptedException {
        if (sc.isFailed()){
            Thread.sleep(2000);
            String screenshotName = sc.getName().replaceAll(" ", "_");
            final byte[] screenshot = ((TakesScreenshot) driver_factory.getDriver()).getScreenshotAs(OutputType.BYTES);
            sc.attach(screenshot, "image/png",screenshotName);

        }
        driver_factory.getDriver().quit();
    }
}
