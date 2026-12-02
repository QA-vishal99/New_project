package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;

public class TestCase04 extends BaseTest {
	
	
  @Test
  public void emptyFieldSearch() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.emptySearch();
      
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar(targetDate);
      
      //Assert alert banner visibility and message text
      Assert.assertTrue(homePage.isAlertBannerDisplayed(), 
              "Validation alert banner was not displayed!");
      
      String expectedMessage = "Please select both departure and arrival airports!";
      String actualMessage = homePage.getAlertText();
      
      Assert.assertEquals(actualMessage, expectedMessage, 
              "Alert message text did not match!");
	  
  }
  
  
}
