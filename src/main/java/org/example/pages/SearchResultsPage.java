package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchResultsPage extends BasePage {


     

    private By hotelCards = By.xpath("//div[@data-testid='title']");
    private By seeAvailabilityButton = By.xpath("//a[@data-testid='availability-cta-btn']");
    private By loadMoreResultsButton = By.xpath("//button[contains(text(), 'Load more results')]");

   


    public SearchResultsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isSearchResultsDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(hotelCards));
        return cards.size() > 0;
    }

    public void selectTolipHotel() {
        String hotelName = "Tolip Hotel Alexandria";
        int hotelIndex = findHotelInList(hotelName);
        
        if (hotelIndex == -1) {
            // Hotel not found, try loading more results
            clickLoadMoreResults();
            hotelIndex = findHotelInList(hotelName);
        }
        
        if (hotelIndex != -1) {
            selectHotelByIndex(hotelIndex);
        } else {
            throw new RuntimeException("Hotel '" + hotelName + "' not found even after loading more results");
        }
    }

    public void selectHotelByName(String hotelName) {
        // Generic method to select any hotel by name
        WebElement hotelButton = driver.findElement(By.xpath("//div[@data-testid='title' and contains(text(), '" + hotelName + "')]"));
        waitForElementToBeVisible(hotelButton);
        WebElement seeAvailabilityBtn = driver.findElement(seeAvailabilityButton);
        waitForElementToBeVisible(seeAvailabilityBtn);
        waitForElementToBeClickable(seeAvailabilityBtn);
        clickElement(seeAvailabilityBtn);
    }

    public int getNumberOfHotelCards() {
        return driver.findElements(hotelCards).size();
    }

    /**
     * Searches for a hotel in the current list of hotel cards and returns its index
     * @param hotelName The name of the hotel to search for
     * @return The index of the hotel if found, -1 if not found
     */
    public int findHotelInList(String hotelName) {
        List<WebElement> hotelElements = driver.findElements(hotelCards);
        
        for (int i = 0; i < hotelElements.size(); i++) {
            String hotelText = hotelElements.get(i).getText();
            if (hotelText.contains(hotelName)) {
                return i;
            }
        }
        return -1; // Hotel not found
    }

    /**
     * Clicks the "Load More Results" button and waits for new hotel cards to be displayed
     */
    public void clickLoadMoreResults() {
        try {
            WebElement loadMoreButton = driver.findElement(loadMoreResultsButton);
            waitForElementToBeClickable(loadMoreButton);
            clickElement(loadMoreButton);
            
            // Wait for new hotel cards to be loaded
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(hotelCards));
            
            // Additional wait to ensure all cards are loaded
            Thread.sleep(2000);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Load More Results button: " + e.getMessage());
        }
    }

    /**
     * Selects a hotel by its index in the list
     * @param hotelIndex The index of the hotel to select
     */
    public void selectHotelByIndex(int hotelIndex) {
        List<WebElement> hotelElements = driver.findElements(hotelCards);
        
        if (hotelIndex >= 0 && hotelIndex < hotelElements.size()) {
            WebElement hotelElement = hotelElements.get(hotelIndex);
            waitForElementToBeVisible(hotelElement);
            
            // Find and click the "See Availability" button for this specific hotel
            WebElement seeAvailabilityBtn = hotelElement.findElement(By.xpath(".//a[@data-testid='availability-cta-btn']"));
            waitForElementToBeClickable(seeAvailabilityBtn);
            clickElement(seeAvailabilityBtn);
        } else {
            throw new RuntimeException("Invalid hotel index: " + hotelIndex);
        }
    }


}
