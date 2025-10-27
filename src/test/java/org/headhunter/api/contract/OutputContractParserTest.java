package org.headhunter.api.contract;

import org.junit.jupiter.api.Test;
import org.headhunter.api.exception.ConfigurationException;

import java.net.URL;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OutputContractParserTest {

    @Test
    void testParse_Success() {
        URL resource = getClass().getClassLoader().getResource("test_output_contract.xml");
        assertNotNull(resource, "Test resource file not found");
        String filePath = resource.getPath();

        List<OutputColumn> columns = OutputContractParser.parse(filePath);

        assertNotNull(columns);
        assertEquals(2, columns.size());

        assertEquals("id", columns.get(0).fieldPath());
        assertEquals("Test ID", columns.get(0).header());

        assertEquals("name", columns.get(1).fieldPath());
        assertEquals("Test Name", columns.get(1).header());
    }

    @Test
    void testParse_FileNotFound() {
        String nonExistentFile = "non_existent_file.xml";
        Exception exception = assertThrows(ConfigurationException.class, () -> OutputContractParser.parse(nonExistentFile));

        assertTrue(exception.getMessage().contains("Output contract file not found"));
    }
}
