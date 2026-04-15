package com.example.injector;

import com.example.annotation.AutoInjectable;
import com.example.demo.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for {@link Injector}.
 */
class InjectorTest {

    // --- Helper beans for testing ---

    static class BeanWithSomeInterface {
        @AutoInjectable
        SomeInterface field;
    }

    static class BeanWithBothInterfaces {
        @AutoInjectable
        SomeInterface field1;
        @AutoInjectable
        SomeOtherInterface field2;
    }

    static class BeanWithNoAnnotations {
        SomeInterface field;
    }

    // --- Tests ---

    @Test
    void testFieldIsInjected() {
        BeanWithSomeInterface bean = new Injector().inject(new BeanWithSomeInterface());
        assertNotNull(bean.field, "Field should be injected");
    }

    @Test
    void testInjectedTypeIsCorrect() {
        BeanWithSomeInterface bean = new Injector().inject(new BeanWithSomeInterface());
        assertInstanceOf(SomeImpl.class, bean.field);
    }

    @Test
    void testBothFieldsInjected() {
        BeanWithBothInterfaces bean = new Injector().inject(new BeanWithBothInterfaces());
        assertNotNull(bean.field1);
        assertNotNull(bean.field2);
    }

    @Test
    void testCorrectImplementationsInjected() {
        BeanWithBothInterfaces bean = new Injector().inject(new BeanWithBothInterfaces());
        assertInstanceOf(SomeImpl.class, bean.field1);
        assertInstanceOf(SODoer.class, bean.field2);
    }

    @Test
    void testNonAnnotatedFieldNotTouched() {
        BeanWithNoAnnotations bean = new Injector().inject(new BeanWithNoAnnotations());
        assertNull(bean.field, "Non-annotated field should remain null");
    }

    @Test
    void testCustomPropertiesFile() {
        // Use alternate config where SomeInterface -> OtherImpl
        BeanWithSomeInterface bean =
            new Injector("config-other.properties").inject(new BeanWithSomeInterface());
        assertInstanceOf(OtherImpl.class, bean.field);
    }

    @Test
    void testSomeBeanFooDoesNotThrow() {
        // The main scenario from the task
        assertDoesNotThrow(() -> new Injector().inject(new com.example.demo.SomeBean()).foo());
    }

    @Test
    void testMissingPropertiesThrows() {
        assertThrows(RuntimeException.class,
            () -> new Injector("nonexistent.properties"));
    }
}
