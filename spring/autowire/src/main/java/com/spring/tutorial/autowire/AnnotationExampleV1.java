package com.spring.tutorial.autowire;

import org.springframework.beans.factory.annotation.Autowired;

// With getter and setter
public class AnnotationExampleV1 {
    @Autowired private Instrument instrument;

    public Instrument getInstrument() {
        return instrument;
    }

    public void setInstrument(Instrument instrument) {
        this.instrument = instrument;
    }

    public void playedInstrument() {
        System.out.println(instrument.sound());
    }
}
