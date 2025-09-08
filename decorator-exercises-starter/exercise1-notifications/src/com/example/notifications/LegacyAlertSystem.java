package com.example.notifications;

public class LegacyAlertSystem {
    public void sendAlert(String recipient, String message, String priority) {
        System.out.println("[LEGACY ALERT - " + priority + " -> " + recipient + "]: " + message);
    }
    
    public void sendBroadcast(String message) {
        System.out.println("[LEGACY BROADCAST]: " + message);
    }
}