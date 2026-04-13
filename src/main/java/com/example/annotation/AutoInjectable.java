package com.example.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks a field for automatic dependency injection.
 * Fields annotated with {@code @AutoInjectable} will be initialized
 * by {@link com.example.injector.Injector} with an implementation
 * defined in the properties file.
 *
 * <p>The field type must be an interface.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface AutoInjectable {
}
