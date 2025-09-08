package com.example.notifications;

public class LegacyAlertAdapter implements Notifier {
    private LegacyAlertSystem legacySystem;
    private String recipient;
    private String priority;
    
    public LegacyAlertAdapter(LegacyAlertSystem legacySystem, String recipient, String priority) {
        this.legacySystem = legacySystem;
        this.recipient = recipient;
        this.priority = priority;
    }
    
    @Override
    public void notify(String text) {
        legacySystem.sendAlert(recipient, text, priority);
    }
}