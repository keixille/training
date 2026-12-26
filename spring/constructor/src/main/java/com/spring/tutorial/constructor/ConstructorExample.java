package com.spring.tutorial.constructor;

public class ConstructorExample {
    private final int id;
    private final String name;

    public ConstructorExample(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void showValues() {
        System.out.println("Name is " + this.name + " id is " + this.id);
    }
}
