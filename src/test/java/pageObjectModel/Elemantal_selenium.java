package pageObjectModel;

import Utilities.WindowUtilis;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Elemantal_selenium {

    WebDriver driver;
    WebDriverWait wait;

    public Elemantal_selenium(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }


    @FindBy(xpath = "//*[@id=\"page-footer\"]/div/div/a")
    WebElement link;



    public String clickLinkAndSwitch() {
        wait.until(ExpectedConditions.elementToBeClickable(link));
        String parentWindow = WindowUtilis.getCurrentWindow(driver); // ✅ store parent
        link.click();
        // ✅ Now use utility method to switch to new window
        return WindowUtilis.switchToNewWindow(driver, parentWindow);
    }
}
