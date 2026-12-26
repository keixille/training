package com.spring.tutorial.ioc.advanced;

public class EmailSender extends Sender {
  void sendMessage() {
    System.out.println("Send from email");
  }
}
