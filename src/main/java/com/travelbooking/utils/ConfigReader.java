package com.travelbooking.utils;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    private static JsonObject testData;

    static {
        loadProperties();
        loadTestData();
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
     * Load test data from JSON file
     */
    private static void loadTestData() {
        try {
            InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config/travelBooking.json");

            if (input != null) {
                JsonParser parser = new JsonParser();
                testData = parser.parse(new InputStreamReader(input)).getAsJsonObject();
                input.close();
            } else {
                System.err.println("travelBooking.json file not found!");
            }
        } catch (IOException e) {
            System.err.println("Error loading travelBooking.json: " + e.getMessage());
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
     * Get test data value by scenario and key
     */
    public static String getTestData(String scenario, String key) {
        if (testData != null && testData.has(scenario)) {
            JsonObject scenarioData = testData.getAsJsonObject(scenario);
            if (scenarioData.has(key)) {
                return scenarioData.get(key).getAsString();
            }
        }
        return null;
    }

    /**
     * Get BlazeDemo URL
     */
    public static String getBaseUrl() {
        return getProperty("blazedemo.url", "https://blazedemo.com/");
    }

    /**
     * Get departure city for scenario
     */
    public static String getDepartureCity(String scenario) {
        return getTestData(scenario, "departureCity");
    }

    /**
     * Get destination city for scenario
     */
    public static String getDestinationCity(String scenario) {
        return getTestData(scenario, "destinationCity");
    }

    /**
     * Get passenger first name for scenario
     */
    public static String getPassengerFirstName(String scenario) {
        return getTestData(scenario, "firstName");
    }

    /**
     * Get passenger last name for scenario
     */
    public static String getPassengerLastName(String scenario) {
        return getTestData(scenario, "lastName");
    }

    /**
     * Get passenger address for scenario
     */
    public static String getPassengerAddress(String scenario) {
        return getTestData(scenario, "address");
    }

    /**
     * Get passenger city for scenario
     */
    public static String getPassengerCity(String scenario) {
        return getTestData(scenario, "city");
    }

    /**
     * Get passenger state for scenario
     */
    public static String getPassengerState(String scenario) {
        return getTestData(scenario, "state");
    }

    /**
     * Get passenger zip code for scenario
     */
    public static String getPassengerZipCode(String scenario) {
        return getTestData(scenario, "zipCode");
    }

    /**
     * Get credit card number for scenario
     */
    public static String getCreditCardNumber(String scenario) {
        return getTestData(scenario, "creditCardNumber");
    }

    /**
     * Get credit card month for scenario
     */
    public static String getCreditCardMonth(String scenario) {
        return getTestData(scenario, "creditCardMonth");
    }

    /**
     * Get credit card year for scenario
     */
    public static String getCreditCardYear(String scenario) {
        return getTestData(scenario, "creditCardYear");
    }

    /**
     * Get credit card name for scenario
     */
    public static String getCreditCardName(String scenario) {
        return getTestData(scenario, "creditCardName");
    }

    /**
     * Get browser type
     */
    public static String getBrowser() {
        return getProperty("webdriver.driver", "chrome");
    }
}
