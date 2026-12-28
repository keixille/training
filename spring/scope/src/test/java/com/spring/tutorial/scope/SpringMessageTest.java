package com.spring.tutorial.scope;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class SpringMessageTest {

    @ParameterizedTest
    @CsvSource({
        "springMessageSingleton, Message from second object, Message from second object",
        "springMessagePrototype, Message from first object, Message from second object"
    })
    void shouldRespectBeanScope(String beanName, String firstExpected, String secondExpected) {
        String output =
                captureStdout(() -> {
                    try (ConfigurableApplicationContext context =
                            new ClassPathXmlApplicationContext(
                                    "com/spring/tutorial/scope/beans.xml")) {
                        SpringMessage first = context.getBean(beanName, SpringMessage.class);
                        first.setMessage("Message from first object");

                        SpringMessage second = context.getBean(beanName, SpringMessage.class);
                        second.setMessage("Message from second object");

                        first.getMessage();
                        second.getMessage();
                    }
                });

        List<String> lines = output.lines().toList();
        assertEquals(List.of(firstExpected, secondExpected), lines);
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
