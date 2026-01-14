package com.fintech.reflectivedataengine.parser;

import com.fintech.reflectivedataengine.sample.CustomerUpdate;
import com.fintech.reflectivedataengine.sample.SecurityAudit;
import com.fintech.reflectivedataengine.sample.TransactionLog;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ResourceFilesParserTest {

    private static String resourcePath(String resourceName) throws URISyntaxException {
        return Path.of(ResourceFilesParserTest.class.getClassLoader()
                        .getResource(resourceName)
                        .toURI())
                .toString();
    }

    @Test
    void parse_transactionsFile_fromResources() throws Exception {
        GenericFileParser parser = new GenericFileParser();

        String path = resourcePath("transactions.txt");
        List<TransactionLog> list = parser.parse(path, TransactionLog.class);

        assertFalse(list.isEmpty());
        assertEquals("TX-123456", list.get(0).getTransactionId());
    }

    @Test
    void parse_customersFile_fromResources() throws Exception {
        GenericFileParser parser = new GenericFileParser();

        String path = resourcePath("customers.csv");
        List<CustomerUpdate> list = parser.parse(path, CustomerUpdate.class);

        assertFalse(list.isEmpty());
        assertEquals("Alice", list.get(0).getName());
    }

    @Test
    void parse_auditsFile_fromResources() throws Exception {
        GenericFileParser parser = new GenericFileParser();

        String path = resourcePath("audits.txt");
        List<SecurityAudit> list = parser.parse(path, SecurityAudit.class);

        assertFalse(list.isEmpty());
        assertEquals("192.168.1.1", list.get(0).getIpAddress());
    }

    @Test
    void parse_badCustomersFile_shouldThrowException() throws Exception {
        GenericFileParser parser = new GenericFileParser();

        String path = resourcePath("customers_bad.csv");

        assertThrows(RuntimeException.class, () -> parser.parse(path, CustomerUpdate.class));
    }

}
