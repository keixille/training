package com.spring.tutorial.autowire;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class AutowireTest {

    @Test
    void shouldShowOutputCorrectlyWhenAutowireByName() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

            ApplicationContext context =
                    new ClassPathXmlApplicationContext(
                            "com/spring/tutorial/autowire/beans-by-name.xml");
            PlayInstrument playInstrument = (PlayInstrument) context.getBean("playInstrument");
            playInstrument.playedInstrument();
        } finally {
            System.setOut(originalOut);
        }

        String output = captured.toString(StandardCharsets.UTF_8).trim();
        assertEquals("Inside Piano", output);
    }

    @Test
    void shouldShowOutputCorrectlyWhenAutowireByType() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

            ApplicationContext context =
                    new ClassPathXmlApplicationContext(
                            "com/spring/tutorial/autowire/beans-by-type.xml");
            PlayInstrument playInstrument = (PlayInstrument) context.getBean("playInstrument");
            playInstrument.playedInstrument();
        } finally {
            System.setOut(originalOut);
        }

        String output = captured.toString(StandardCharsets.UTF_8).trim();
        assertEquals("Inside Drum", output);
    }

    @Test
    void shouldShowOutputCorrectlyWhenAutowireAnnotation() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

            ApplicationContext context =
                    new ClassPathXmlApplicationContext(
                            "com/spring/tutorial/autowire/beans-by-annotation.xml");
            AnnotationExample annotation = (AnnotationExample) context.getBean("annotation");
            annotation.playedInstrument();
        } finally {
            System.setOut(originalOut);
        }

        String output = captured.toString(StandardCharsets.UTF_8).trim();
        assertEquals("Inside Drum", output);
    }
}
