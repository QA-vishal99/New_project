package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase08 extends BaseTest {
	
	
  @Test
  public void flightDetails() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.oneWayTravel();
      
      // Read date from config.properties
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar(targetDate);
      
      SearchPage searchPage = new SearchPage(driver);
      searchPage.flightDetails();
      
      boolean isTabSelected = searchPage.isFlightDetailsTabSelected();
      Assert.assertTrue(isTabSelected, 
              "The 'Flight Details' button/tab is not selected after expanding details!");
	   
  }
  
  
}
