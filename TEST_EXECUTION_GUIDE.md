# Test Execution Guide

## Prerequisites
1. Install Java 11 or higher
2. Install Maven 3.6 or higher
3. Install Chrome browser
4. Ensure internet connection

## Setup Instructions

### 1. Generate Excel Test Data
```bash
# Compile the project first
mvn compile

# Run the Excel file generator
mvn exec:java -Dexec.mainClass="org.example.TestRunner"
```

### 2. Run Tests

#### Option 1: Run all tests
```bash
mvn test
```

#### Option 2: Run specific test class
```bash
mvn test -Dtest=BookingTest
```

#### Option 3: Run with TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

#### Option 4: Run with specific browser
```bash
mvn test -Dbrowser=chrome
```

## Test Execution Flow

### Test Case 1: testBookingFlow
1. **Navigate to Booking.com** - Opens the homepage
2. **Search for Hotel** - Enters "Alexandria" as location, selects dates (1 Oct 2024 - 14 Oct 2024)
3. **Select Hotel** - Finds and clicks on "Tolip Hotel Alexandria"
4. **Verify Dates** - Asserts check-in and check-out dates are displayed correctly
5. **Configure Booking** - Selects 2 adults, 0 children, 1 room
6. **Verify Hotel Name** - Asserts hotel name is displayed on reservation page

### Test Case 2: testDateValidation
1. **Additional Date Validation** - Ensures dates are not empty and properly formatted
2. **Console Output** - Displays actual dates for verification

## Expected Results

### Successful Test Execution
- Both test cases should pass
- Browser should open and navigate through the booking flow
- Assertions should validate dates and hotel name
- Console should show test execution details

### Test Assertions
1. **Date Assertions** (Hotel Details Page):
   - Check-in date contains "October 1" or "1 Oct"
   - Check-out date contains "October 14" or "14 Oct"
   - Dates are not empty

2. **Hotel Name Assertions** (Reservation Page):
   - Hotel name contains "Tolip Hotel Alexandria" or "Tolip Hotel"
   - Hotel name is displayed in the reservation box

## Troubleshooting

### Common Issues
1. **WebDriver Issues**: WebDriverManager will automatically download ChromeDriver
2. **Element Not Found**: Increase wait times in config.properties
3. **Date Selection**: May need to adjust date selection logic based on Booking.com's current UI
4. **Hotel Selection**: Hotel name or availability may change - update test data accordingly

### Configuration
Edit `src/main/resources/config.properties`:
```properties
browser=chrome
implicit.wait=10
explicit.wait=15
base.url=https://www.booking.com
```

## Test Data
The test uses data from `src/test/resources/testdata/BookingTestData.csv`:
- Location: Alexandria
- Check-in: 1 October 2024
- Check-out: 14 October 2024
- Hotel: Tolip Hotel Alexandria

## Reports
Test results will be generated in the `target/surefire-reports/` directory after execution.
