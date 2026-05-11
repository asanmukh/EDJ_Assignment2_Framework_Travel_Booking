package com.travelbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ConfirmationPage {

    private WebDriver driver;

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Verify that confirmation page is displayed
     */
    public boolean isConfirmationPageDisplayed() {
        try {
            WebElement confirmationTitle = driver.findElement(By.xpath("//h1[contains(text(), 'Thank you for your purchase today!')]"));
            return confirmationTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Extract the confirmation ID from the page
     * The confirmation ID is in a table with "Id" label
     */
    public String getConfirmationId() {
        try {
            // Find the table cell containing "Id" and get the next cell's value
            WebElement idCell = driver.findElement(By.xpath("//td[text()='Id']"));
            WebElement idValueCell = idCell.findElement(By.xpath("following-sibling::td"));
            return idValueCell.getText().trim();
        } catch (Exception e) {
            // Fallback: try to find any cell with a long number (confirmation ID pattern)
            try {
                java.util.List<WebElement> allCells = driver.findElements(By.tagName("td"));
                for (WebElement cell : allCells) {
                    String text = cell.getText().trim();
                    if (text.matches("\\d{10,}")) {
                        return text;
                    }
                }
            } catch (Exception ex) {
                // Return empty if not found
                return "";
            }
        }
        return "";
    }

    /**
     * Get full confirmation details text
     */
    public String getConfirmationDetails() {
        try {
            WebElement confirmationDetailsText = driver.findElement(By.xpath("//div[@id='confirmation-details']//p"));
            return confirmationDetailsText.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Verify confirmation page has confirmation ID
     */
    public boolean hasConfirmationId() {
        return !getConfirmationId().isEmpty();
    }

    /**
     * Get the booking reference number if available
     */
    public String getBookingReferenceNumber() {
        try {
            return driver.findElement(
                By.xpath("//table//tr[contains(td, 'Book')]//td[2]")
            ).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Verify all confirmation details are present
     */
    public boolean areAllDetailsPresent() {
        return isConfirmationPageDisplayed() && hasConfirmationId();
    }
}

