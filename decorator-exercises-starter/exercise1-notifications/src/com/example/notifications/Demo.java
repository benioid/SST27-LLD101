package com.example.notifications;

/**
 * Starter demo that uses only the existing Email notifier.
 * TODOs guide you to add decorators and compose them.
 */
public class Demo {
    public static void main(String[] args) {
        Notifier base = new EmailNotifier("user@example.com");

        // Baseline behavior (already works)
        base.notify("Baseline email only.");

        System.out.println("\n--- Using Adapter Pattern ---");
        
        // Using Legacy Alert System via Adapter
        LegacyAlertSystem legacySystem = new LegacyAlertSystem();
        Notifier legacyAdapter = new LegacyAlertAdapter(legacySystem, "admin@company.com", "HIGH");
        legacyAdapter.notify("System maintenance scheduled");
        
        // Using Third Party Messenger via Adapter
        ThirdPartyMessenger messenger = new ThirdPartyMessenger();
        Notifier messengerAdapter = new ThirdPartyMessengerAdapter(messenger, "alerts", true);
        messengerAdapter.notify("Database backup completed");
        
        // Using different configurations
        Notifier normalPriorityAdapter = new LegacyAlertAdapter(legacySystem, "user@company.com", "LOW");
        normalPriorityAdapter.notify("Weekly report generated");
        
        Notifier slackLikeAdapter = new ThirdPartyMessengerAdapter(messenger, "general", false);
        slackLikeAdapter.notify("New feature deployed successfully");
    }
}
