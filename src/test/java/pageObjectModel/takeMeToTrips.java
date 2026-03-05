package pageObjectModel;

import Utilities.WindowUtilis;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class takeMeToTrips {

    WebDriver driver;
    WebDriverWait wait;

    public takeMeToTrips(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//*[@id=\"__docusaurus\"]/nav/div[1]/div[2]/a[1]")
    WebElement tips;

    public String clicktips() {
        wait.until(ExpectedConditions.elementToBeClickable(tips));
        String childWindow = WindowUtilis.getCurrentWindow(driver); // ✅ store parent
        tips.click();
        return childWindow;
    }

    // ✅ Now use utility method to switch to new window
//        return WindowUtilis.switchToNewWindow(driver, childWindow);
// return grandchild handle
    public void scrollToPageEnd() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

    }
}