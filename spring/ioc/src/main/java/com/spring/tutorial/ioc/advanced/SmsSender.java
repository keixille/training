package com.spring.tutorial.ioc.advanced;

public class SmsSender implements Sender {
    public void sendMessage() {
        System.out.println("Send from sms");
    }
}
