package com.spring.tutorial.ioc.advanced;

public class NotificationService {
    private Sender sender;

    public void sendMessage() {
        sender.sendMessage();
    }

    public void setSender(Sender sender) {
        this.sender = sender;
    }
}
