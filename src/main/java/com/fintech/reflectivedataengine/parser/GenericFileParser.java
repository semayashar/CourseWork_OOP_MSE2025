package com.fintech.reflectivedataengine.parser;

import com.fintech.reflectivedataengine.annotations.Column;
import com.fintech.reflectivedataengine.annotations.FileSource;
import com.fintech.reflectivedataengine.exceptions.MalformedRecordException;

import java.io.BufferedReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Generic flat-file parser that maps delimited text records into POJOs using annotations and reflection.
 * <p>
 * The target class must be annotated with {@link FileSource} to define the delimiter, and fields can be mapped
 * using {@link Column} to specify the column index in the source file.
 * </p>
 * <p>
 * Supported field types: {@code int}/{@code Integer}, {@code double}/{@code Double}, {@code boolean}/{@code Boolean},
 * {@code String}, {@link LocalDate} (ISO format {@code yyyy-MM-dd}).
 * </p>
 */
public class GenericFileParser {

    private static final DateTimeFormatter DEFAULT_DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * Parses a file and returns a list of populated objects of the given type.
     *
     * @param filePath path to the input file
     * @param clazz    target POJO class
     * @param <T>      target type
     * @return list of parsed and populated instances
     * @throws IOException                  if the file cannot be read
     * @throws ReflectiveOperationException if object instantiation fails (missing no-arg constructor, etc.)
     */
    public <T> List<T> parse(String filePath, Class<T> clazz)
            throws IOException, ReflectiveOperationException {

        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("filePath must not be null/blank");
        }
        if (clazz == null) {
            throw new IllegalArgumentException("clazz must not be null");
        }

        FileSource fileSource = clazz.getAnnotation(FileSource.class);
        if (fileSource == null) {
            throw new IllegalArgumentException("Missing @FileSource on class: " + clazz.getName());
        }

        String delimiter = fileSource.delimiter();
        if (delimiter == null) {
            throw new IllegalArgumentException("@FileSource delimiter must not be null");
        }

        Pattern splitPattern = Pattern.compile(Pattern.quote(delimiter));

        Constructor<T> ctor = clazz.getDeclaredConstructor();
        if (!ctor.canAccess(null)) {
            ctor.setAccessible(true);
        }

        List<T> result = new ArrayList<>();
        Path path = Path.of(filePath);

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;

            while ((line = reader.readLine()) != null) {
                lineNo++;

                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }

                String[] parts = splitPattern.split(trimmed, -1);

                T instance = ctor.newInstance();
                populateFields(instance, clazz, parts, lineNo);
                result.add(instance);
            }
        }

        return result;
    }

    private <T> void populateFields(T instance, Class<T> clazz, String[] parts, int lineNumber) {
        for (Field field : clazz.getDeclaredFields()) {
            Column column = field.getAnnotation(Column.class);
            if (column == null) {
                continue;
            }

            int idx = column.index();
            if (idx < 0) {
                throw new MalformedRecordException("Negative column index on field: " + field.getName());
            }

            String raw = (idx < parts.length) ? parts[idx] : null;
            raw = (raw == null) ? null : raw.trim();

            Object converted;
            if (raw == null || raw.isEmpty()) {
                if (field.getType().isPrimitive()) {
                    throw new MalformedRecordException(
                            "Missing value for primitive field '" + field.getName() + "' at line " + lineNumber
                    );
                }
                converted = null;
            } else {
                converted = convert(raw, field.getType(), field.getName(), lineNumber);
            }

            try {
                if (!field.canAccess(instance)) {
                    field.setAccessible(true);
                }
                field.set(instance, converted);
            } catch (IllegalAccessException e) {
                throw new MalformedRecordException(
                        "Failed to set field '" + field.getName() + "' at line " + lineNumber, e
                );
            }
        }
    }

    private Object convert(String raw, Class<?> targetType, String fieldName, int lineNumber) {
        try {
            if (targetType == String.class) {
                return raw;
            }
            if (targetType == int.class || targetType == Integer.class) {
                return Integer.parseInt(raw);
            }
            if (targetType == double.class || targetType == Double.class) {
                return Double.parseDouble(raw);
            }
            if (targetType == boolean.class || targetType == Boolean.class) {
                String v = raw.toLowerCase();
                if ("true".equals(v) || "false".equals(v)) {
                    return Boolean.parseBoolean(v);
                }
                if ("1".equals(v)) {
                    return true;
                }
                if ("0".equals(v)) {
                    return false;
                }
                throw new IllegalArgumentException("Invalid boolean token: " + raw);
            }
            if (targetType == LocalDate.class) {
                return LocalDate.parse(raw, DEFAULT_DATE_FORMAT);
            }

            throw new MalformedRecordException("Unsupported field type: " + targetType.getName());
        } catch (MalformedRecordException e) {
            throw e;
        } catch (Exception e) {
            throw new MalformedRecordException(
                    "Malformed value '" + raw + "' for field '" + fieldName + "' at line " + lineNumber, e
            );
        }
    }
}
