package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase03 extends BaseTest {
	
	
  @Test
  public void sortFilter() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.oneWayTravel();
      
      // Read date from config.properties
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar(targetDate);
      
      SearchPage searchPage = new SearchPage(driver);
      searchPage.waitForLoadingComplete();
      searchPage.applyFilters();
      
      String actualFlightText = searchPage.getFlightName();
      Assert.assertEquals(actualFlightText, "Air India Express", "Flight name does not match");
      
      String actualLabelName = searchPage.getLabelName();
      Assert.assertEquals(actualLabelName, "Direct", "Label name does not match");
      
  }
  
  
}
