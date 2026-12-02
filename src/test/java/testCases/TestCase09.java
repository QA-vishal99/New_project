package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase09 extends BaseTest {
	

	@Test
	public void multiCityTravel() {

		HomePage homePage = new HomePage(driver);
		homePage.acknowledgeWindow();

		String targetDate = ConfigReader.getProperty("date");
		homePage.multiCityTravel(targetDate);

		String targetDate2 = ConfigReader.getProperty("date2");
		homePage.multiCityCalendar(targetDate2);

		SearchPage searchPage = new SearchPage(driver);

		// Assert that the flight results header is visible after loading
		boolean isLoaded = searchPage.isResultsHeaderDisplayed();
		Assert.assertTrue(isLoaded, "Flight search results header failed to display or load!");

		
	}
	
}
