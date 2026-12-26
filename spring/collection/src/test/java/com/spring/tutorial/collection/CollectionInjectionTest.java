package com.spring.tutorial.collection;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CollectionInjectionTest {

    @Test
    void shouldShowOutputCorrectly() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

            ApplicationContext context =
                    new ClassPathXmlApplicationContext("com/spring/tutorial/collection/beans.xml");
            CollectionInjection collection = (CollectionInjection) context.getBean("collection");
            System.out.println(collection.getIntegerList());
            System.out.println(collection.getIntegerSet());
            System.out.println(collection.getMap());
        } finally {
            System.setOut(originalOut);
        }

        String[] outputs = captured.toString(StandardCharsets.UTF_8).trim().split("\n");
        assertEquals("[10, 20, 10, 30]", outputs[0]);
        assertEquals("[10, 20, 30]", outputs[1]);
        assertEquals("{key1=value1, key2=value2, key3=value3}", outputs[2]);
    }
}