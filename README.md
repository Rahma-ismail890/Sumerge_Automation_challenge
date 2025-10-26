<<<<<<< HEAD
# Sumerge_Automation_challenge
=======
# Booking.com Automation Test Suite

This project contains automated tests for the Booking.com website using Selenium WebDriver, TestNG, and Maven.

## Project Structure

```
src/
├── main/java/org/example/
│   ├── base/BaseTest.java              # Base test class with WebDriver setup
│   ├── config/Config.java              # Configuration management
│   ├── pages/                          # Page Object Model classes
│   │   ├── BasePage.java
│   │   ├── BookingHomePage.java
│   │   ├── SearchResultsPage.java
│   │   ├── HotelDetailsPage.java
│   │   └── ReservationPage.java
│   └── utils/                          # Utility classes
│       ├── ExcelDataProvider.java
│       └── CSVDataProvider.java
├── test/java/org/example/tests/
│   └── BookingTest.java                # Main test class
└── test/resources/testdata/
    └── BookingTestData.csv             # Test data file
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser (WebDriverManager will handle driver setup)

## Test Cases

### 1. testBookingFlow
- Navigates to Booking.com
- Searches for hotels in Alexandria with specific dates
- Selects Tolip Hotel Alexandria
- Verifies check-in and check-out dates on hotel details page
- Configures booking (adults, children, rooms)
- Verifies hotel name on reservation page

### 2. testDateValidation
- Additional validation for date display
- Ensures dates are not empty and properly formatted

## Running the Tests

### Using Maven
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=BookingTest

# Run with specific browser
mvn test -Dbrowser=chrome
```

### Using TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

## Configuration

Edit `src/main/resources/config.properties` to modify:
- Browser type (chrome/firefox)
- Wait times
- Base URL

## Test Data

Test data is stored in `src/test/resources/testdata/BookingTestData.csv`:
- Location: Alexandria
- Check-in Date: 1 October 2024
- Check-out Date: 14 October 2024
- Hotel Name: Tolip Hotel Alexandria

## Page Object Model

The project follows the Page Object Model design pattern:
- Each page has its own class with locators and methods
- BasePage contains common functionality
- Pages are initialized using PageFactory

## Dependencies

Key dependencies in `pom.xml`:
- Selenium WebDriver 4.15.0
- TestNG 7.8.0
- Apache POI 5.2.4 (for Excel support)
- WebDriverManager 5.6.2 (for automatic driver management)
- ExtentReports 5.1.1 (for reporting)

## Notes

- The tests use WebDriverManager for automatic driver management
- Chrome browser is used by default
- Tests include proper wait strategies and error handling
- Data-driven testing using CSV files
- Comprehensive assertions for date and hotel name validation
>>>>>>> eeea909 (Initial commit)
