package com.spring.tutorial.lifecycle;

public class LifecycleExample {
    public void onInitialization() {
        System.out.println("Init method called!");
    }

    public void onDestroy() {
        System.out.println("Destroy method called!");
    }
}
