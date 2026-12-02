package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.SearchPage;

public class TestCase13 extends BaseTest {
	
	
  @Test
  public void featuredFlightBooking() {
	  
	  HomePage homePage = new HomePage(driver);
      homePage.acknowledgeWindow();
      homePage.featuredBkng();
	  
      SearchPage searchPage = new SearchPage(driver);
      searchPage.featuredBkng();
	  
      boolean isLoaded = searchPage.isResultsHeaderDisplayed();
      Assert.assertTrue(isLoaded, "Flight search results header failed to display or load!");
      
      
  }
  
}
