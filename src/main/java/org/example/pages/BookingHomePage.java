package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class BookingHomePage extends BasePage {

    @FindBy(xpath = "//input[@name='ss']")
    private WebElement locationInput;
    private String  option = "//div[@class='b08850ce41 d704c15739'][contains(text(), '%s')]";


    private String dateXpath = "//span[@data-date='%s-%s-%s']";
@FindBy (xpath = "//td[@role='gridcell']")
private WebElement date;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[@data-testid='searchbox-dates-container']")
    private WebElement dateContainer;

    @FindBy(xpath = "//input[@value='exact']")
    private WebElement exactDatesButton;

    @FindBy(xpath = "//button[@aria-label='Previous month']")
    private WebElement previousMonthButton;

    @FindBy(xpath = "//button[@aria-label='Next month']")
    private WebElement nextMonthButton;

    public BookingHomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void navigateToBookingHomePage() {
        driver.get("https://www.booking.com");
    }

    public void enterLocation(String location) {
        sendKeysToElement(locationInput, location);
        String Option = String.format(option,location);
        WebElement SelectedLocation =driver.findElement(By.xpath(Option));
        waitForElementToBeClickable(SelectedLocation);
        clickElement(SelectedLocation);
    }


    // Single date range picker methods
    public void openDateRangePicker() {

        clickElement(dateContainer);
        clickElement(dateContainer);

    }

    public void clickSearchButton() {

        clickElement(searchButton);
    }

    public void selectDate(String day, String month, String year) {
        String formattedDate = String.format(dateXpath, day, month, year);
        WebElement dateElement = driver.findElement(By.xpath(formattedDate));
        dateElement.click();
    }


    public void searchForHotel(String location, String checkInDate, String checkOutDate) {
        enterLocation(location);
        openDateRangePicker();
        waitForElementToBeVisible(date);
        selectDate(checkInDate.split("-")[0], checkInDate.split("-")[1], checkInDate.split("-")[2]);
        selectDate(checkOutDate.split("-")[0], checkOutDate.split("-")[1], checkOutDate.split("-")[2]);
        clickSearchButton();
    }






}