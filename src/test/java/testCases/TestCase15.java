package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;

public class TestCase15 extends BaseTest {
	
	
  @Test
  public void returnDateDisabled() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.roundTrip();
      
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar1(targetDate);
      
      //Assert specific past date (e.g., 29th from previous month) is disabled
      boolean isPastDateDisabled = homePage.isDateDisabled("11");
      Assert.assertTrue(isPastDateDisabled, 
              "Past date should be disabled in the calendar!");

      //Verify multiple past dates are disabled
      int disabledCount = homePage.getDisabledDatesCount();
      Assert.assertTrue(disabledCount > 0, 
              "Expected disabled past dates to be present in the calendar view, but found none.");
	  
	  
  }
  
}
