package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase01 extends BaseTest {
	
	
  @Test
  public void oneWayTravel() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.oneWayTravel();
      
      // Read date from config.properties
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar(targetDate);
      
      SearchPage searchPage = new SearchPage(driver);
      
      // Assert that the flight results header is visible after loading
      boolean isLoaded = searchPage.isResultsHeaderDisplayed();
      Assert.assertTrue(isLoaded, "Flight search results header failed to display or load!");
      
  }
  
  
}
