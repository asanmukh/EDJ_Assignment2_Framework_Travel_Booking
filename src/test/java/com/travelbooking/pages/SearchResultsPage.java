package com.travelbooking.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class SearchResultsPage extends PageObject {

    @FindBy(css = "table tbody tr")
    private List<WebElement> flightRows;

    @FindBy(css = "table tbody tr td:nth-child(6) button")
    private List<WebElement> selectButtons;

    /**
     * Get all available flights
     */
    public List<WebElement> getAvailableFlights() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            org.openqa.selenium.By.cssSelector("table tbody tr")
        ));
        return flightRows;
    }

    /**
     * Find the cheapest flight and return its price
     */
    private double getCheapestFlightPrice() {
        double cheapestPrice = Double.MAX_VALUE;
        List<WebElement> flights = getAvailableFlights();

        for (WebElement flight : flights) {
            String priceText = flight.findElement(
                org.openqa.selenium.By.cssSelector("td:nth-child(6)")
            ).getText().replaceAll("[^0-9.]", "");
            try {
                double price = Double.parseDouble(priceText);
                if (price < cheapestPrice) {
                    cheapestPrice = price;
                }
            } catch (NumberFormatException e) {
                // Skip if price cannot be parsed
            }
        }
        return cheapestPrice;
    }

    /**
     * Select the cheapest flight from available flights
     */
    public void selectCheapestFlight() {
        double cheapestPrice = getCheapestFlightPrice();
        List<WebElement> flights = getAvailableFlights();

        for (int i = 0; i < flights.size(); i++) {
            String priceText = flights.get(i).findElement(
                org.openqa.selenium.By.cssSelector("td:nth-child(6)")
            ).getText().replaceAll("[^0-9.]", "");

            try {
                if (Double.parseDouble(priceText) == cheapestPrice) {
                    selectButtons.get(i).click();
                    break;
                }
            } catch (NumberFormatException e) {
                // Continue to next flight
            }
        }
    }

    /**
     * Check if flights are displayed
     */
    public boolean areFlightsDisplayed() {
        return !getAvailableFlights().isEmpty();
    }

    /**
     * Get number of available flights
     */
    public int getFlightCount() {
        return getAvailableFlights().size();
    }
}

