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
    private static final String PRICE_SELECTOR = "td:nth-child(7)";  // Changed to index 7 for correct price column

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
     * Extract price from a flight row using consistent selector
     */
    private Double getPriceFromFlight(WebElement flight, int flightIndex) {
        try {
            WebElement priceElement = flight.findElement(By.cssSelector(PRICE_SELECTOR));
            String priceText = priceElement.getText().trim();

            // Clean price text - remove currency symbols, spaces, etc.
            priceText = priceText.replaceAll("[^0-9.]", "");

            if (priceText.isEmpty()) {
                logger.warn("Empty price text for flight " + (flightIndex + 1));
                return null;
            }

            double price = Double.parseDouble(priceText);
            return price;

        } catch (Exception e) {
            logger.warn("Could not extract price for flight " + (flightIndex + 1) + ": " + e.getMessage());
            return null;
        }
    }

    /**
     * Find the cheapest flight and return its price
     */
    private double getCheapestFlightPrice() {
        double cheapestPrice = Double.MAX_VALUE;
        List<WebElement> flights = getAvailableFlights();

        logger.info("🔍 Analyzing " + flights.size() + " flights for cheapest price:");

        for (int i = 0; i < flights.size(); i++) {
            Double price = getPriceFromFlight(flights.get(i), i);

            if (price != null) {
                logger.info("Flight " + (i + 1) + ": $" + price);
                if (price < cheapestPrice) {
                    cheapestPrice = price;
                }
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

        for (int i = 0; i < flights.size(); i++) {
            WebElement flight = flights.get(i);
            Double price = getPriceFromFlight(flight, i);

            if (price != null && price == cheapestPrice) {
                try {
                    WebElement selectButton = flight.findElement(By.cssSelector("input[type='submit']"));
                    logger.info("✅ Clicking select button for cheapest flight ($" + price + ")");
                    selectButton.click();
                    return; // Exit after selecting
                } catch (Exception e) {
                    logger.error("Failed to click select button: " + e.getMessage());
                    throw new RuntimeException("Could not click select button for cheapest flight", e);
                }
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
