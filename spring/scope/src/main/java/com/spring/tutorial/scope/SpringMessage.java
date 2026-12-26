package com.spring.tutorial.scope;

public class SpringMessage {
    private String message;

    public void setMessage(String message) {
        this.message = message;
    }

    public void getMessage() {
        System.out.println(this.message);
    }
}
