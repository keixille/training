package com.spring.tutorial.autowire;

import org.springframework.beans.factory.annotation.Autowired;

// Without getter and setter
public class AnnotationExampleV2 {
    @Autowired private Instrument instrument;

    public void playedInstrument() {
        System.out.println(instrument.sound());
    }
}
