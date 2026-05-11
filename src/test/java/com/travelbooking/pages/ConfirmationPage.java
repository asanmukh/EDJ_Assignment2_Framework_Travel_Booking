package com.travelbooking.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import org.openqa.selenium.WebElement;

public class ConfirmationPage extends PageObject {

    @FindBy(xpath = "//h1[contains(text(), 'Thank you for your purchase today!')]")
    private WebElement confirmationTitle;

    @FindBy(xpath = "//table[contains(@class, 'table')]//td[contains(., 'Confirmation')]//following-sibling::td")
    private WebElement confirmationIdElement;

    @FindBy(xpath = "//div[@id='confirmation-details']//p")
    private WebElement confirmationDetailsText;

    /**
     * Verify that confirmation page is displayed
     */
    public boolean isConfirmationPageDisplayed() {
        return confirmationTitle.isDisplayed();
    }

    /**
     * Extract the confirmation ID from the page
     * The confirmation ID is typically in format like "12345678"
     */
    public String getConfirmationId() {
        try {
            // Try multiple XPath strategies to find the confirmation ID
            String confirmationText = getDriver().findElement(
                org.openqa.selenium.By.xpath("//div[@id='confirmation-details']/p")
            ).getText();

            // Extract ID using regex - assuming format like "Confirmation ID: 123456789"
            String[] parts = confirmationText.split(":");
            if (parts.length > 1) {
                return parts[1].trim();
            }

            // Alternative: search for 8+ digit number
            String[] words = confirmationText.split("\\s+");
            for (String word : words) {
                if (word.matches("\\d{8,}")) {
                    return word;
                }
            }
        } catch (Exception e) {
            // Fallback to finding by ID attribute
            try {
                return getDriver().findElement(
                    org.openqa.selenium.By.id("confirmation-id")
                ).getText().trim();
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
        return confirmationDetailsText.getText();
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
            return getDriver().findElement(
                org.openqa.selenium.By.xpath("//table//tr[contains(td, 'Book')]//td[2]")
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

