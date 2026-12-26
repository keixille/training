package com.spring.tutorial.constructor;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConstructorExampleTest {
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void shouldShowValuesCorrectly() {
        ConstructorExample cExample = new ConstructorExample(10, "Mike");
        cExample.showValues();

        assertEquals(
                "Name is Mike id is 10" + System.lineSeparator(),
                outputStream.toString()
        );
    }
}
