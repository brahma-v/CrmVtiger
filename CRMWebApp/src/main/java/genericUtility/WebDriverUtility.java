package genericUtility;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

public class WebDriverUtility {

    // Maximize window
    public void maximizeWindow(WebDriver driver) {
        driver.manage().window().maximize();
    }

    // Implicit wait
    public void waitForPageLoad(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // Explicit wait for element to be clickable
    public void waitForElementToBeClickable(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // Handle dropdown (by visible text)
    public void handleDropdown(WebElement element, String text) {
        Select sel = new Select(element);
        sel.selectByVisibleText(text);
    }

    // Mouse hover
    public void mouseHover(WebDriver driver, WebElement element) {
        Actions act = new Actions(driver);
        act.moveToElement(element).perform();
    }

    // Switch to window
    public void switchToWindow(WebDriver driver, String partialTitle) {
        Set<String> winIds = driver.getWindowHandles();
        for (String id : winIds) {
            driver.switchTo().window(id);
            if (driver.getTitle().contains(partialTitle)) {
                break;
            }
        }
    }

    // Accept alert
    public void acceptAlert(WebDriver driver) {
        driver.switchTo().alert().accept();
    }

    // Scroll
    public void scrollDown(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
    }
}
