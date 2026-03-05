package Utilities;

import org.openqa.selenium.WebDriver;
import java.util.Set;

public class WindowUtilis {
//  public Windowutilis(WebDriver driver){
//
//  }


//    public static void switchtoNewWindow(WebDriver driver) {
//        String parentwindow = driver.getWindowHandle();//parent window
//        Set<String> allwindows = driver.getWindowHandles();//current window
//        String expectedTitleHome = "Home | Elemental Selenium";
//        String expectedTitleTips = "Tips | Elemental Selenium";
//        for (String window : allwindows) {
//            driver.switchTo().window(window);
//
//            String currentTitle = driver.getTitle();
//
//            if (currentTitle.equals(expectedTitleHome)) {
//                System.out.println("Switched to Home tab");
//                break; // Stop once the desired tab is found
//            } else if (currentTitle.equals(expectedTitleTips)) {
//                System.out.println("Switched to Tips tab");
//                break; // Optional: break if you want to stop here as well
//            }
////            if (driver.getTitle().equals(Expectedfiles)) {
////                System.out.println("Switch to current tab");
////                break;
////            }
////            if(driver.getTitle().equals(Expectedfiles1)){
////                System.out.println("switch to trial tab");
////            }
////        if (!window.equals(parentwindow)) {
////            driver.switchTo().window(parentwindow);
////            break;
//
//        }
//    }
//
//    // Switch back to parent
//    public static void switchToParentWindow(WebDriver driver, String parentwindow) {
//        driver.switchTo().window(parentwindow);
//    }
public static String switchToNewWindow(WebDriver driver, String currentWindow) {
    Set<String> allWindows = driver.getWindowHandles();

    for (String window : allWindows) {
        if (!window.equals(currentWindow)) {
            driver.switchTo().window(window);
            System.out.println("Switched to window: " + driver.getTitle());
            return window; // return the new window handle
        }
    }
    return currentWindow;
}

    // Switch back to parent (or any stored handle)
    public static void switchToWindow(WebDriver driver, String windowHandle) {
        driver.switchTo().window(windowHandle);
        System.out.println("Switched back to: " + driver.getTitle());
    }
    public static String getCurrentWindow(WebDriver driver) {
        return driver.getWindowHandle();
    }

    /**
     * Get the first (parent) window handle.
     */
    public static String getParentWindow(WebDriver driver) {
        return driver.getWindowHandles().iterator().next();
    }

    /**
     * Close current window and switch back to given handle.
     */
//    public static void closeCurrentAndSwitch(WebDriver driver, String targetWindow) {
//        driver.close();
//        driver.switchTo().window(targetWindow);
//        System.out.println("Closed current and switched back to: " + driver.getTitle());
//    }
}






