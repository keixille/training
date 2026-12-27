package com.spring.tutorial.autowire;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AutowireTest {

    @Test
    void shouldShowOutputCorrectly() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

            ApplicationContext context =
                    new ClassPathXmlApplicationContext("com/spring/tutorial/autowire/beans-by-name.xml");
            PlayInstrument collection = (PlayInstrument) context.getBean("playInstrument");
            collection.playedInstrument();
        } finally {
            System.setOut(originalOut);
        }

        String output = captured.toString(StandardCharsets.UTF_8).trim();
        assertEquals("Inside Piano", output);
    }
}