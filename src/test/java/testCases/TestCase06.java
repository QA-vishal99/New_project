package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase06 extends BaseTest {
	
	
  @Test
  public void classSelectionFilter() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.oneWayTravel();
      homePage.classSelection();
      
      //Read date from config.properties
      String targetDate = ConfigReader.getProperty("date");
      homePage.depCalendar(targetDate);
      
      SearchPage searchPage = new SearchPage(driver);
      String actualClassName = searchPage.getClassName();
      Assert.assertEquals(actualClassName, "Business", "Class name does not match");
	  
  }
  
  
}
