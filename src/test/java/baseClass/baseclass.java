package baseClass;

import Utilities.ConfigRead;
import Utilities.browserSetup;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.io.IOException;
import java.time.Duration;

public class baseclass {
    public static WebDriver driver;

    @BeforeSuite
    public void setbrowser() throws IOException {
        System.out.println("=== Launching Browser ===");
        WebDriverManager.chromedriver().setup();
        driver= browserSetup.setup("chrome-incognito", "https://the-internet.herokuapp.com/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }
    //@AfterSuite
//    public void tear() throws InterruptedException {
//        if (driver != null) {
//            System.out.println("=== Closing Browser ===");
//            driver.quit();
//        }
    }


