package org.headhunter.api.contract;

import org.headhunter.api.exception.ConfigurationException;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;


/**
 * A utility class for mapping area names to area IDs.
 * This class loads a mapping of area names to area IDs from a YAML file.
 */
public class AreaMapper {

    private static final String AREAS_CONFIG_FILE = "areas.yaml";
    private static final Map<String, String> areaMap;

    static {
        areaMap = loadAreaMap(AREAS_CONFIG_FILE);
    }

    private static Map<String, String> loadAreaMap(String resourcePath) {
        Yaml yaml = new Yaml();
        try (InputStream inputStream = AreaMapper.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new ConfigurationException("Area configuration file not found in classpath: " + resourcePath, null);
            }
            Map<String, Object> data = yaml.load(inputStream);
            if (data != null && data.containsKey("areas")) {
                return (Map<String, String>) data.get("areas");
            }
            throw new ConfigurationException("Invalid format in area configuration file: 'areas' key is missing.", null);
        } catch (Exception e) {
            throw new ConfigurationException("Error loading or parsing area configuration: " + resourcePath, e);
        }
    }


    /**
     * Returns the area ID for the given area name or ID.
     * If the given string is an area name, it returns the corresponding area ID.
     * If the given string is already an area ID, it returns the same string.
     *
     * @param areaNameOrId The area name or ID.
     * @return The area ID, or null if the input is null.
     */
    public static String getAreaId(String areaNameOrId) {
        if (areaNameOrId == null) {
            return null;
        }
        String id = areaMap.get(areaNameOrId);
        if (id != null) {
            return id;
        }
        return areaNameOrId;
    }
}
