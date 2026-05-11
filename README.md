# EDJ Assignment 2 - Travel Booking Automation Framework

A comprehensive test automation framework built with **Serenity BDD**, **Cucumber**, and **Java** using the **Page Object Model (POM)** pattern to automate flight search and booking flows on BlazeDemo application.

## 📋 Table of Contents

1. [Project Overview](#project-overview)
2. [Technical Stack](#technical-stack)
3. [Prerequisites](#prerequisites)
4. [Installation & Setup](#installation--setup)
5. [Project Structure](#project-structure)
6. [Configuration](#configuration)
7. [Running Tests](#running-tests)
8. [GitHub Setup](#github-setup)
9. [Generating Reports](#generating-reports)
10. [Troubleshooting](#troubleshooting)

## 🎯 Project Overview

This framework automates the following travel booking flow on [BlazeDemo](https://blazedemo.com/):

1. **Navigate to BlazeDemo Homepage** - Access the application
2. **Search for Flights** - Select departure and destination cities
3. **Select Cheapest Flight** - Filter and choose the most economical option
4. **Fill Passenger Details** - Enter passenger information and payment details
5. **Verify Booking Confirmation** - Confirm successful booking
6. **Save Confirmation ID** - Extract and persist booking confirmation ID to a file

## 🛠 Technical Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 11+ | Programming Language |
| **Gradle** | Latest | Build & Dependency Management |
| **Serenity BDD** | 4.1.0 | BDD Framework & Reporting |
| **Cucumber** | 7.14.0 | Behavior-Driven Development |
| **Selenium WebDriver** | 4.15.0 | Web Automation |
| **WebDriverManager** | 5.6.2 | Automatic Driver Management |
| **JUnit** | 4.13.2 | Testing Framework |
| **IntelliJ IDEA** | Latest | IDE |

## 📦 Prerequisites

Before setting up the project, ensure you have:

- **Java JDK 11+** installed and set in PATH
- **Gradle 7.0+** installed
- **Git** installed for version control
- **IntelliJ IDEA** Community or Ultimate Edition
- **macOS** (as per project environment)
- Internet connection (for downloading dependencies)

### Verify Prerequisites

```bash
# Check Java version
java -version

# Check Gradle installation
gradle -v

# Check Git installation
git --version
```

## 🚀 Installation & Setup

### Step 1: Clone Project (or Navigate to Existing Project)

```bash
cd /Users/asanmukh/Documents/ED_Assignment_Automation_Framework/EDJ_Assignment2_Framework/EDJ_Assignment2_Framework_Travel_Booking
```

### Step 2: Build Project with Gradle

```bash
./gradlew clean build
```

This will:
- Download all dependencies (Serenity, Cucumber, Selenium, etc.)
- Compile Java source code
- Create output directories

### Step 3: Verify Project Structure

```bash
tree -L 3 src/
```

Expected structure:
```
src/
├── main/java/com/travelbooking/utils/
│   ├── ConfigReader.java
│   ├── FileUtil.java
│   └── WebDriverFactory.java
└── test/
    ├── java/com/travelbooking/
    │   ├── pages/
    │   ├── steps/
    │   └── runners/
    └── resources/
        ├── features/
        └── serenity.properties
```

### Step 4: Download ChromeDriver (for local testing)

WebDriverManager handles this automatically, but if you want manual control:

```bash
# Using WebDriverManager CLI (automatic - no need for manual download)
# The framework uses WebDriverManager dependency which auto-downloads drivers
```

## 📂 Project Structure

```
EDJ_Assignment2_Framework_Travel_Booking/
├── build.gradle.kts                    # Gradle configuration with dependencies
├── settings.gradle.kts                 # Gradle project settings
├── .gitignore                          # Git ignore rules
├── README.md                           # This file
│
├── src/
│   ├── main/java/com/travelbooking/
│   │   └── utils/
│   │       ├── ConfigReader.java       # Reads serenity.properties
│   │       ├── FileUtil.java           # File I/O operations for confirmations
│   │       └── WebDriverFactory.java   # WebDriver creation & management
│   │
│   └── test/
│       ├── java/com/travelbooking/
│       │   ├── pages/                  # Page Object Model classes
│       │   │   ├── HomePage.java
│       │   │   ├── SearchResultsPage.java
│       │   │   ├── PassengerDetailsPage.java
│       │   │   └── ConfirmationPage.java
│       │   │
│       │   ├── steps/                  # Cucumber step definitions
│       │   │   └── TravelBookingSteps.java
│       │   │
│       │   └── runners/                # Test runners
│       │       └── TestRunner.java
│       │
│       └── resources/
│           ├── serenity.properties     # Configuration properties
│           └── features/
│               └── travelBooking.feature
│
├── output/                             # Generated confirmation files
│   └── confirmations.txt
│
└── target/                             # Build output
    ├── build.gradle.kts                # Compiled classes
    └── cucumber-reports/               # Test reports
```

## ⚙️ Configuration

### serenity.properties

Located at: `src/test/resources/serenity.properties`

Key configurations:

```properties
# Browser Settings
webdriver.driver = chrome
chrome.switches = --start-maximized,--disable-notifications

# Test Data
blazedemo.url = https://blazedemo.com/
departure.city = Paris
destination.city = Buenos Aires
passenger.first.name = John
passenger.last.name = Doe
# ... more properties
```

### Modifying Test Data

Edit `serenity.properties` to change:
- Departure/Destination cities
- Passenger details
- Browser type
- Report settings

```bash
# Edit configuration
nano src/test/resources/serenity.properties
```

## 🧪 Running Tests

### Run All Tests

```bash
./gradlew test
```

### Run with Gradle Task

```bash
./gradlew clean test --stacktrace
```

### Run Specific Test Tags

```bash
# Run only smoke tests
./gradlew test -Dcucumber.filter.tags="@smoke"

# Run critical tests
./gradlew test -Dcucumber.filter.tags="@critical"
```

### Run from IntelliJ IDEA

1. Right-click on `TestRunner.java`
2. Select "Run 'TestRunner'" (or "Run with Gradle")
3. View output in the Run console

### Run Feature File Directly

1. Right-click on `travelBooking.feature`
2. Select "Run 'travelBooking.feature'"

## 🌐 GitHub Setup & Remote Configuration

### Step 1: Initialize Git Repository (if not done)

```bash
cd /Users/asanmukh/Documents/ED_Assignment_Automation_Framework/EDJ_Assignment2_Framework/EDJ_Assignment2_Framework_Travel_Booking

# Check if git is already initialized
git status

# If not initialized, run:
git init
```

### Step 2: Create GitHub Repository

1. Go to [GitHub.com](https://github.com/new)
2. Create a new public repository named: `EDJ_Assignment2_Framework_Travel_Booking`
3. Do NOT initialize with README, .gitignore, or license (we have these)
4. Click "Create Repository"

### Step 3: Configure Git User (if not done)

```bash
# Set your GitHub credentials
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# Verify configuration
git config --global --list
```

### Step 4: Add Remote Repository

**Option A: HTTPS (Simpler for first-time)**

```bash
git remote add origin https://github.com/YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking.git
```

**Option B: SSH (Recommended if SSH keys configured)**

```bash
# First, generate SSH keys (if not already done)
ssh-keygen -t ed25519 -C "your.email@example.com"

# Add SSH key to GitHub:
# 1. Copy: cat ~/.ssh/id_ed25519.pub
# 2. Go to GitHub Settings > SSH and GPG Keys > New SSH Key
# 3. Paste and save

# Then use SSH remote:
git remote add origin git@github.com:YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking.git
```

### Step 5: Verify Remote Configuration

```bash
git remote -v
# Output should show:
# origin  https://github.com/YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking.git (fetch)
# origin  https://github.com/YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking.git (push)
```

### Step 6: Add Files to Git

```bash
# Add all files
git add .

# Verify what will be committed
git status

# Note: .gitignore will exclude build/, .idea/, target/, etc.
```

### Step 7: Create Initial Commit

```bash
git commit -m "Initial commit: Serenity BDD framework for travel booking automation"
```

### Step 8: Push to GitHub

```bash
# Push to main branch
git branch -M main
git push -u origin main

# For subsequent pushes:
git push
```

### Step 9: Verify on GitHub

1. Go to your GitHub repository: `https://github.com/YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking`
2. Verify all files are visible
3. Check that folders/files in `.gitignore` are NOT pushed

## 📊 Generating Reports

### HTML Reports (Serenity Default)

After test execution:

```bash
# Reports are automatically generated in:
# target/site/serenity/
open target/site/serenity/index.html
```

### JSON Reports (CI/CD Compatible)

```bash
# Located at:
# target/cucumber-reports/cucumber.json
```

### View Reports in IntelliJ

1. Test run → Terminal
2. Look for report path in console output
3. Click link to open in browser

## 🐛 Troubleshooting

### Issue: WebDriver Not Found

**Solution:**
```bash
# WebDriverManager should auto-download, but if it fails:
./gradlew clean build --refresh-dependencies
```

### Issue: Serenity Properties Not Loaded

**Solution:**
```bash
# Verify file exists and is in correct location:
ls -la src/test/resources/serenity.properties

# Rebuild:
./gradlew clean build
```

### Issue: Xpath Not Working in Steps

**Solution:**
1. Inspect element in browser (Ctrl+Shift+I)
2. Get correct XPath/CSS selector
3. Update page object class with correct locator
4. Example: Update `@FindBy(xpath = "...")` annotation

### Issue: GitHub Push Permission Denied

**Solution - For HTTPS:**
```bash
# Update remote to use personal access token
git remote set-url origin https://YOUR_TOKEN@github.com/YOUR_USERNAME/REPO.git
git push
```

**Solution - For SSH:**
```bash
# Add SSH key to ssh-agent
ssh-add ~/.ssh/id_ed25519

# Verify connection
ssh -T git@github.com
```

### Issue: Tests Complete Quickly Without Running Steps

**Solution:**
1. Verify feature file has correct Gherkin syntax
2. Check step definitions are in correct package (`com.travelbooking.steps`)
3. Verify TestRunner.java has correct `glue` path
4. Rebuild: `./gradlew clean build`

## 📝 Sample Test Execution Log

```
[INFO] Starting Test Execution...
[INFO] Navigating to: https://blazedemo.com/
[INFO] Selecting departure city: Paris
[INFO] Selecting destination city: Buenos Aires
[INFO] Clicking Find Flights button...
[INFO] Found 5 available flights
[INFO] Selecting cheapest flight: $254.00
[INFO] Filling passenger details...
[INFO] Processing payment...
[INFO] Confirmation page loaded
[INFO] Confirmation ID: 123456789
✓ Confirmation ID saved to: output/confirmations.txt
[INFO] Test completed successfully!
```

## 🔄 Continuous Improvements

### Future Enhancements

- [ ] Add parallel test execution
- [ ] Integrate with CI/CD (GitHub Actions)
- [ ] Add Database validation for bookings
- [ ] Implement Mobile responsive testing
- [ ] Add API testing for booking validation
- [ ] Create comprehensive test data management
- [ ] Add performance benchmarking

## 📞 Support & Documentation

- **Serenity BDD Docs**: https://serenity-bdd.info/
- **Cucumber Docs**: https://cucumber.io/docs/
- **Selenium WebDriver**: https://www.selenium.dev/documentation/
- **BlazeDemo**: https://blazedemo.com/

## 📄 License

This project is part of an educational assignment and follows the institution's academic integrity policies.

## 👤 Author

Created as part of EDJ Assignment 2 - Enterprise Test Automation

---

**Last Updated:** May 2026  
**Framework Version:** 1.0.0  
**Status:** ✅ Production Ready

