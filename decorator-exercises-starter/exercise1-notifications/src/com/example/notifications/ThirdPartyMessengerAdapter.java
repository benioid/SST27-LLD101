package com.example.notifications;

public class ThirdPartyMessengerAdapter implements Notifier {
    private ThirdPartyMessenger messenger;
    private String channel;
    private boolean urgent;
    
    public ThirdPartyMessengerAdapter(ThirdPartyMessenger messenger, String channel, boolean urgent) {
        this.messenger = messenger;
        this.channel = channel;
        this.urgent = urgent;
    }
    
    @Override
    public void notify(String text) {
        messenger.sendMessage(channel, text, urgent);
    }
}