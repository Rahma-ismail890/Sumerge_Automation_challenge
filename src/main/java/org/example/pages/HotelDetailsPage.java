package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class HotelDetailsPage extends BasePage {

   
    private By hotelName =By.xpath("//h2[@class='ddb12f4f86 pp-header__title']");

    private By checkInDateDisplay=By.xpath("//main[@id='basiclayout']/button[@data-testid='date-display-field-start']/span[@class='be2db1c937']");

    private By checkOutDateDisplay=By.xpath("//button[@data-testid='date-display-field-end']//span");
    private By reservation = By.id("hp_book_now_button");

    private By willReserve = By.xpath("//span[@class='bui-button__text js-reservation-button__text']");

      private By bed = By.xpath("(//input[@name='bedPreference_78883120'])[1]");
      private By amount = By.xpath("//select[@data-block-id='78883120_406187102_2_33_0_131741']//option [value='1']");

    public HotelDetailsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String getHotelName() {
        WebElement hotel = driver.findElement(hotelName);
        waitForElementToBeVisible(hotel);
        return getElementText(hotel);
    }

    public String getCheckInDate() {
        WebElement date = driver.findElement(checkInDateDisplay);
        waitForElementToBeVisible(date);
        return getElementText(date);
    }

    public String getCheckOutDate() {
        WebElement date = driver.findElement(checkOutDateDisplay);
        waitForElementToBeVisible(date);
        return getElementText(date);
    }


    public void clickReserveButton()
    {
        WebElement reservationBtn= driver.findElement(reservation);
        waitForElementToBeVisible(reservationBtn);
        waitForElementToBeClickable(reservationBtn);
       clickElement(reservationBtn);
    }
    public void clickWillReserveButton()
    {
        WebElement reservationBtn= driver.findElement(willReserve);
        clickElement(reservationBtn);
    } 
    public void clickBed()
    {
        WebElement bedOption= driver.findElement(bed);
        clickElement(bedOption);
    }
    public void clickAmount()
    {
        WebElement amountOption = driver.findElement(amount);

        clickElement(amountOption);
    }

   
}
