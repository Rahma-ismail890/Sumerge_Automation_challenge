package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.BookingHomePage;
import org.example.pages.HotelDetailsPage;
import org.example.pages.ReservationPage;
import org.example.pages.SearchResultsPage;
import org.example.utils.CSVDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingTest extends BaseTest {


    @Test(dataProvider = "bookingData", dataProviderClass = CSVDataProvider.class)
    public void testBookingFlow(String location, String checkInDate, String checkOutDate, 
                               String hotelName, String expectedHotelName) {
        
        // Step 1: Navigate to Booking.com and search for hotel
        BookingHomePage homePage = new BookingHomePage(driver);
        homePage.navigateToBookingHomePage();
        homePage.searchForHotel(location, checkInDate, checkOutDate);
        
        // Step 2: Select hotel from search results
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        Assert.assertTrue(searchResultsPage.isSearchResultsDisplayed(), 
            "Search results should be displayed");
        
        searchResultsPage.selectHotelByName(hotelName);
        
        // Step 3: Verify dates on hotel details page
        HotelDetailsPage hotelDetailsPage = new HotelDetailsPage(driver);
       // hotelDetailsPage.clickReserveButton();

        String actualCheckInDate = hotelDetailsPage.getCheckInDate();
        String actualCheckOutDate = hotelDetailsPage.getCheckOutDate();
        
        // Assert that the chosen check-in and check-out dates are displayed correctly
        Assert.assertTrue(actualCheckInDate.contains("Sat, Nov 1"),
            "Check-in date should be displayed correctly. Actual: " + actualCheckInDate);
        Assert.assertTrue(actualCheckOutDate.contains("Fri, Nov 14"),
            "Check-out date should be displayed correctly. Actual: " + actualCheckOutDate);
  
        Assert.assertTrue(hotelDetailsPage.getHotelName().contains(expectedHotelName));
        hotelDetailsPage.clickReserveButton();
          hotelDetailsPage.clickBed();
        hotelDetailsPage.clickAmount();

      
     
    }
    
    @Test(dataProvider = "bookingData", dataProviderClass = CSVDataProvider.class)
    public void testDateValidation(String location, String checkInDate, String checkOutDate, 
                                  String hotelName, String expectedHotelName) {
        
        BookingHomePage homePage = new BookingHomePage(driver);
        homePage.navigateToBookingHomePage();
        homePage.searchForHotel(location, checkInDate, checkOutDate);
        
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        Assert.assertTrue(searchResultsPage.isSearchResultsDisplayed(), 
            "Search results should be displayed");
        
        searchResultsPage.selectHotelByName(hotelName);
        
        HotelDetailsPage hotelDetailsPage = new HotelDetailsPage(driver);
        
        // Additional date validation test
        String actualCheckInDate = hotelDetailsPage.getCheckInDate();
        String actualCheckOutDate = hotelDetailsPage.getCheckOutDate();
        
        System.out.println("Check-in date displayed: " + actualCheckInDate);
        System.out.println("Check-out date displayed: " + actualCheckOutDate);
        
        // Verify that dates are not empty
        Assert.assertFalse(actualCheckInDate.isEmpty(), "Check-in date should not be empty");
        Assert.assertFalse(actualCheckOutDate.isEmpty(), "Check-out date should not be empty");
        hotelDetailsPage.clickWillReserveButton();
        ReservationPage reservationPage= new ReservationPage(driver);
        Assert.assertTrue(reservationPage.isReservationPageLoaded());
    }
}
