package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase10 extends BaseTest {
	
	
  @Test
  public void passengerCount() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.oneWayTravel();
      homePage.passengerCount();

      // Read date from config.properties
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar(targetDate);
      
      SearchPage searchPage = new SearchPage(driver);
      searchPage.waitForLoadingComplete();
      
      String actualpssgnrCount = searchPage.getpssngrCount();
      Assert.assertEquals(actualpssgnrCount, "3 Passengers", "Passenger count does not match");
      
      
  }
  
}
