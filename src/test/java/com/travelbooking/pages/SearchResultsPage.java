package com.travelbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SearchResultsPage {

    private static final Logger logger = LogManager.getLogger(SearchResultsPage.class);
    private WebDriver driver;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Get all available flights
     */
    public List<WebElement> getAvailableFlights() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.cssSelector("table tbody tr")
        ));
        return driver.findElements(By.cssSelector("table tbody tr"));
    }

    /**
     * Find the cheapest flight and return its price
     */
    private double getCheapestFlightPrice() {
        double cheapestPrice = Double.MAX_VALUE;
        List<WebElement> flights = getAvailableFlights();

        logger.info("🔍 Analyzing " + flights.size() + " flights for cheapest price:");

        for (int i = 0; i < flights.size(); i++) {
            WebElement flight = flights.get(i);
            try {
                // Try different selectors for price column
                WebElement priceElement = null;
                String priceText = "";

                // First try td:nth-child(6) (original)
                try {
                    priceElement = flight.findElement(By.cssSelector("td:nth-child(6)"));
                    priceText = priceElement.getText().trim();
                } catch (Exception e) {
                    // If not found, try td:nth-child(7) or other variations
                    try {
                        priceElement = flight.findElement(By.cssSelector("td:nth-child(7)"));
                        priceText = priceElement.getText().trim();
                    } catch (Exception e2) {
                        logger.warn("Could not find price column for flight " + (i+1));
                        continue;
                    }
                }

                // Clean price text - remove currency symbols, spaces, etc.
                priceText = priceText.replaceAll("[^0-9.]", "");

                if (priceText.isEmpty()) {
                    logger.warn("Empty price text for flight " + (i+1));
                    continue;
                }

                double price = Double.parseDouble(priceText);
                logger.info("Flight " + (i+1) + ": $" + price);

                if (price < cheapestPrice) {
                    cheapestPrice = price;
                }

            } catch (NumberFormatException e) {
                logger.warn("Could not parse price for flight " + (i+1) + ": " + e.getMessage());
            }
        }

        logger.info("💰 Cheapest price found: $" + cheapestPrice);
        return cheapestPrice;
    }

    /**
     * Select the cheapest flight from available flights
     */
    public void selectCheapestFlight() {
        double cheapestPrice = getCheapestFlightPrice();
        List<WebElement> flights = getAvailableFlights();

        logger.info("🎯 Selecting flight with price: $" + cheapestPrice);

        for (WebElement flight : flights) {
            try {
                WebElement priceElement = null;
                String priceText = "";

                // Try to get price using same logic as above
                try {
                    priceElement = flight.findElement(By.cssSelector("td:nth-child(6)"));
                    priceText = priceElement.getText().trim();
                } catch (Exception e) {
                    try {
                        priceElement = flight.findElement(By.cssSelector("td:nth-child(7)"));
                        priceText = priceElement.getText().trim();
                    } catch (Exception e2) {
                        continue;
                    }
                }

                priceText = priceText.replaceAll("[^0-9.]", "");
                double price = Double.parseDouble(priceText);

                if (price == cheapestPrice) {
                    WebElement selectButton = flight.findElement(By.cssSelector("input[type='submit']"));
                    logger.info("✅ Clicking select button for cheapest flight");
                    selectButton.click();
                    return; // Exit after selecting
                }

            } catch (NumberFormatException e) {
                // Continue to next flight
            }
        }

        logger.error("❌ Could not find or select the cheapest flight!");
        throw new RuntimeException("Cheapest flight selection failed");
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
