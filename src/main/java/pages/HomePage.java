package pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
	
	private By acknBtn = By.xpath("//button[@id='acknowledgeDemoWarning']");
	private By depBtn = By.cssSelector("#fl_from_trigger");
	private By innerDepBtn = By.cssSelector("#fl_from_q");
	private By Location1 = By.xpath("(//div[@x-text='airportFullName(a)'])[1]");
	private By arrivalBtn = By.cssSelector("#fl_to_trigger");
	private By innerDepBtn1 = By.cssSelector("#fl_to_q");
	private By Location2 = By.xpath("(//div[@x-text='airportFullName(a)'])[1]");
	
	private By departureField = By.xpath("//input[@id='flights_departure_date']");
	private By monthCaption = By.xpath("//th[contains(@class, 'switch')]");
	private By nextButton = By.xpath("//th[contains(@class, 'next')]");
	private By calendarBox = By.xpath("//div[contains(@class, 'day')]");
	private By searchFlightsBtn = By.xpath("//button[@title='Search Flights']");
	
	private By alertBanner = By.xpath("//p[text()='Please select both departure and arrival airports!']");
	private By disabledPastDates = By.xpath("//div[contains(@class,'disabled')]");
	private By viewAllBtn = By.xpath("(//a[@class='fs-more']/span)[3]");
	private By classBtn = By.xpath("(//span[text()='Economy'])[1]");
	private By classBtn1 = By.xpath("(//span[text()='Business'])[1]");
	
	private By multiCityBtn = By.xpath("//span[text()='Multi-City']");
	private By depBtn2 = By.xpath("//div[@id='mc_from_trigger_2']");
	private By innerDepBtn2 = By.xpath("//input[@id='multicity_fromq_2']");
	private By Location3 = By.xpath("(//div[@x-text='airportFullName(airport)'])[1]");
	private By innerDepBtn3 = By.xpath("//input[@id='multicity_toq_2']");
	private By Location4 = By.xpath("(//div[@x-text='airportFullName(airport)'])[1]");
	private By departureField1 = By.xpath("(//label[text()='Departure Date'])[2]");
	private By monthCaption1 = By.xpath("(//th[contains(@class, 'switch')])[7]");
	private By nextButton1 = By.xpath("(//th[contains(@class, 'next')])[7]");
	private By calendarBox1 = By.xpath("(//div[contains(@class, 'day')])[87]");
	
	private By pgnCountBtn = By.xpath("(//div[@class='relative'])[1]");
	private By incrBtn = By.xpath("(//span[@x-text='adults']/following-sibling::button)[1]");
	private By incrBtn1 = By.xpath("(//span[@x-text='children']/following-sibling::button)[1]");
	private By innerBox = By.xpath("//select[contains(@x-model.number, 'childAges')]");
	private By age = By.xpath("//select[contains(@x-model.number, 'childAges')]//option[@value='10']");
	private By viewAllBtn1 = By.xpath("(//a[@class='fs-more']/span)[2]");
	
	private By rndTripBtn = By.xpath("//span[text()='Round Trip']");
	//private By returnField = By.xpath("//input[@id='flights_return_date']");
	private By returnMonthCaption = By.xpath("//div[contains(@class, 'datepicker') and contains(@style, 'opacity: 1') and not(contains(@class, 'hidden'))]//th[contains(@class, 'switch')]");
	private By returnNextButton = By.xpath("//div[contains(@class, 'datepicker') and contains(@style, 'opacity: 1') and not(contains(@class, 'hidden'))]//th[contains(@class, 'next')]");
	
	
	
	

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	public void acknowledgeWindow() {
		click(acknBtn);
	}
	
	public void oneWayTravel() {
		click(depBtn);
		type(innerDepBtn,"Delhi");
		click(Location1);
		click(arrivalBtn);
		type(innerDepBtn1,"Mumbai");
		click(Location2);
	}
	
	public void depCalendar(String targetDateStr) {
		click(departureField);
		
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
		LocalDate targetDate = LocalDate.parse(targetDateStr, inputFormatter);
		String targetMonthYear = targetDate.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH)); // e.g., "April 2027"
		String targetDayStr = String.valueOf(targetDate.getDayOfMonth());
		
	    while (true) {
	        
	        WebElement monthCaptionElement = waitForVisibility(monthCaption);
	        String currentMonthYear = monthCaptionElement.getText().trim();
	        //System.out.println("Checking displayed month: [" + currentMonthYear + "]");

	        if (currentMonthYear.equalsIgnoreCase(targetMonthYear)) {
	            //System.out.println("Target month found on screen!");
	            break;
	        }
	        click(nextButton); 
	    }
	    
	    waitForVisibility(calendarBox);

	    //Locate and click the specific date cell safely within the active month view
	    List<WebElement> dayCells = driver.findElements(
	        By.xpath("//div[contains(@class, 'day') and text()='" + targetDayStr + "' and contains(@class, 'text-gray-900')]")
	    );

	    for (WebElement cell : dayCells) {
	        // Ensure we click the date belonging to the active month (avoiding faded padding days)
	        if (cell.isDisplayed()) {
	            cell.click();
	            break;
	        }
	    }
	    System.out.println("Successfully selected departure date: " + targetDateStr);
	    click(searchFlightsBtn);
	}
	
	public void emptySearch() {
		click(depBtn);
		type(innerDepBtn,"Delhi");
		click(Location1);
	}
	
	public boolean isAlertBannerDisplayed() {
	    return waitForVisibility(alertBanner).isDisplayed();
	}

	public String getAlertText() {
	    return getText(alertBanner);
	}
	
	public void openDepartureCalendar() {
	    click(departureField);
	}

	public boolean isDateDisabled(String dayNumber) {
	    // Finds the div containing the exact day number (e.g., "25", "29")
	    By dateLocator = By.xpath("//div[normalize-space(.)='" + dayNumber + "' and contains(@class, 'disabled')]");
	    return waitForVisibility(dateLocator).isDisplayed();
	}

	public int getDisabledDatesCount() {
	    return waitForAllElementsPresence(disabledPastDates).size();
	}
	
	public void popularSearch() {
		scrollByPixels(1200,1200);
		click(viewAllBtn);
	}
	
	public void classSelection() {
		click(classBtn);
		waitForVisibility(classBtn1);
		click(classBtn1);
	}
	
	public void multiCityTravel(String targetDateStr) {
		click(multiCityBtn);
		click(depBtn);
		type(innerDepBtn,"Delhi");
		click(Location1);
		click(arrivalBtn);
		type(innerDepBtn1,"Mumbai");
		click(Location2);
		click(departureField);
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
		LocalDate targetDate = LocalDate.parse(targetDateStr, inputFormatter);
		String targetMonthYear = targetDate.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH)); // e.g., "April 2027"
		String targetDayStr = String.valueOf(targetDate.getDayOfMonth());
		
	    while (true) {
	        
	        WebElement monthCaptionElement = waitForVisibility(monthCaption);
	        String currentMonthYear = monthCaptionElement.getText().trim();
	        //System.out.println("Checking displayed month: [" + currentMonthYear + "]");

	        if (currentMonthYear.equalsIgnoreCase(targetMonthYear)) {
	            //System.out.println("Target month found on screen!");
	            break;
	        }
	        click(nextButton); 
	    }
	    
	    waitForVisibility(calendarBox);

	    //Locate and click the specific date cell safely within the active month view
	    List<WebElement> dayCells = driver.findElements(
	        By.xpath("//div[contains(@class, 'day') and text()='" + targetDayStr + "' and contains(@class, 'text-gray-900')]")
	    );

	    for (WebElement cell : dayCells) {
	        // Ensure we click the date belonging to the active month (avoiding faded padding days)
	        if (cell.isDisplayed()) {
	            cell.click();
	            break;
	        }
	    }
	    scrollByPixels(150,150);
	    click(depBtn2);
	    type(innerDepBtn2,"Chennai");
	    click(Location3);
		type(innerDepBtn3,"Bengaluru");
		click(Location4);
	}
	
	public void multiCityCalendar(String targetDateStr) {
        click(departureField1);
		
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
		LocalDate targetDate = LocalDate.parse(targetDateStr, inputFormatter);
		String targetMonthYear = targetDate.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH)); // e.g., "April 2027"
		String targetDayStr = String.valueOf(targetDate.getDayOfMonth());
		
	    while (true) {
	        
	        WebElement monthCaptionElement = waitForVisibility(monthCaption1);
	        String currentMonthYear = monthCaptionElement.getText().trim();
	        //System.out.println("Checking displayed month: [" + currentMonthYear + "]");

	        if (currentMonthYear.equalsIgnoreCase(targetMonthYear)) {
	            //System.out.println("Target month found on screen!");
	            break;
	        }
	        click(nextButton1); 
	    }
	    
	    waitForVisibility(calendarBox1);

	    //Locate and click the specific date cell safely within the active month view
	    List<WebElement> dayCells = driver.findElements(
	        By.xpath("//div[contains(@class, 'day') and text()='" + targetDayStr + "' and contains(@class, 'text-gray-900')]")
	    );

	    for (WebElement cell : dayCells) {
	        // Ensure we click the date belonging to the active month (avoiding faded padding days)
	        if (cell.isDisplayed()) {
	            cell.click();
	            break;
	        }
	    }
	    click(searchFlightsBtn);
	}
	
	public void passengerCount() {
		click(pgnCountBtn);
		click(incrBtn);
		click(incrBtn1);
		click(innerBox);
		waitForVisibility(age);
		click(age);
	}
	
	public void featuredBkng() {
		scrollByPixels(650,650);
		click(viewAllBtn1);
	}
	
	public void retCalendar(String targetDateStr) {
	    // Note: The return calendar opens automatically right after selecting departure
	    DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
	    LocalDate targetDate = LocalDate.parse(targetDateStr, inputFormatter);
	    String targetMonthYear = targetDate.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH)); // e.g., "December 2026"
	    String targetDayStr = String.valueOf(targetDate.getDayOfMonth());
	    

	    while (true) {
	        WebElement monthCaptionElement = wait.until(ExpectedConditions.presenceOfElementLocated(returnMonthCaption));
	        String currentMonthYear = monthCaptionElement.getText().trim();
	        
	        if (currentMonthYear.equalsIgnoreCase(targetMonthYear)) {
	            break;
	        }
	        click(returnNextButton);
	    }

	    // Locate and click the specific return date cell safely within the active month view
	    List<WebElement> dayCells = driver.findElements(
	        By.xpath("//div[contains(@class, 'datepicker') and contains(@style, 'opacity: 1') and not(contains(@class, 'hidden'))]//div[contains(@class, 'day') and text()='" + targetDayStr + "' and contains(@class, 'text-gray-900')]")
	    );

	    for (WebElement cell : dayCells) {
	        if (cell.isDisplayed()) {
	            cell.click();
	            break;
	        }
	    }
	    System.out.println("Successfully selected return date: " + targetDateStr);
	    click(searchFlightsBtn);
	}
	
	public void roundTrip() {
		click(rndTripBtn);
		click(depBtn);
		type(innerDepBtn,"Delhi");
		click(Location1);
		click(arrivalBtn);
		type(innerDepBtn1,"Mumbai");
		click(Location2);
	}
	
	public void depCalendar1(String targetDateStr) {
		click(departureField);
		
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
		LocalDate targetDate = LocalDate.parse(targetDateStr, inputFormatter);
		String targetMonthYear = targetDate.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH)); // e.g., "April 2027"
		String targetDayStr = String.valueOf(targetDate.getDayOfMonth());
		
	    while (true) {
	        
	        WebElement monthCaptionElement = waitForVisibility(monthCaption);
	        String currentMonthYear = monthCaptionElement.getText().trim();
	        //System.out.println("Checking displayed month: [" + currentMonthYear + "]");

	        if (currentMonthYear.equalsIgnoreCase(targetMonthYear)) {
	            //System.out.println("Target month found on screen!");
	            break;
	        }
	        click(nextButton); 
	    }
	    
	    waitForVisibility(calendarBox);

	    //Locate and click the specific date cell safely within the active month view
	    List<WebElement> dayCells = driver.findElements(
	        By.xpath("//div[contains(@class, 'day') and text()='" + targetDayStr + "' and contains(@class, 'text-gray-900')]")
	    );

	    for (WebElement cell : dayCells) {
	        // Ensure we click the date belonging to the active month (avoiding faded padding days)
	        if (cell.isDisplayed()) {
	            cell.click();
	            break;
	        }
	    }
	}
	
	
	
	
	

}
