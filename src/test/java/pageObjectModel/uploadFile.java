package pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.xml.xpath.XPath;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class uploadFile {
    WebDriver driver;
    WebDriverWait wait;

    public uploadFile(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

//    //*[@id="__docusaurus_skipToContent_fallback"]/main/div/div[2]/div[1]/div/div[1]/h3/a
//    @FindBy(partialLinkText = "File Upload")
//    WebElement uploadfilelink;
//
//    @FindBy(xpath = "//*[@id=\"a-solution\"]/a")   // change to actual input field id if different
//    WebElement fileUploadInput;
//

    @FindBy(xpath = "//*[@id=\"__docusaurus_skipToContent_fallback\"]/main/div/div[2]/div[65]/div/div[1]/h3")
    WebElement fileuploadlink;

    @FindBy(xpath = "//*[@id=\"a-solution\"]/a")
    WebElement fileuploadsolution;


    @FindBy(xpath = "//*[@id=\"__docusaurus_skipToContent_fallback\"]/div/div/main/div/div/div/div/article/div/p[5]/a[1]")
    WebElement fileuploadexample;


    @FindBy(id = "file-upload")
    WebElement choosenfile;

//
//    @FindBy(xpath = "//*[@id=\"file-submit\"]")
//    WebElement uploadbutton;


    public void openAndScrollToUpload() {
        //step 1 click tolink
        fileuploadlink.click();
        fileuploadsolution.click();
        fileuploadexample.click();

    }


    public void choosenfiletab(String fullFilePath){

//// 2. Switch to new tab
//        String current = driver.getWindowHandle();
//        for (String handle : driver.getWindowHandles()) {
//            if (!handle.equals(current)) {
//                driver.switchTo().window(handle);
//                break;
//            }
//        }
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("file-upload"))
        );
        choosenfile.click();
//        // send full path directly – no clicks or JS required
        choosenfile.sendKeys(fullFilePath);


    }
//        wait.until(ExpectedConditions.elementToBeClickable(uploadfilelink));
//        uploadfilelink.click();
//        fileUploadInput.click();
//        fileuploadexample.click();
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].scrollIntoView({A Solution});", uploadfilelink);
    }


//    public void uploadfile(String fullFilePath) throws InterruptedException {
//    wait.until(ExpectedConditions.elementToBeClickable(choosenfile)).click();
//        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
//        driver.switchTo().window(tabs.get(tabs.size() - 1));
//
//        choosenfile.sendKeys("C:\\Users\\Jyotishna\\Downloads\\Agentic AI Study Notes 1.txt");
//        uploadbutton.click();
//
//    }
//        // Scroll to bottom of page
//        public void scrollToPageEnd() {
//            JavascriptExecutor js = (JavascriptExecutor) driver;
//            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//        }
    // Scroll to file input element
//    public void scrollToFileInput() {
//        wait.until(ExpectedConditions.visibilityOf(fileUploadInput));
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", fileUploadInput);
//    }




