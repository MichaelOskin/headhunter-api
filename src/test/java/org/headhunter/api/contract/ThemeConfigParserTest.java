package org.headhunter.api.contract;

import org.junit.jupiter.api.Test;
import org.headhunter.api.exception.ConfigurationException;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ThemeConfigParserTest {

    @Test
    void testParse_Success() {
        URL resource = getClass().getClassLoader().getResource("test_themes.yaml");
        assertNotNull(resource, "Test resource file not found");
        String filePath = resource.getPath();

        Map<String, List<String>> themes = ThemeConfigParser.parse(filePath);

        assertNotNull(themes);
        assertEquals(2, themes.size());
        assertTrue(themes.containsKey("Backend"));
        assertTrue(themes.containsKey("DevOps"));
        assertEquals(Arrays.asList("java", "kotlin"), themes.get("Backend"));
        assertEquals(Arrays.asList("docker", "kubernetes"), themes.get("DevOps"));
    }

    @Test
    void testParse_FileNotFound() {
        String nonExistentFile = "non_existent_file.yaml";
        Exception exception = assertThrows(ConfigurationException.class, () -> ThemeConfigParser.parse(nonExistentFile));

        assertTrue(exception.getMessage().contains("Theme configuration file not found"));
    }
}
