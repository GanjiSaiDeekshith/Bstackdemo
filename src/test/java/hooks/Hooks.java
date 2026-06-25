package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class Hooks {
   private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

   @Before
   public void setup() {
       WebDriver webDriver = new ChromeDriver();
       webDriver.manage().window().maximize();
       webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.set(webDriver);
   }

   @After
   public void tearDown(Scenario scenario) {
       WebDriver webDriver = driver.get();
       if (webDriver != null) {
           if (scenario.isFailed()) {
               final byte[] screenshot = ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.BYTES);
               scenario.attach(screenshot, "image/png", "Failure Screenshot");
           }
           webDriver.quit();
           driver.remove();
       }
   }

   public static WebDriver getDriver() {
       return driver.get();
   }
}