// File: src/test/java/com/fintech/reflectivedataengine/parser/GenericFileParserTest.java
package com.fintech.reflectivedataengine.parser;

import com.fintech.reflectivedataengine.exceptions.MalformedRecordException;
import com.fintech.reflectivedataengine.sample.CustomerUpdate;
import com.fintech.reflectivedataengine.sample.SecurityAudit;
import com.fintech.reflectivedataengine.sample.TransactionLog;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GenericFileParserTest {

    @TempDir
    Path tempDir;

    @Test
    void parse_transactionLogs_pipeDelimited_success() throws Exception {
        Path file = tempDir.resolve("tx.txt");
        Files.writeString(
                file,
                "TX-123456|99.50|2026-01-10\n\nTX-000001|0.01|2026-01-11\n",
                StandardCharsets.UTF_8
        );

        GenericFileParser parser = new GenericFileParser();
        List<TransactionLog> list = parser.parse(file.toString(), TransactionLog.class);

        assertEquals(2, list.size());
        assertEquals("TX-123456", list.get(0).getTransactionId());
        assertEquals(99.50, list.get(0).getAmount(), 0.0001);
        assertEquals(LocalDate.of(2026, 1, 10), list.get(0).getDate());
    }

    @Test
    void parse_customerUpdates_commaDelimited_success() throws Exception {
        Path file = tempDir.resolve("customers.csv");
        Files.writeString(
                file,
                "Alice,alice@example.com,30\nBob,bob@example.com,45\n",
                StandardCharsets.UTF_8
        );

        GenericFileParser parser = new GenericFileParser();
        List<CustomerUpdate> list = parser.parse(file.toString(), CustomerUpdate.class);

        assertEquals(2, list.size());
        assertEquals("Alice", list.get(0).getName());
        assertEquals("alice@example.com", list.get(0).getEmail());
        assertEquals(30, list.get(0).getAge());
    }

    @Test
    void parse_securityAudits_semicolonDelimited_success() throws Exception {
        Path file = tempDir.resolve("audit.txt");
        Files.writeString(
                file,
                "192.168.1.1;5\n10.0.0.2;1\n",
                StandardCharsets.UTF_8
        );

        GenericFileParser parser = new GenericFileParser();
        List<SecurityAudit> list = parser.parse(file.toString(), SecurityAudit.class);

        assertEquals(2, list.size());
        assertEquals("192.168.1.1", list.get(0).getIpAddress());
        assertEquals(5, list.get(0).getSeverity());
    }

    @Test
    void parse_malformedNumber_throwsCustomUncheckedException() throws Exception {
        Path file = tempDir.resolve("bad.csv");
        Files.writeString(
                file,
                "Alice,alice@example.com,notANumber\n",
                StandardCharsets.UTF_8
        );

        GenericFileParser parser = new GenericFileParser();
        assertThrows(MalformedRecordException.class, () -> parser.parse(file.toString(), CustomerUpdate.class));
    }

    @Test
    void parse_missingPrimitiveColumn_throwsCustomUncheckedException() throws Exception {
        Path file = tempDir.resolve("bad2.csv");
        Files.writeString(
                file,
                "Alice,alice@example.com,\n",
                StandardCharsets.UTF_8
        );

        GenericFileParser parser = new GenericFileParser();
        assertThrows(MalformedRecordException.class, () -> parser.parse(file.toString(), CustomerUpdate.class));
    }
}
