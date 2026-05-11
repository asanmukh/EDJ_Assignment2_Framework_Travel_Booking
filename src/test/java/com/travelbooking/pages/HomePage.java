package com.travelbooking.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends PageObject {

    @FindBy(name = "fromPort")
    private WebElement departureDropdown;

    @FindBy(name = "toPort")
    private WebElement destinationDropdown;

    @FindBy(css = "input[type='submit']")
    private WebElement findFlightsButton;

    /**
     * Select departure city from dropdown
     */
    public void selectDepartureCity(String city) {
        Select select = new Select(departureDropdown);
        select.selectByValue(city);
    }

    /**
     * Select destination city from dropdown
     */
    public void selectDestinationCity(String city) {
        Select select = new Select(destinationDropdown);
        select.selectByValue(city);
    }

    /**
     * Click on Find Flights button
     */
    public void clickFindFlightsButton() {
        findFlightsButton.click();
    }

    /**
     * Search for flights with departure and destination cities
     */
    public void searchFlights(String departure, String destination) {
        selectDepartureCity(departure);
        selectDestinationCity(destination);
        clickFindFlightsButton();
    }

    /**
     * Verify homepage is loaded
     */
    public boolean isHomePageLoaded() {
        return departureDropdown.isDisplayed() && destinationDropdown.isDisplayed();
    }
}

