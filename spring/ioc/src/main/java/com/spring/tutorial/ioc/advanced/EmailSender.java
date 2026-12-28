package com.spring.tutorial.ioc.advanced;

public class EmailSender implements Sender {
    public void sendMessage() {
        System.out.println("Send from email");
    }
}
