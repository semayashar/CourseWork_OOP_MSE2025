package com.fintech.reflectivedataengine.parser;

import com.fintech.reflectivedataengine.sample.BooleanSample;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BooleanConversionTest {

    @TempDir
    Path tempDir;

    @Test
    void parse_booleanSupportsTrueFalseAnd01() throws Exception {
        Path file = tempDir.resolve("bool.csv");
        Files.writeString(file, "true\n0\n1\nfalse\n", StandardCharsets.UTF_8);

        GenericFileParser parser = new GenericFileParser();
        List<BooleanSample> list = parser.parse(file.toString(), BooleanSample.class);

        assertEquals(4, list.size());
        assertTrue(list.get(0).isActive());
        assertFalse(list.get(1).isActive());
        assertTrue(list.get(2).isActive());
        assertFalse(list.get(3).isActive());
    }
}
