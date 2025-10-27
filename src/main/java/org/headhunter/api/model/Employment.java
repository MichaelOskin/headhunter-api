package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents the employment type for a vacancy (e.g., "full", "part-time").
 * Corresponds to the 'employment' object in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Employment {
    /**
     * The identifier of the employment type (e.g., "full", "part", "project").
     * Corresponds to the 'employment.id' field.
     */
    public String id;

    /**
     * The human-readable name of the employment type (e.g., "Полная занятость").
     * Corresponds to the 'employment.name' field.
     */
    public String name;
}