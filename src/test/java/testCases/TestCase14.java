package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase14 extends BaseTest {
	
	
  @Test
  public void returnBooking() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.roundTrip();
      
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar1(targetDate);
      
      String targetDate1 = ConfigReader.getProperty("date2"); 
      homePage.retCalendar(targetDate1);
      
      SearchPage searchPage = new SearchPage(driver);
      
      // Assert that the flight results header is visible after loading
      boolean isLoaded = searchPage.isResultsHeaderDisplayed();
      Assert.assertTrue(isLoaded, "Flight search results header failed to display or load!");
      
      
  }
  
}
