package com.travelbooking.steps;

import com.travelbooking.pages.HomePage;
import com.travelbooking.pages.SearchResultsPage;
import com.travelbooking.pages.PassengerDetailsPage;
import com.travelbooking.pages.ConfirmationPage;
import com.travelbooking.utils.ConfigReader;
import com.travelbooking.utils.FileUtil;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TravelBookingSteps {

    private static final Logger logger = LoggerFactory.getLogger(TravelBookingSteps.class);

    private HomePage homePage;
    private SearchResultsPage searchResultsPage;
    private PassengerDetailsPage passengerDetailsPage;
    private ConfirmationPage confirmationPage;

    @Before
    public void setUp() {
        homePage = new HomePage();
        searchResultsPage = new SearchResultsPage();
        passengerDetailsPage = new PassengerDetailsPage();
        confirmationPage = new ConfirmationPage();
        logger.info("✓ Test Setup: Initializing page objects");
    }

    @After
    public void tearDown() {
        logger.info("✓ Test Teardown: Closing test session");
    }

    // Step Definitions

    @Given("User navigates to BlazeDemo homepage")
    public void userNavigatesToBlazeDemoHomepage() {
        String baseUrl = ConfigReader.getBaseUrl();
        homePage.open(baseUrl);

        Assert.assertTrue("Homepage should be loaded", homePage.isHomePageLoaded());
        logger.info("✓ Navigated to: " + baseUrl);
    }

    @When("User selects departure city {string} and destination city {string}")
    public void userSelectsDepartureCityAndDestinationCity(String departureCity, String destinationCity) {
        homePage.selectDepartureCity(departureCity);
        homePage.selectDestinationCity(destinationCity);
        logger.info("✓ Departure: " + departureCity + ", Destination: " + destinationCity);
    }

    @When("User searches for available flights")
    public void userSearchesForAvailableFlights() {
        homePage.clickFindFlightsButton();

        // Wait for search results page to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.info("✓ Clicked Find Flights button");
    }

    @Then("User should see list of available flights")
    public void userShouldSeeListOfAvailableFlights() {
        Assert.assertTrue("Flights should be displayed", searchResultsPage.areFlightsDisplayed());
        int flightCount = searchResultsPage.getFlightCount();
        logger.info("✓ Found " + flightCount + " available flights");
    }

    @When("User selects the cheapest flight from the results")
    public void userSelectsTheCheapestFlightFromResults() {
        searchResultsPage.selectCheapestFlight();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.info("✓ Cheapest flight selected");
    }

    @Then("User should be navigated to flight details page")
    public void userShouldBeNavigatedToFlightDetailsPage() {
        Assert.assertTrue("Passenger details page should be loaded",
                passengerDetailsPage.isPassengerDetailsPageLoaded());
        logger.info("✓ Passenger details page loaded");
    }

    @When("User fills passenger details with first name {string} and last name {string}")
    public void userFillsPassengerDetailsWithFirstNameAndLastName(String firstName, String lastName) {
        String fullName = firstName + " " + lastName;
        passengerDetailsPage.fillPassengerName(fullName);
        logger.info("✓ Filled passenger name: " + fullName);
    }

    @When("User fills additional passenger information")
    public void userFillsAdditionalPassengerInformation() {
        String address = ConfigReader.getPassengerAddress();
        String city = ConfigReader.getPassengerCity();
        String state = ConfigReader.getPassengerState();
        String zipCode = ConfigReader.getPassengerZipCode();

        passengerDetailsPage.fillAddress(address);
        passengerDetailsPage.fillCity(city);
        passengerDetailsPage.fillState(state);
        passengerDetailsPage.fillZipCode(zipCode);

        // Fill dummy credit card details (BlazeDemo doesn't validate these)
        passengerDetailsPage.fillCreditCardDetails("4532111111111111", "12", "2025", "123");

        logger.info("✓ Filled passenger info - Address: " + address + ", City: " + city);
    }

    @When("User completes the purchase")
    public void userCompletesThePurchase() {
        passengerDetailsPage.clickPurchaseButton();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.info("✓ Purchase completed");
    }

    @Then("Booking confirmation page should be displayed")
    public void bookingConfirmationPageShouldBeDisplayed() {
        Assert.assertTrue("Confirmation page should be displayed",
                confirmationPage.isConfirmationPageDisplayed());
        logger.info("✓ Booking confirmation page displayed");
    }

    @Then("User should see a confirmation ID")
    public void userShouldSeeAConfirmationID() {
        Assert.assertTrue("Confirmation ID should be present",
                confirmationPage.hasConfirmationId());

        String confirmationId = confirmationPage.getConfirmationId();
        logger.info("✓ Confirmation ID: " + confirmationId);
    }

    @When("User captures and saves the confirmation ID to file")
    public void userCapturesAndSavesTheConfirmationIDToFile() {
        String confirmationId = confirmationPage.getConfirmationId();
        FileUtil.saveConfirmationId(confirmationId, "confirmations.txt");
        logger.info("✓ Confirmation ID saved to file");
    }

    @Then("Confirmation ID should be successfully saved to {string}")
    public void confirmationIDShouldBeSuccessfullySavedToFile(String fileName) {
        Assert.assertTrue("Confirmation file should exist", FileUtil.confirmationFileExists(fileName));

        String lastConfirmationId = FileUtil.getLastConfirmationId(fileName);
        Assert.assertFalse("Confirmation ID should not be empty", lastConfirmationId.isEmpty());

        logger.info("✓ Confirmation ID saved to: " + fileName);
        logger.info("✓ Last Confirmation ID: " + lastConfirmationId);
    }
}



