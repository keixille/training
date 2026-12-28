package com.spring.tutorial.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class AnnotationQualifierExample {
    @Autowired
    @Qualifier("piano")
    private Instrument instrument;

    public void playedInstrument() {
        System.out.println(instrument.sound());
    }
}
