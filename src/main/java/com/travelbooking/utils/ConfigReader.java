package com.travelbooking.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    static {
        loadProperties();
    }

    /**
     * Load properties from serenity.properties file
     */
    private static void loadProperties() {
        properties = new Properties();
        try {
            InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("serenity.properties");

            if (input != null) {
                properties.load(input);
                input.close();
            } else {
                System.err.println("serenity.properties file not found!");
            }
        } catch (IOException e) {
            System.err.println("Error loading serenity.properties: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Get property value by key
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get property value with default fallback
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get BlazeDemo URL
     */
    public static String getBaseUrl() {
        return getProperty("blazedemo.url", "https://blazedemo.com/");
    }

    /**
     * Get departure city
     */
    public static String getDepartureCity() {
        return getProperty("departure.city", "Paris");
    }

    /**
     * Get destination city
     */
    public static String getDestinationCity() {
        return getProperty("destination.city", "Buenos Aires");
    }

    /**
     * Get passenger first name
     */
    public static String getPassengerFirstName() {
        return getProperty("passenger.first.name", "John");
    }

    /**
     * Get passenger last name
     */
    public static String getPassengerLastName() {
        return getProperty("passenger.last.name", "Doe");
    }

    /**
     * Get passenger email
     */
    public static String getPassengerEmail() {
        return getProperty("passenger.email", "test@example.com");
    }

    /**
     * Get passenger address
     */
    public static String getPassengerAddress() {
        return getProperty("passenger.address", "123 Test Street");
    }

    /**
     * Get passenger city
     */
    public static String getPassengerCity() {
        return getProperty("passenger.city", "New York");
    }

    /**
     * Get passenger state
     */
    public static String getPassengerState() {
        return getProperty("passenger.state", "NY");
    }

    /**
     * Get passenger zip code
     */
    public static String getPassengerZipCode() {
        return getProperty("passenger.zipcode", "10001");
    }

    /**
     * Get browser type
     */
    public static String getBrowser() {
        return getProperty("webdriver.driver", "chrome");
    }
}

