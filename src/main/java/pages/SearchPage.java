package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchPage extends BasePage {
	
	private By resultsHeader = By.xpath("//span[contains(text(), 'Showing')]");
	private By currencyDropdownBtn = By.xpath("(//button[@class='hd-chip'])[1]");
	private By inrOption = By.xpath("(//a[contains(@href, 'currency=INR')])[1]");
	private By priceText = By.xpath("//p[contains(@class, 'text-xl') and contains(@class, 'font-bold')]");
	
	private By progressBar = By.xpath("//div[contains(@class, 'progress-bar-fixed')]");
	
	private By directFilter = By.xpath("(//label[contains(., 'Direct')])[1]");
	private By airIndiaExpressFilter = By.xpath("//label[contains(., 'Air India Express')]");
	private By resultAirlineLabels = By.xpath("(//p[text()='Air India Express'])[2]");
	private By directLabel = By.xpath("(//p[text()='Direct'])[2]");
	private By tourOption = By.xpath("//a[@class='fc fc-poster']");
	private By bookNow = By.xpath("//span[contains(text(), 'Book Now')]");
	private By bookNow1 = By.xpath("(//span[contains(text(), 'Book Now')])[2]");
	private By loadText = By.xpath("//h2[contains(text(), 'Flight package')]");
	
	private By classBtn = By.xpath("(//span[text()='Business'])[1]");
	private By bookingText = By.xpath("//h1[text()='Tour booking']");
	private By detailsBtn = By.xpath("(//span[text()='Details'])[2]");
	private By flightDetailsTabBtn = By.xpath("//button[contains(., 'Flight Details')]");
	private By pssngrCount = By.xpath("//div[@x-text='getPassengerText()']");
	
	private By flightPriceVal = By.xpath("//span[text()='Flight Price']/following-sibling::span[@class='tabular-nums']");
	private By taxesFeesVal = By.xpath("//span[contains(text(), 'Taxes')]/following-sibling::span[@class='tabular-nums']");
	private By totalPriceVal = By.xpath("//span[text()='Total']/parent::div//span[@class='tabular-nums']");
	private By nextBtn = By.xpath("(//button[text()='Next '])[1]");
	private By nextBtn1 = By.xpath("(//button[text()='Next '])[2]");
	private By seatBtn = By.xpath("//button[text()=' Choose seats']");
	private By confirmBtn = By.xpath("//button[text()='Confirm']");
	private By seatBtn1 = By.xpath("//button[@id='seat_0_28C']");
	private By selectedSeatLocator = By.xpath("//span[contains(text(), 'Seat ')]");
	private By searchBtn = By.xpath("//span[text()='Search Now']");
	
	
	
	

	public SearchPage(WebDriver driver) {
		super(driver);
	}
	
	public boolean isResultsHeaderDisplayed() {
	    WebElement header = waitForVisibility(resultsHeader);
	    return header.isDisplayed();
	}
	
	public void changeCurrencyToINR() {
		waitForVisibility(currencyDropdownBtn);
		waitForClickable(currencyDropdownBtn);
		click(currencyDropdownBtn);
	    click(inrOption);
	}

	public boolean isCurrencyUpdatedToINR() {
	    // Dynamically wait until the price element updates to contain 'INR' (handles loading delay)
	    return wait.until(ExpectedConditions.textToBePresentInElementLocated(priceText, "INR"));
	}
	
	// --- Method to wait until the loading bar completes and disappears ---
	public void waitForLoadingComplete() {
	    // This pauses execution until the progress bar's x-show/display becomes none or disappears
	    waitForInvisibility(progressBar);
	}
	
	public void applyFilters() {
	    click(directFilter);
	    click(airIndiaExpressFilter);
	}
	
	public String getFlightName() {
	    return getText(resultAirlineLabels);
	}
	
	public String getLabelName() {
	    return getText(directLabel);
	}
	
	public void selectTour() {
		click(tourOption);
		click(bookNow);
	}
	
	public String getClassName() {
	    return getText(classBtn);
	}
	
	public String getBookingLabel() {
		waitForVisibility(bookingText);
	    return getText(bookingText);
	}
	
	public void flightDetails() {
		waitForVisibility(detailsBtn);
		click(detailsBtn);
	}
	
	public boolean isFlightDetailsTabSelected() {
	    WebElement tab = waitForVisibility(flightDetailsTabBtn);
	    String classAttribute = tab.getAttribute("class");
	    
	    // Check for active tab classes indicating selection
	    return classAttribute.contains("border-blue-600");
	}
	
	public String getpssngrCount() {
	    return getText(pssngrCount);
	}
	
	public void booknow() {
		waitForVisibility(bookNow1);
		click(bookNow1);
		waitForVisibility(loadText);
		scrollByPixels(100,100);
	}
	
	public void booknow1() {
		waitForVisibility(bookNow1);
		click(bookNow1);
		waitForVisibility(loadText);
		click(nextBtn);
		click(nextBtn1);
		click(seatBtn);
		click(seatBtn1);
		click(confirmBtn);
	}
	
	// Helper method to parse currency text (e.g., "USD 71.17" -> 71.17)
	private double parsePrice(String priceText) {
	    String numericVal = priceText.replaceAll("[^0-9.]", "");
	    return Double.parseDouble(numericVal);
	}

	public double getFlightPrice() {
	    return parsePrice(getText(flightPriceVal));
	}

	public double getTaxesAndFees() {
	    return parsePrice(getText(taxesFeesVal));
	}

	public double getTotalPrice() {
	    return parsePrice(getText(totalPriceVal));
	}
	
	public String getSelectedSeatText() {
	    return getText(selectedSeatLocator);
	}
	
	public void featuredBkng() {
		click(searchBtn);
	}
	
	
	
	

}
