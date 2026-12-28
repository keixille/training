package com.spring.tutorial.ioc.advanced;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class NotificationServiceTest {
    private static ClassPathXmlApplicationContext context;

    @BeforeAll
    static void setUpAll() {
        context = new ClassPathXmlApplicationContext("com/spring/tutorial/ioc/advanced/beans.xml");
    }

    @AfterAll
    static void tearDownAll() {
        if (context != null) {
            context.close();
        }
    }

    @ParameterizedTest
    @CsvSource({
        "emailNotificationService, Send from email",
        "smsNotificationService, Send from sms"
    })
    void shouldSendMessage(String beanName, String expectedFragment) {
        String output =
                captureStdout(() -> {
                    NotificationService service =
                            context.getBean(beanName, NotificationService.class);
                    service.sendMessage();
                });

        assertTrue(output.trim().contains(expectedFragment));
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
