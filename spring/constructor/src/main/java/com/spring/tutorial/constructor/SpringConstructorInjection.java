package com.spring.tutorial.constructor;

public class SpringConstructorInjection {
    private final int id;
    private final String name;

    public SpringConstructorInjection(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void showValues() {
        System.out.println("Name is " + this.name + " id is " + this.id);
    }
}
