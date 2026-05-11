package com.travelbooking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PassengerDetailsPage {

    private WebDriver driver;

    public PassengerDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Fill passenger name
     */
    public void fillPassengerName(String name) {
        WebElement passengerNameField = driver.findElement(By.id("inputName"));
        passengerNameField.clear();
        passengerNameField.sendKeys(name);
    }

    /**
     * Fill address
     */
    public void fillAddress(String address) {
        WebElement addressField = driver.findElement(By.id("address"));
        addressField.clear();
        addressField.sendKeys(address);
    }

    /**
     * Fill city
     */
    public void fillCity(String city) {
        WebElement cityField = driver.findElement(By.id("city"));
        cityField.clear();
        cityField.sendKeys(city);
    }

    /**
     * Fill state
     */
    public void fillState(String state) {
        WebElement stateField = driver.findElement(By.id("state"));
        stateField.clear();
        stateField.sendKeys(state);
    }

    /**
     * Fill zip code
     */
    public void fillZipCode(String zipCode) {
        WebElement zipCodeField = driver.findElement(By.id("zipCode"));
        zipCodeField.clear();
        zipCodeField.sendKeys(zipCode);
    }

    /**
     * Fill credit card details
     */
    public void fillCreditCardDetails(String cardNumber, String month, String year, String nameOnCard) {
        WebElement creditCardField = driver.findElement(By.id("creditCardNumber"));
        WebElement creditCardMonthField = driver.findElement(By.id("creditCardMonth"));
        WebElement creditCardYearField = driver.findElement(By.id("creditCardYear"));
        WebElement nameOnCardField = driver.findElement(By.id("nameOnCard"));

        creditCardField.clear();
        creditCardField.sendKeys(cardNumber);

        creditCardMonthField.clear();
        creditCardMonthField.sendKeys(month);

        creditCardYearField.clear();
        creditCardYearField.sendKeys(year);

        nameOnCardField.clear();
        nameOnCardField.sendKeys(nameOnCard);
    }

    /**
     * Fill all passenger and payment details
     */
    public void fillAllDetails(String name, String address, String city, String state,
                               String zipCode, String cardNumber, String month, String year, String nameOnCard) {
        fillPassengerName(name);
        fillAddress(address);
        fillCity(city);
        fillState(state);
        fillZipCode(zipCode);
        fillCreditCardDetails(cardNumber, month, year, nameOnCard);
    }

    /**
     * Click purchase button
     */
    public void clickPurchaseButton() {
        WebElement purchaseButton = driver.findElement(By.cssSelector("input[type='submit'][value='Purchase Flight']"));
        purchaseButton.click();
    }

    /**
     * Check if passenger details page is loaded
     */
    public boolean isPassengerDetailsPageLoaded() {
        try {
            WebElement passengerNameField = driver.findElement(By.id("inputName"));
            return passengerNameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

