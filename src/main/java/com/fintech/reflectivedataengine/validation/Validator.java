package com.fintech.reflectivedataengine.validation;

import com.fintech.reflectivedataengine.annotations.NotNull;
import com.fintech.reflectivedataengine.annotations.Range;
import com.fintech.reflectivedataengine.annotations.Regex;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.*;

/**
 * Validates objects by inspecting validation annotations declared on their fields.
 * <p>
 * Each object is validated independently and the result is returned as a map where the key is the object
 * and the value is a set of error messages. If an object has no violations, it maps to an empty set.
 * </p>
 */
public class Validator {

    private final Map<Class<? extends Annotation>, ValidationStrategy> strategies;

    /**
     * Creates a validator with the default validation strategies:
     * {@link NotNull}, {@link Regex}, and {@link Range}.
     */
    public Validator() {
        Map<Class<? extends Annotation>, ValidationStrategy> map = new HashMap<>();
        map.put(NotNull.class, new NotNullValidationStrategy());
        map.put(Regex.class, new RegexValidationStrategy());
        map.put(Range.class, new RangeValidationStrategy());
        this.strategies = Collections.unmodifiableMap(map);
    }

    /**
     * Validates a list of objects and returns all detected violations.
     *
     * @param objects list of objects to validate
     * @param <T>     object type
     * @return a map of object instance to a set of validation error messages
     * @throws IllegalArgumentException if {@code objects} is null
     */
    public <T> Map<T, Set<String>> validate(List<T> objects) {
        if (objects == null) {
            throw new IllegalArgumentException("objects must not be null");
        }

        Map<T, Set<String>> result = new LinkedHashMap<>();

        for (T obj : objects) {
            if (obj == null) {
                continue;
            }

            Set<String> errors = new LinkedHashSet<>();
            Field[] fields = obj.getClass().getDeclaredFields();

            for (Field field : fields) {
                Object value = readField(obj, field);

                validateAnnotation(field, NotNull.class, value).ifPresent(errors::add);
                validateAnnotation(field, Regex.class, value).ifPresent(errors::add);
                validateAnnotation(field, Range.class, value).ifPresent(errors::add);
            }

            result.put(obj, errors);
        }

        return result;
    }

    private Object readField(Object obj, Field field) {
        try {
            if (!field.canAccess(obj)) {
                field.setAccessible(true);
            }
            return field.get(obj);
        } catch (IllegalAccessException e) {
            return null;
        }
    }

    private Optional<String> validateAnnotation(Field field, Class<? extends Annotation> annotationType, Object value) {
        Annotation a = field.getAnnotation(annotationType);
        if (a == null) {
            return Optional.empty();
        }

        ValidationStrategy strategy = strategies.get(annotationType);
        if (strategy == null) {
            return Optional.of("No validation strategy registered for: " + annotationType.getSimpleName());
        }

        return strategy.validate(value, a, field);
    }
}
