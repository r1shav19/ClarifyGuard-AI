package com.clarifyguard.dao;

public class AnalyticsDAO {

    public void logSecurityEvent(String threatType, String location, String deviceId, String actionTaken) {
        // In a fully finished app, this would use DBConnection to run an INSERT SQL query.
        // For the hackathon demo, we will just simulate a successful database save in the console!

        System.out.println("\n[DATABASE SIMULATION] Security Event Logged Successfully!");
        System.out.println("  -> Threat: " + threatType);
        System.out.println("  -> Context: " + location + " | " + deviceId);
        System.out.println("  -> Action: " + actionTaken + "\n");
    }
}