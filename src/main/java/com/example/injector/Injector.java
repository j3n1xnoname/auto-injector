package com.example.injector;

import com.example.annotation.AutoInjectable;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Performs dependency injection for fields annotated with {@link AutoInjectable}.
 *
 * <p>How it works:
 * <ol>
 *   <li>Reads a properties file that maps interface names to implementation class names.</li>
 *   <li>Scans all fields of the given object.</li>
 *   <li>For each field marked with {@code @AutoInjectable}, looks up the implementation
 *       class by the field's type name in the properties.</li>
 *   <li>Creates an instance of that implementation and sets it into the field.</li>
 * </ol>
 *
 * <p>Properties file format:
 * <pre>
 * com.example.demo.SomeInterface=com.example.demo.SomeImpl
 * com.example.demo.SomeOtherInterface=com.example.demo.SODoer
 * </pre>
 */
public class Injector {

    private static final String DEFAULT_PROPERTIES = "config.properties";

    private final Properties properties;

    /**
     * Creates an Injector that reads mappings from the default properties file
     * ({@code config.properties} in the classpath root).
     *
     * @throws RuntimeException if the properties file cannot be loaded
     */
    public Injector() {
        this(DEFAULT_PROPERTIES);
    }

    /**
     * Creates an Injector that reads mappings from the given properties file.
     *
     * @param propertiesFile path to the properties file in the classpath
     * @throws RuntimeException if the file cannot be loaded
     */
    public Injector(String propertiesFile) {
        this.properties = loadProperties(propertiesFile);
    }

    /**
     * Injects dependencies into all {@code @AutoInjectable} fields of the given object.
     *
     * @param <T>    type of the object
     * @param object object whose fields should be injected
     * @return the same object with fields initialized
     * @throws RuntimeException if injection fails (class not found, no default constructor, etc.)
     */
    public <T> T inject(T object) {
        Class<?> clazz = object.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            if (!field.isAnnotationPresent(AutoInjectable.class)) {
                continue;
            }

            // Get the fully qualified name of the field's type (interface name)
            String interfaceName = field.getType().getName();

            // Look up which implementation class to use
            String implClassName = properties.getProperty(interfaceName);
            if (implClassName == null) {
                throw new RuntimeException(
                    "No implementation found for: " + interfaceName
                    + ". Check config.properties."
                );
            }

            try {
                // Create instance of the implementation class via reflection
                Class<?> implClass = Class.forName(implClassName.trim());
                Object implInstance = implClass.getDeclaredConstructor().newInstance();

                // Make private fields accessible and set the value
                field.setAccessible(true);
                field.set(object, implInstance);

            } catch (ClassNotFoundException e) {
                throw new RuntimeException("Implementation class not found: " + implClassName, e);
            } catch (Exception e) {
                throw new RuntimeException("Failed to inject field: " + field.getName(), e);
            }
        }

        return object;
    }

    /**
     * Loads a properties file from the classpath.
     *
     * @param path classpath path to the file
     * @return loaded Properties object
     */
    private Properties loadProperties(String path) {
        Properties props = new Properties();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(path)) {
            if (in == null) {
                throw new RuntimeException("Properties file not found: " + path);
            }
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties: " + path, e);
        }
        return props;
    }
}
