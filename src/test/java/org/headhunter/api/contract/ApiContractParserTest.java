package org.headhunter.api.contract;

import org.junit.jupiter.api.Test;
import org.headhunter.api.exception.ConfigurationException;

import java.net.URL;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ApiContractParserTest {

    @Test
    void testParse_Success() {
        URL resource = getClass().getClassLoader().getResource("test_api_contract.xml");
        assertNotNull(resource, "Test resource file not found");
        String filePath = resource.getPath();

        Map<String, ApiParameter> contract = ApiContractParser.parse(filePath);

        assertNotNull(contract);
        assertEquals(2, contract.size());
        assertTrue(contract.containsKey("text"));
        assertTrue(contract.containsKey("area"));

        assertEquals("text", contract.get("text").apiName());
        assertEquals("area", contract.get("area").apiName());
    }

    @Test
    void testParse_FileNotFound() {
        String nonExistentFile = "non_existent_file.xml";
        Exception exception = assertThrows(ConfigurationException.class, () -> ApiContractParser.parse(nonExistentFile));

        assertTrue(exception.getMessage().contains("API contract file not found"));
    }
}
