package com.example.demo;

import com.example.annotation.AutoInjectable;

/**
 * Example bean with injectable fields.
 * Fields are not initialized manually — the {@link com.example.injector.Injector}
 * fills them in based on the properties file.
 */
public class SomeBean {

    @AutoInjectable
    private SomeInterface field1;

    @AutoInjectable
    private SomeOtherInterface field2;

    /**
     * Calls methods on both injected fields.
     * Will throw NullPointerException if injection was not performed.
     */
    public void foo() {
        field1.doSomething();
        field2.doSomeOther();
    }
}
