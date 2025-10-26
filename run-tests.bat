@echo off
echo Starting Booking.com Test Suite...
echo.

echo Step 1: Compiling project...
call mvn compile
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Step 2: Generating Excel test data...
call mvn exec:java -Dexec.mainClass="org.example.TestRunner"
if %errorlevel% neq 0 (
    echo Excel generation failed!
    pause
    exit /b 1
)

echo.
echo Step 3: Running tests...
call mvn test
if %errorlevel% neq 0 (
    echo Tests failed!
    pause
    exit /b 1
)

echo.
echo All tests completed successfully!
echo Check target/surefire-reports/ for detailed results.
pause
