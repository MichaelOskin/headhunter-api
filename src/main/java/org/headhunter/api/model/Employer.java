package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;

/**
 * Represents the employer who posted the vacancy.
 * Corresponds to the 'employer' object in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Employer {
    /**
     * The unique identifier of the employer.
     * Corresponds to the 'employer.id' field.
     */
    public String id;

    /**
     * The name of the employer.
     * Corresponds to the 'employer.name' field.
     */
    public String name;

    /**
     * The URL to get detailed information about this employer from the API.
     * Corresponds to the 'employer.url' field.
     */
    public String url;

    /**
     * The URL to the employer's page on the HeadHunter website.
     * Corresponds to the 'employer.alternate_url' field.
     */
    public String alternate_url;

    /**
     * A map of employer logo URLs of different sizes (e.g., "90", "240", "original").
     * Corresponds to the 'employer.logo_urls' object.
     */
    public Map<String, String> logo_urls;

    /**
     * The URL to get a list of all vacancies for this employer from the API.
     * Corresponds to the 'employer.vacancies_url' field.
     */
    public String vacancies_url;

    /**
     * A flag indicating whether the employer is trusted by HeadHunter.
     * Corresponds to the 'employer.trusted' field.
     */
    public boolean trusted;
}