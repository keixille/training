package com.spring.tutorial.autowire;

import org.springframework.beans.factory.annotation.Autowired;

public class AnnotationExample {
    @Autowired private Instrument instrument;

    //
    //  public Instrument getInstrument() {
    //    return instrument;
    //  }

    //  public void setInstrument(Instrument instrument) {
    //    this.instrument = instrument;
    //  }

    public void playedInstrument() {
        System.out.println(instrument.sound());
    }
}
