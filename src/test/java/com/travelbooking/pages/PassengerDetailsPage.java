package com.travelbooking.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;
import org.openqa.selenium.WebElement;

public class PassengerDetailsPage extends PageObject {

    @FindBy(name = "inputName")
    private WebElement passengerNameField;

    @FindBy(name = "address")
    private WebElement addressField;

    @FindBy(name = "city")
    private WebElement cityField;

    @FindBy(name = "state")
    private WebElement stateField;

    @FindBy(name = "zipCode")
    private WebElement zipCodeField;

    @FindBy(name = "creditCardNumber")
    private WebElement creditCardField;

    @FindBy(name = "creditCardMonth")
    private WebElement creditCardMonthField;

    @FindBy(name = "creditCardYear")
    private WebElement creditCardYearField;

    @FindBy(name = "creditCardCVV")
    private WebElement creditCardCVVField;

    @FindBy(css = "input[type='submit'][value='Purchase Flight']")
    private WebElement purchaseButton;

    /**
     * Fill passenger name
     */
    public void fillPassengerName(String name) {
        passengerNameField.clear();
        passengerNameField.sendKeys(name);
    }

    /**
     * Fill address
     */
    public void fillAddress(String address) {
        addressField.clear();
        addressField.sendKeys(address);
    }

    /**
     * Fill city
     */
    public void fillCity(String city) {
        cityField.clear();
        cityField.sendKeys(city);
    }

    /**
     * Fill state
     */
    public void fillState(String state) {
        stateField.clear();
        stateField.sendKeys(state);
    }

    /**
     * Fill zip code
     */
    public void fillZipCode(String zipCode) {
        zipCodeField.clear();
        zipCodeField.sendKeys(zipCode);
    }

    /**
     * Fill credit card details
     */
    public void fillCreditCardDetails(String cardNumber, String month, String year, String cvv) {
        creditCardField.clear();
        creditCardField.sendKeys(cardNumber);

        creditCardMonthField.clear();
        creditCardMonthField.sendKeys(month);

        creditCardYearField.clear();
        creditCardYearField.sendKeys(year);

        creditCardCVVField.clear();
        creditCardCVVField.sendKeys(cvv);
    }

    /**
     * Fill all passenger and payment details
     */
    public void fillAllDetails(String name, String address, String city, String state,
                               String zipCode, String cardNumber, String month, String year, String cvv) {
        fillPassengerName(name);
        fillAddress(address);
        fillCity(city);
        fillState(state);
        fillZipCode(zipCode);
        fillCreditCardDetails(cardNumber, month, year, cvv);
    }

    /**
     * Click purchase button
     */
    public void clickPurchaseButton() {
        purchaseButton.click();
    }

    /**
     * Check if passenger details page is loaded
     */
    public boolean isPassengerDetailsPageLoaded() {
        return passengerNameField.isDisplayed();
    }
}

