# Project Structure Documentation

## 📁 Complete Directory Layout

```
EDJ_Assignment2_Framework_Travel_Booking/
│
├── 📄 Configuration Files
│   ���── build.gradle.kts                 # Gradle build configuration with all dependencies
│   ├── settings.gradle.kts              # Gradle project settings
│   ├── .gitignore                       # Git ignore rules
│   ├── README.md                        # Main project documentation
│   └── GITHUB_SETUP.md                  # GitHub integration guide
│
├── 🔧 Gradle Wrapper
│   ├── gradlew                          # Linux/Mac Gradle wrapper
│   ├── gradlew.bat                      # Windows Gradle wrapper
│   └── gradle/wrapper/
│       ├── gradle-wrapper.jar           # Gradle wrapper JAR
│       └── gradle-wrapper.properties    # Gradle wrapper configuration
│
├── 📁 Source Code
│   └── src/
│       │
│       ├── main/java/com/travelbooking/utils/
│       │   ├── ConfigReader.java        # Reads configuration from serenity.properties
│       │   ├── FileUtil.java            # File operations for saving confirmations
│       │   └── WebDriverFactory.java    # WebDriver creation and management
│       │
│       └── test/
│           ├── java/com/travelbooking/
│           │   │
│           │   ├── pages/               # Page Object Model (POM) Classes
│           │   │   ├── HomePage.java
│           │   │   ├── SearchResultsPage.java
│           │   │   ├── PassengerDetailsPage.java
│           │   │   └── ConfirmationPage.java
│           │   │
│           │   ├── steps/               # Cucumber Step Definitions
│           │   │   └── TravelBookingSteps.java
│           │   │
│           │   └── runners/             # Test Runners
│           │       └── TestRunner.java
│           │
│           └── resources/
│               ├── serenity.properties  # Configuration for tests and browser
│               └── features/
│                   └── travelBooking.feature  # Gherkin feature file
│
├── 📁 Build Output (Generated)
│   ├── build/                           # Gradle build directory
│   ├── target/                          # Serenity reports directory
│   │   └── site/serenity/               # HTML test reports
│   └── .gradle/                         # Gradle cache
│
├── 📁 Output Files
│   └── output/
│       └── confirmations.txt            # Saved confirmation IDs
│
└── 📁 IDE Configuration
    └── .idea/                           # IntelliJ IDEA configuration
        ├── gradle.xml
        ├── misc.xml
        ├── vcs.xml
        └── .gitignore
```

---

## 📦 Dependencies Summary

### Testing & BDD Framework
- **Serenity BDD** (4.1.0) - BDD automation framework with reporting
- **Cucumber** (7.14.0) - Behavior-Driven Development with Gherkin
- **JUnit** (4.13.2) - Unit testing framework

### Web Automation
- **Selenium WebDriver** (4.15.0) - Browser automation
- **WebDriver Manager** (5.6.2) - Automatic driver management

### Logging & Utilities
- **SLF4J** (2.0.9) - Simple logging facade
- **Google Gson** (2.10.1) - JSON parsing
- **Apache Commons IO** (1.3.2) - File operations

---

## 🎯 Key Classes & Responsibilities

### Page Object Model (POM) - Test Package

#### HomePage.java
- **Location**: `src/test/java/com/travelbooking/pages/`
- **Responsibility**: Manages BlazeDemo homepage interactions
- **Key Methods**:
  - `selectDepartureCity(String city)` - Select departure from dropdown
  - `selectDestinationCity(String city)` - Select destination from dropdown
  - `clickFindFlightsButton()` - Initiate flight search
  - `isHomePageLoaded()` - Verify page is loaded

#### SearchResultsPage.java
- **Location**: `src/test/java/com/travelbooking/pages/`
- **Responsibility**: Handles flight search results page
- **Key Methods**:
  - `getAvailableFlights()` - Retrieve list of flights
  - `selectCheapestFlight()` - Find and select the cheapest option
  - `areFlightsDisplayed()` - Verify flights are shown
  - `getFlightCount()` - Get number of available flights

