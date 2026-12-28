package com.spring.tutorial.constructor;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class SpringConstructorInjectionTest {

    @ParameterizedTest
    @ValueSource(
            strings = {
                "com/spring/tutorial/constructor/beans-named.xml",
                "com/spring/tutorial/constructor/beans-default.xml",
                "com/spring/tutorial/constructor/beans-indexed.xml"
            })
    void shouldShowValuesCorrectly(String configLocation) {
        String output =
                captureStdout(() -> {
                    try (ConfigurableApplicationContext context =
                            new ClassPathXmlApplicationContext(configLocation)) {
                        SpringConstructorInjection bean =
                                context.getBean(
                                        "constructorInjection", SpringConstructorInjection.class);
                        bean.showValues();
                    }
                });

        assertEquals("Name is John id is 12", output.trim());
    }

    private static String captureStdout(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try (PrintStream captureStream = new PrintStream(captured, true, StandardCharsets.UTF_8)) {
            System.setOut(captureStream);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return captured.toString(StandardCharsets.UTF_8);
    }
}
