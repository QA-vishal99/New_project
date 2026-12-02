package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase12 extends BaseTest {
	

  @Test
  public void seatSelection() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.oneWayTravel();
      
      // Read date from config.properties
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar(targetDate);
      
      SearchPage searchPage = new SearchPage(driver);
      searchPage.booknow1();
	  
	  String seatSelected = searchPage.getSelectedSeatText();
	  Assert.assertTrue(seatSelected.contains("Seat 28C"), "Selected Seat does not match.");
	  
	  
  }
  
}