#### PassengerDetailsPage.java
- **Location**: `src/test/java/com/travelbooking/pages/`
- **Responsibility**: Manages passenger information form
- **Key Methods**:
  - `fillPassengerName(String name)` - Enter name
  - `fillAddress(String address)` - Enter address
  - `fillCity(String city)` - Enter city
  - `fillCreditCardDetails(...)` - Enter payment info
  - `clickPurchaseButton()` - Complete booking

#### ConfirmationPage.java
- **Location**: `src/test/java/com/travelbooking/pages/`
- **Responsibility**: Manages confirmation page interactions
- **Key Methods**:
  - `isConfirmationPageDisplayed()` - Verify confirmation page loaded
  - `getConfirmationId()` - Extract confirmation ID
  - `hasConfirmationId()` - Check if ID exists
  - `getBookingReferenceNumber()` - Get booking reference

### Step Definitions - Test Package

#### TravelBookingSteps.java
- **Location**: `src/test/java/com/travelbooking/steps/`
- **Responsibility**: Maps Gherkin steps to page object methods
- **Methods**: One for each Gherkin step in feature file
- **Uses**: All page objects, ConfigReader, FileUtil

### Test Runner - Test Package

#### TestRunner.java
- **Location**: `src/test/java/com/travelbooking/runners/`
- **Responsibility**: Configures and runs Cucumber tests
- **Configuration**:
  - Features location: `src/test/resources/features`
  - Glue path: `com.travelbooking.steps`
  - Report formats: HTML, JSON, JUnit XML
  - Tags: `@smoke` and `@critical`

### Utility Classes - Main Package

#### ConfigReader.java
- **Location**: `src/main/java/com/travelbooking/utils/`
- **Responsibility**: Reads and provides configuration values
- **Key Methods**:
  - `getBaseUrl()` - Get application URL
  - `getPassengerFirstName()` - Get test data
  - `getDepartureCity()` - Get departure city
  - Getters for all configuration properties

#### FileUtil.java
- **Location**: `src/main/java/com/travelbooking/utils/`
- **Responsibility**: File operations for confirmation IDs
- **Key Methods**:
  - `saveConfirmationId(String id, String file)` - Save to file
  - `readConfirmationIds(String file)` - Read from file
  - `getLastConfirmationId(String file)` - Get latest ID
  - `confirmationFileExists(String file)` - Check file existence

#### WebDriverFactory.java
- **Location**: `src/main/java/com/travelbooking/utils/`
- **Responsibility**: Creates and manages WebDriver instances
- **Key Methods**:
  - `createDriver(String browser)` - Create driver for browser type
  - `createChromeDriver()` - Create Chrome driver
  - `quitDriver(WebDriver driver)` - Close driver

---

## 🧪 Gherkin Feature File

### travelBooking.feature
- **Location**: `src/test/resources/features/`
- **Scenario**: "Successful flight search and booking with cheapest flight selection"
- **Tags**: `@smoke`, `@critical`
- **Steps**:
  1. Navigate to BlazeDemo homepage
  2. Select departure and destination cities
  3. Search for flights
  4. Verify flights are displayed
  5. Select cheapest flight
  6. Verify passenger details page loaded
  7. Fill passenger information
  8. Complete purchase
  9. Verify confirmation page
  10. Capture and save confirmation ID

---

## ⚙️ Configuration File

### serenity.properties
- **Location**: `src/test/resources/`
- **Key Properties**:
  - **Browser Settings**: Driver type, maximization, notifications
  - **Application URL**: https://blazedemo.com/
  - **Test Data**: Passenger details, cities, payment info
  - **Report Settings**: Encoding, logging level

---

## 🔄 Test Execution Flow

