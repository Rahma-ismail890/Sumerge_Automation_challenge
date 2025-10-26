package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReservationPage extends BasePage {



    @FindBy(id = "user-details-heading")
    private WebElement enterYourDetails;

    @FindBy(xpath = "//h1[@class ='e7addce19e'][contains(text(), 'Tolip Hotel Alexandria')]")
    private WebElement tolipHotelName;

    public ReservationPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getHotelNameInReservation() {

                    waitForElementToBeVisible(tolipHotelName);
                    return getElementText(tolipHotelName);

    }
    public String getReservationForm() {

        waitForElementToBeVisible(enterYourDetails);
        return getElementText(enterYourDetails);

    }

    public boolean isReservationPageLoaded() {
            return enterYourDetails.isDisplayed() ||

                   tolipHotelName.isDisplayed();

    }
}
