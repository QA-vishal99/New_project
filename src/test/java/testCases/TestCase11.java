package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import configuration.ConfigReader;
import pages.HomePage;
import pages.SearchPage;

public class TestCase11 extends BaseTest {
	
	
  @Test
  public void fareCalculation() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.oneWayTravel();
      
      // Read date from config.properties
      String targetDate = ConfigReader.getProperty("date"); 
      homePage.depCalendar(targetDate);
      
      SearchPage searchPage = new SearchPage(driver);
      searchPage.booknow();
      
      double flightPrice = searchPage.getFlightPrice();
      double taxesAndFees = searchPage.getTaxesAndFees();
      double displayedTotal = searchPage.getTotalPrice();

      //Calculate expected total (Flight Price + Taxes & Fees)
      double calculatedTotal = flightPrice + taxesAndFees;

      //Assert that the displayed total matches the sum (with a 0.01 delta tolerance)
      Assert.assertEquals(displayedTotal, calculatedTotal, 0.01, 
              "Price Mismatch! The total price does not equal the sum of flight price and taxes.");
	  
	 
  }
  
}
