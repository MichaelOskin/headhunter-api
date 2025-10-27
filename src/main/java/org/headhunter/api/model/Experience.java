package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents the required work experience for a vacancy.
 * Corresponds to the 'experience' object in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Experience {
    /**
     * The identifier of the experience level (e.g., "noExperience", "between1And3").
     * Corresponds to the 'experience.id' field.
     */
    public String id;

    /**
     * The human-readable name of the experience level (e.g., "Нет опыта").
     * Corresponds to the 'experience.name' field.
     */
    public String name;
}