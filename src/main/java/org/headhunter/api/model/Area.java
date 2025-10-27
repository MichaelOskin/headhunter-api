package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents the area (region or city) of a vacancy.
 * Corresponds to the 'area' object in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Area {
    /**
     * The unique identifier of the area.
     * Corresponds to the 'area.id' field.
     */
    public String id;

    /**
     * The name of the area (e.g., "Москва").
     * Corresponds to the 'area.name' field.
     */
    public String name;

    /**
     * The URL to get detailed information about this area from the API.
     * Corresponds to the 'area.url' field.
     */
    public String url;
}
