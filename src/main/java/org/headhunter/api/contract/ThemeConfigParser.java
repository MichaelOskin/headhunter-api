package org.headhunter.api.contract;

import org.headhunter.api.exception.ConfigurationException;
import org.yaml.snakeyaml.Yaml;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;


/**
 * Parses the theme configuration from a YAML file.
 */
public class ThemeConfigParser {


    /**
     * Parses the theme configuration from the specified YAML file.
     *
     * @param filePath The path to the theme configuration YAML file.
     * @return A map where keys are theme names and values are lists of keywords associated with each theme.
     * @throws ConfigurationException If the file is not found or parsing fails.
     */
    public static Map<String, List<String>> parse(String filePath) {
        Yaml yaml = new Yaml();
        try (InputStream inputStream = new FileInputStream(filePath)) {
            return yaml.load(inputStream);
        }
        catch (FileNotFoundException e) {
            throw new ConfigurationException("Theme configuration file not found: " + filePath, e);
        }
        catch (Exception e) {
            throw new ConfigurationException("Failed to parse theme config: " + filePath, e);
        }
    }
}