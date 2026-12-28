package com.spring.tutorial.autowire;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.NoUniqueBeanDefinitionException;
import org.springframework.beans.factory.UnsatisfiedDependencyException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class AutowireTest {

    private static final String BASE = "com/spring/tutorial/autowire/";

    @ParameterizedTest(name = "{0}")
    @MethodSource("autowireCases")
    void autowireResolvesExpectedOutput(
            String name,
            String xmlFile,
            String beanName,
            Consumer<Object> invoker,
            String expectedOutput) {
        String output =
                captureStdout(() -> {
                    try (var context = new ClassPathXmlApplicationContext(BASE + xmlFile)) {
                        invoker.accept(context.getBean(beanName));
                    }
                });

        assertThat(output).isEqualTo(expectedOutput);
    }

    static Stream<Arguments> autowireCases() {
        return Stream.of(
                Arguments.of(
                        "byName",
                        "beans-by-name.xml",
                        "playInstrument",
                        (Consumer<Object>) b -> ((PlayInstrument) b).playedInstrument(),
                        "Inside Piano"),
                Arguments.of(
                        "byType",
                        "beans-by-type.xml",
                        "playInstrument",
                        (Consumer<Object>) b -> ((PlayInstrument) b).playedInstrument(),
                        "Inside Drum"),
                Arguments.of(
                        "annotationV1",
                        "beans-by-annotation-v1.xml",
                        "annotation",
                        (Consumer<Object>) b -> ((AnnotationExampleV1) b).playedInstrument(),
                        "Inside Drum"),
                Arguments.of(
                        "annotationV2",
                        "beans-by-annotation-v2.xml",
                        "annotation",
                        (Consumer<Object>) b -> ((AnnotationExampleV2) b).playedInstrument(),
                        "Inside Drum"),
                Arguments.of(
                        "primary",
                        "beans-by-annotation-multiple-bean-primary.xml",
                        "annotation",
                        (Consumer<Object>) b -> ((AnnotationExampleV2) b).playedInstrument(),
                        "Inside Piano"),
                Arguments.of(
                        "qualifier",
                        "beans-by-annotation-multiple-bean-qualifier.xml",
                        "annotation",
                        (Consumer<Object>) b -> ((AnnotationQualifierExample) b).playedInstrument(),
                        "Inside Piano"));
    }

    @Test
    void autowireAnnotationMultipleBean() {
        var ex =
                assertThrows(
                        UnsatisfiedDependencyException.class,
                        () ->
                                new ClassPathXmlApplicationContext(
                                        BASE + "beans-by-annotation-multiple-bean.xml"));

        assertThat(ex.getMessage())
                .contains("Error creating bean with name 'annotation'", "instrument");

        var cause = findNoUniqueCause(ex);
        assertThat(cause)
                .isNotNull()
                .extracting(Throwable::getMessage)
                .asString()
                .contains("drum", "piano");
    }

    private static String captureStdout(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try (PrintStream ps = new PrintStream(captured, true, StandardCharsets.UTF_8)) {
            System.setOut(ps);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return captured.toString(StandardCharsets.UTF_8).trim();
    }

    private static NoUniqueBeanDefinitionException findNoUniqueCause(Throwable throwable) {
        for (Throwable current = throwable; current != null; current = current.getCause()) {
            if (current instanceof NoUniqueBeanDefinitionException ex) {
                return ex;
            }
        }
        return null;
    }
}
