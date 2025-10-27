package org.headhunter.api;

import org.headhunter.api.exception.ConfigurationException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


/**
 * Provides access to application configuration properties.
 * This class loads properties from the `app.properties` file.
 */
public class AppConfig {

    private static final Properties properties = new Properties();

    static {
        String resourceName = "app.properties";
        try (InputStream inputStream = AppConfig.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (inputStream == null) {
                throw new ConfigurationException("Application config file not found: " + resourceName, null);
            }
            properties.load(inputStream);
        } catch (IOException e) {
            throw new ConfigurationException("Failed to load application config: " + resourceName, e);
        }
    }


    /**
     * Returns the user agent string from the application configuration.
     *
     * @return The user agent string.
     */
    public static String getUserAgent() {
        return properties.getProperty("user.agent");
    }

    private AppConfig() {}
}
