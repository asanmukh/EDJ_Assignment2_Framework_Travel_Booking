package com.travelbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Open the homepage
     */
    public void open(String url) {
        driver.get(url);
    }

    /**
     * Select departure city from dropdown
     */
    public void selectDepartureCity(String city) {
        WebElement departureDropdown = driver.findElement(By.name("fromPort"));
        Select select = new Select(departureDropdown);
        select.selectByValue(city);
    }

    /**
     * Select destination city from dropdown
     */
    public void selectDestinationCity(String city) {
        WebElement destinationDropdown = driver.findElement(By.name("toPort"));
        Select select = new Select(destinationDropdown);
        select.selectByValue(city);
    }

    /**
     * Click on Find Flights button
     */
    public void clickFindFlightsButton() {
        WebElement findFlightsButton = driver.findElement(By.cssSelector("input[type='submit']"));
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
        try {
            WebElement departureDropdown = driver.findElement(By.name("fromPort"));
            WebElement destinationDropdown = driver.findElement(By.name("toPort"));
            return departureDropdown.isDisplayed() && destinationDropdown.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

