package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents a work format for a vacancy (e.g., "remote", "hybrid").
 * Corresponds to an object in the 'work_format' array in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WorkFormat {
    /**
     * The identifier of the work format (e.g., "REMOTE").
     * Corresponds to the 'work_format[].id' field.
     */
    public String id;

    /**
     * The human-readable name of the work format (e.g., "Удалённо").
     * Corresponds to the 'work_format[].name' field.
     */
    public String name;
}