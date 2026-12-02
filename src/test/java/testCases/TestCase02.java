package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase02 extends BaseTest {
	
	
  @Test
  public void currencyChange() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.oneWayTravel();
      
      // Read date from config.properties
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar(targetDate);
      
  
      SearchPage searchPage = new SearchPage(driver);
      searchPage.waitForLoadingComplete();
      searchPage.changeCurrencyToINR();

      // Assert that the price text updates to display 'INR' after loading delay
      boolean isUpdated = searchPage.isCurrencyUpdatedToINR();
      Assert.assertTrue(isUpdated, "Currency failed to update to INR on the flight search page!");
      
  }
  
  
}
