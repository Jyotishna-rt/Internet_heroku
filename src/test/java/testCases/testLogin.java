package testCases;

import Utilities.ConfigRead;
import Utilities.WindowUtilis;
import baseClass.baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageObjectModel.AccountLogin;
import pageObjectModel.Elemantal_selenium;
import pageObjectModel.takeMeToTrips;
import pageObjectModel.uploadFile;

import java.time.Duration;

import static baseClass.baseclass.driver;

public class testLogin extends baseclass {

    @Test(priority = 1)
    public void login() throws InterruptedException {
        AccountLogin accountLogin = new AccountLogin(driver);
        //accountLogin.setLogin("tomsmith", "SuperSecretPassword!");
        // ConfigRead configuration = null;
        accountLogin.setLogin(ConfigRead.getProperty("username"),
                ConfigRead.getProperty("password"));
        Thread.sleep(2000);
    }


    //    @Test(priority = 2, dependsOnMethods = "login")
//
//    public void click_link() {
//        Elemantal_selenium elementalselenium = new Elemantal_selenium(driver);
//        elementalselenium.clickLinkAndSwitch();
//        // ✅ Now you are inside the new window
//        driver.switchTo().window(driver.getWindowHandles().iterator().next());
//    }
//
//
//    @Test(priority = 3)
//
//    public void tipclick(){
//        takeMeToTrips taketrips = new takeMeToTrips(driver);
//        taketrips.clicktips();
//         // ✅ Now you are inside the new window
//        System.out.println("Current page title: " + driver.getTitle());
//    }
    //nested window loop parent->child->grandchild
    @Test(priority = 2, dependsOnMethods = "login")
    public void handleNestedWindows() {
        // Step 1: Parent
        String parentWindow = WindowUtilis.getCurrentWindow(driver);

        // Step 2: Open Child
        Elemantal_selenium elementalselenium = new Elemantal_selenium(driver);
        String childWindow = elementalselenium.clickLinkAndSwitch();

        // Step 3: Open Grandchild
        takeMeToTrips taketrips = new takeMeToTrips(driver);
        String grandchildWindow = taketrips.clicktips();

        System.out.println("Now in grandchild: " + driver.getTitle());

        taketrips.scrollToPageEnd();
        // Step 4: Switch back
//        WindowUtilis.switchToWindow(driver, childWindow);
//        WindowUtilis.switchToWindow(driver, parentWindow);
    }

    @Test(priority = 3, dependsOnMethods = "handleNestedWindows")
    @Parameters("fullFilePath")
    public void fileupload(String fullFilePath) throws InterruptedException {
        uploadFile uf = new uploadFile(driver);
        uf.openAndScrollToUpload();
        uf.choosenfiletab(fullFilePath);
        // Step 1: Scroll to the link and open the Upload File page
//        uf.openAndScrollToUpload();
//        System.out.println("Navigated to Upload File page. uploadfile: " + driver.getTitle());

        //upload choosen file
//        String fullFilePath = "C:\\Users\\Jyotishna\\Downloads\\Agentic AI Study Notes 1.txt";
        //   uf.uploadfile(fullFilePath);


//        // Step 2: Scroll down to the file input element
//        uf.scrollToFileInput();
////
////        // Step 3: Optional: scroll to the end of the page
//        uf.scrollToPageEnd();
////
//       System.out.println("Navigated to Upload File page. grandchildtitle: " + driver.getTitle());
//    }
//
//    }
    }
}




