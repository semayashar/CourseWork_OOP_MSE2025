package com.fintech.reflectivedataengine.parser;

import com.fintech.reflectivedataengine.exceptions.MalformedRecordException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GenericFileParserCoverageTest {

    @TempDir
    Path tempDir;

    @Test
    void parse_nullFilePath_throwsIllegalArgumentException() {
        GenericFileParser parser = new GenericFileParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parse(null, TestModels.InvalidBooleanPojo.class));
    }

    @Test
    void parse_blankFilePath_throwsIllegalArgumentException() {
        GenericFileParser parser = new GenericFileParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parse("   ", TestModels.InvalidBooleanPojo.class));
    }

    @Test
    void parse_nullClazz_throwsIllegalArgumentException() {
        GenericFileParser parser = new GenericFileParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parse("any.txt", null));
    }

    @Test
    void parse_missingFileSourceAnnotation_throwsIllegalArgumentException() throws Exception {
        Path file = tempDir.resolve("data.txt");
        Files.writeString(file, "hello\n", StandardCharsets.UTF_8);

        GenericFileParser parser = new GenericFileParser();
        assertThrows(IllegalArgumentException.class, () ->
                parser.parse(file.toString(), TestModels.NoFileSourcePojo.class)
        );
    }

    @Test
    void parse_unsupportedFieldType_throwsMalformedRecordException() throws Exception {
        Path file = tempDir.resolve("unsupported.csv");
        Files.writeString(file, "123.45\n", StandardCharsets.UTF_8);

        GenericFileParser parser = new GenericFileParser();
        assertThrows(MalformedRecordException.class, () ->
                parser.parse(file.toString(), TestModels.UnsupportedTypePojo.class)
        );
    }

    @Test
    void parse_invalidBooleanToken_throwsMalformedRecordException() throws Exception {
        Path file = tempDir.resolve("bool.csv");
        Files.writeString(file, "yes\n", StandardCharsets.UTF_8); // invalid token

        GenericFileParser parser = new GenericFileParser();
        assertThrows(MalformedRecordException.class, () ->
                parser.parse(file.toString(), TestModels.InvalidBooleanPojo.class)
        );
    }

    @Test
    void parse_validBooleanToken_trueFalse01_success() throws Exception {
        Path file = tempDir.resolve("bool_ok.csv");
        Files.writeString(file, "true\n0\n1\nfalse\n", StandardCharsets.UTF_8);

        GenericFileParser parser = new GenericFileParser();
        List<TestModels.InvalidBooleanPojo> list = parser.parse(file.toString(), TestModels.InvalidBooleanPojo.class);

        assertEquals(4, list.size());
        assertTrue(list.get(0).isActive());
        assertFalse(list.get(1).isActive());
        assertTrue(list.get(2).isActive());
        assertFalse(list.get(3).isActive());
    }
}
