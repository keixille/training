package com.spring.tutorial.autowire;

public class PlayInstrument {
    private Instrument instrument;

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
