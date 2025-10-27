package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents the work schedule for a vacancy (e.g., "fullDay", "remote").
 * Corresponds to the 'schedule' object in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Schedule {
    /**
     * The identifier of the schedule type (e.g., "fullDay", "remote", "flexible").
     * Corresponds to the 'schedule.id' field.
     */
    public String id;

    /**
     * The human-readable name of the schedule (e.g., "Полный день", "Удаленная работа").
     * Corresponds to the 'schedule.name' field.
     */
    public String name;
}