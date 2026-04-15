package com.example;

import com.example.demo.SomeBean;
import com.example.injector.Injector;

/**
 * Entry point. Demonstrates dependency injection via {@link Injector}.
 *
 * <p>Expected output with default config (SomeImpl + SODoer):
 * <pre>
 * A
 * C
 * </pre>
 * Change config.properties to use OtherImpl and output becomes:
 * <pre>
 * B
 * C
 * </pre>
 */
public class Main {

    public static void main(String[] args) {
        SomeBean sb = new Injector().inject(new SomeBean());
        sb.foo();
    }
}
