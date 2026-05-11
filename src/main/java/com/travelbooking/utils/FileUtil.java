package com.travelbooking.utils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileUtil {

    /**
     * Write confirmation ID to file
     */
    public static void saveConfirmationId(String confirmationId, String fileName) {
        try {
            String projectRoot = System.getProperty("user.dir");
            String outputPath = projectRoot + File.separator + "output";

            // Create output directory if it doesn't exist
            Files.createDirectories(Paths.get(outputPath));

            String filePath = outputPath + File.separator + fileName;

            // Create timestamp for logging
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timestamp = now.format(formatter);

            // Append confirmation ID with timestamp
            String content = String.format("[%s] Confirmation ID: %s%n", timestamp, confirmationId);

            Files.write(
                Paths.get(filePath),
                content.getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

            System.out.println("✓ Confirmation ID saved successfully: " + filePath);
        } catch (IOException e) {
            System.err.println("✗ Error saving confirmation ID: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Read all confirmation IDs from file
     */
    public static String readConfirmationIds(String fileName) {
        try {
            String projectRoot = System.getProperty("user.dir");
            String filePath = projectRoot + File.separator + "output" + File.separator + fileName;

            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (IOException e) {
            System.err.println("Error reading confirmation IDs: " + e.getMessage());
            return "";
        }
    }

    /**
     * Check if confirmation file exists
     */
    public static boolean confirmationFileExists(String fileName) {
        String projectRoot = System.getProperty("user.dir");
        String filePath = projectRoot + File.separator + "output" + File.separator + fileName;
        return Files.exists(Paths.get(filePath));
    }

    /**
     * Clear confirmation file (for test cleanup)
     */
    public static void clearConfirmationFile(String fileName) {
        try {
            String projectRoot = System.getProperty("user.dir");
            String filePath = projectRoot + File.separator + "output" + File.separator + fileName;

            if (Files.exists(Paths.get(filePath))) {
                Files.write(Paths.get(filePath), new byte[0]);
            }
        } catch (IOException e) {
            System.err.println("Error clearing confirmation file: " + e.getMessage());
        }
    }

    /**
     * Get the last confirmation ID from file
     */
    public static String getLastConfirmationId(String fileName) {
        try {
            String content = readConfirmationIds(fileName);
            String[] lines = content.split("\n");

            if (lines.length > 0) {
                String lastLine = lines[lines.length - 1].trim();
                if (!lastLine.isEmpty()) {
                    String[] parts = lastLine.split("Confirmation ID: ");
                    if (parts.length > 1) {
                        return parts[1].trim();
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading last confirmation ID: " + e.getMessage());
        }
        return "";
    }
}

