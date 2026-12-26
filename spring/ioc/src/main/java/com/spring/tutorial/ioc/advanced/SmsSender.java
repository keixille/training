package com.spring.tutorial.ioc.advanced;

public class SmsSender extends Sender {
  void sendMessage() {
    System.out.println("Send from sms");
  }
}
