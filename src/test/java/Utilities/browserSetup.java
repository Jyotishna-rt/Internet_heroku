package Utilities;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class browserSetup {

    public static WebDriver setup(String browserName, String url)
    {
        WebDriver driver = null;
        if( browserName.equalsIgnoreCase("chrome-incognito")){
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            // ✅ disable Chrome password ma nager popup

            java.util.HashMap<String, Object> prefs = new java.util.HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            options.setExperimentalOption("prefs", prefs);

            // ✅ Disable Chrome popups like password manager & notifications
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-infobars"); // removes "Chrome is being controlled" banner
            options.addArguments("--disable-extensions");
            options.addArguments("--ignore-certificate-errors"); // ignore SSL errors
            options.addArguments("--disable-logging"); // reduce console logs
            options.addArguments("--log-level=3"); // 0 = INFO, 3 = ERROR only

            // ✅ Incognito mode if requested
            if (browserName.equalsIgnoreCase("chrome-incognito")) {
                options.addArguments("--incognito");
            }
            options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
            driver = new ChromeDriver(options);



        }
        else if(browserName.equalsIgnoreCase("firefox")){
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }
        else if(browserName.equalsIgnoreCase("edge")){
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();

        }
        else{
            System.out.println("Browser Not Found");
        }
        driver.get(url);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        return driver;
    }

    public static void teardown(WebDriver driver) throws InterruptedException {
        System.out.println("TearDown Successful");
        Thread.sleep(5000);
//        driver.quit();
        // driver.close();
    }}
