# Auto Injector

Demonstrates dependency injection using Java Reflection and annotations.

## How it works

1. Mark fields with `@AutoInjectable`
2. Map interfaces to implementations in `config.properties`
3. Call `new Injector().inject(yourObject)`

## Run

```bash
mvn package
java -jar target/auto-injector-1.0-SNAPSHOT.jar
```

## Tests

```bash
mvn test
```
