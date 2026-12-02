package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	
	protected WebDriver driver;
	protected WebDriverWait wait;

	// Constructor initializes WebDriver and explicit wait
	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// Centralized Wait Methods
	public WebElement waitForVisibility(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public WebElement waitForClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public List<WebElement> waitForAllElementsPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

	public void click(By locator) {
		waitForClickable(locator).click();
	}
	
	public void type(By locator, String text) {
        WebElement element = waitForClickable(locator);
        element.click();
        element.sendKeys(text);
    }
	
	public String getText(By locator) {
		return waitForVisibility(locator).getText();
	}
	
	public void clickByJS(By locator) {
	    WebElement element = waitForVisibility(locator);
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", element);
	}
	
	public void waitForInvisibility(By locator) {
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}
	
	public void scrollByPixels(int x, int y) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(" + x + "," + y + ");");
	}
	
	

}
