package com.example.notifications;

public class ThirdPartyMessenger {
    public void sendMessage(String channel, String content, boolean urgent) {
        String urgentFlag = urgent ? "[URGENT]" : "[NORMAL]";
        System.out.println("[3RD PARTY MESSENGER " + urgentFlag + " -> #" + channel + "]: " + content);
    }
    
    public void broadcast(String content) {
        System.out.println("[3RD PARTY BROADCAST]: " + content);
    }
}