```
1. TestRunner (JUnit) starts
   ↓
2. Cucumber reads feature file (travelBooking.feature)
   ↓
3. For each Gherkin step, TravelBookingSteps creates methods
   ↓
4. Each step method uses Page Object classes
   ↓
5. Page Objects interact with WebDriver/Selenium
   ↓
6. Utility classes support operations (Config, File I/O)
   ↓
7. Test results captured and reported
   ↓
8. Confirmation IDs saved to output/confirmations.txt
   ↓
9. HTML report generated in target/site/serenity/
```

---

## 📝 Build Process

### Build Steps (Gradle)
```bash
./gradlew clean build -x test
```

1. **Clean**: Remove previous build artifacts
2. **compileJava**: Compile main source code
3. **compileTestJava**: Compile test code
4. **jar**: Create JAR file
5. **test**: Run tests (skipped with -x test flag)
6. **build**: Final build output

### Output Locations
- **Compiled Classes**: `build/classes/`
- **JAR File**: `build/libs/`
- **Test Reports**: `target/site/serenity/`
- **Confirmation Files**: `output/`

---

## 🚀 How to Run Tests

### Run All Tests
```bash
./gradlew test
```

### Run Tests with Serenity Reports
```bash
./gradlew test -Dserenity.report.encoding=utf-8
```

### Run Specific Tags
```bash
./gradlew test -Dcucumber.filter.tags="@smoke"
```

### Run from IntelliJ
1. Right-click `TestRunner.java`
2. Select "Run 'TestRunner'"
3. Or right-click `travelBooking.feature` and run directly

---

## 📊 Reports Generated

### Serenity HTML Report
- **Location**: `target/site/serenity/index.html`
- **Contents**: Test results, screenshots, detailed reporting

### Cucumber Reports
- **JSON**: `target/cucumber-reports/cucumber.json`
- **XML**: `target/cucumber-reports/cucumber.xml`

### Confirmation File
- **Location**: `output/confirmations.txt`
- **Format**: Timestamp + Confirmation ID

---

## 🔗 Class Dependencies

```
TestRunner (Entry point)
    ↓
TravelBookingSteps (Step definitions)
    ├→ HomePage (POM)
    ├→ SearchResultsPage (POM)
    ├→ PassengerDetailsPage (POM)
    ├→ ConfirmationPage (POM)
    ├→ ConfigReader (Utility)
    └→ FileUtil (Utility)

POM Classes
    └→ WebDriverFactory (via Serenity internally)
```

---

## 📋 File Size Reference

| Component | Count | Purpose |
|-----------|-------|---------|
| Page Objects | 4 | UI interaction layer |
| Step Definitions | 1 | Gherkin mapping |
| Test Runners | 1 | Test execution config |
| Utilities | 3 | Supporting functions |
| Feature Files | 1 | Test scenarios |
| Configuration | 1 | Environment settings |

---

## ✅ Validation Checklist

- ✅ All page objects created with proper locators
- ✅ All step definitions implemented
- ✅ Configuration properties defined
- ✅ Utility classes for file operations
- ✅ Test runner configured for Cucumber
- ✅ Feature file with complete scenario
- ✅ Build successful (gradle build -x test)
- ✅ Git repository initialized and first commit created
- ✅ .gitignore configured properly
- ✅ README and GitHub setup documentation provided

---

## 🎓 Best Practices Implemented

1. **POM Pattern**: All UI interactions encapsulated in page objects
2. **Separation of Concerns**: Steps, pages, and utilities separate
3. **Configuration Management**: Externalized configuration in properties file
4. **Logging**: SLF4J logging for debugging and monitoring
5. **File Operations**: Utility class for consistent file handling
6. **Error Handling**: Try-catch blocks for robustness
7. **Documentation**: Comprehensive comments in code and markdown files
8. **Version Control**: Git initialized with proper .gitignore

---

For more information, see:
- 📖 README.md - Main project documentation
- 🔗 GITHUB_SETUP.md - GitHub integration instructions

