package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.SearchPage;

public class TestCase07 extends BaseTest {
	
	
  @Test
  public void popularSearchBooking() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
	  homePage.popularSearch();
	  
	  SearchPage searchPage = new SearchPage(driver);
      searchPage.selectTour();
      
      String bookingText = searchPage.getBookingLabel();
      Assert.assertEquals(bookingText, "Tour booking", "Text does not match");
      
  }
  
  
}
