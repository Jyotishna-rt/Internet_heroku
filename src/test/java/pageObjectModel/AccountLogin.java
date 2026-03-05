package pageObjectModel;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountLogin {
    WebDriver driver;

    public AccountLogin(WebDriver driver) {
      this.driver = driver;
        PageFactory.initElements(driver,this);

        //pagefactory for POM

    }

    @FindBy(id = "username")
    WebElement email;

    @FindBy(name = "password")
    WebElement pass;

    @FindBy(xpath = "//*[@id=\"login\"]/button")
    WebElement login;


    public void setLogin(String username, String password) {

email.sendKeys(username);
pass.sendKeys(password);
login.click();

    }

//   @FindBy()
}