package com.spring.tutorial.ioc.basic;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class HelloSpringTest {
    @Test
    void shouldShowOutputCorrectly() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

            ApplicationContext context =
                    new ClassPathXmlApplicationContext("com/spring/tutorial/ioc/basic/beans.xml");
            HelloSpring helloSpring = (HelloSpring) context.getBean("helloSpring");
            System.out.println(helloSpring.getMessage());
        } finally {
            System.setOut(originalOut);
        }

        String output = captured.toString(StandardCharsets.UTF_8).trim();
        assertEquals("Welcome to the tutorial", output);
    }
}
