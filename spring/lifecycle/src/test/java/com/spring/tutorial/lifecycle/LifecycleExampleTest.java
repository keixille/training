package com.spring.tutorial.lifecycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class LifecycleExampleTest {
    @Test
    void shouldRespectBeanScope() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

            AbstractApplicationContext context =
                    new ClassPathXmlApplicationContext("com/spring/tutorial/lifecycle/beans.xml");
            context.getBean("lifecycle");
            context.close();
        } finally {
            System.setOut(originalOut);
        }

        String[] outputs = captured.toString(StandardCharsets.UTF_8).trim().split("\n");
        assertEquals("Init method called!", outputs[0]);
        assertEquals("Destroy method called!", outputs[1]);
    }
}
