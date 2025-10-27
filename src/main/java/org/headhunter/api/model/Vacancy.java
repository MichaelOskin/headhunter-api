package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Represents a single vacancy, containing its core details.
 * This class maps to the objects in the 'items' array of a vacancy search response,
 * as well as the detailed vacancy response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Vacancy {
    /**
     * The unique identifier of the vacancy.
     * Corresponds to the 'id' field.
     */
    public String id;

    /**
     * The name or title of the vacancy.
     * Corresponds to the 'name' field.
     */
    public String name;

    /**
     * The area (region or city) where the vacancy is located.
     * @see Area
     */
    public Area area;

    /**
     * The salary information for the vacancy. Can be null if not specified.
     * @see Salary
     */
    public Salary salary;

    /**
     * The employer who posted the vacancy.
     * @see Employer
     */
    public Employer employer;

    /**
     * A short snippet of the vacancy's details, often with highlighted search terms.
     * Can be null.
     * @see Snippet
     */
    public Snippet snippet;

    /**
     * The publication date of the vacancy in ISO 8601 format.
     * Corresponds to the 'published_at' field.
     */
    @JsonProperty("published_at")
    public String published_at;

    /**
     * The URL to the vacancy's page on the HeadHunter website.
     * Corresponds to the 'alternate_url' field.
     */
    @JsonProperty("alternate_url")
    public String alternate_url;

    /**
     * The work schedule for the vacancy (e.g., "fullDay", "remote").
     * @see Schedule
     */
    public Schedule schedule;

    /**
     * The required work experience for the vacancy.
     * @see Experience
     */
    public Experience experience;

    /**
     * The employment type for the vacancy (e.g., "full", "part-time").
     * @see Employment
     */
    public Employment employment;

    /**
     * A list of professional roles associated with the vacancy.
     * @see ProfessionalRole
     */
    @JsonProperty("professional_roles")
    public List<ProfessionalRole> professional_roles;

    /**
     * A list of possible work formats (e.g., "remote", "hybrid").
     * @see WorkFormat
     */
    @JsonProperty("work_format")
    public List<WorkFormat> work_format;

    /**
     * The full description of the vacancy in HTML format.
     * Note: This field is only present when fetching a single, detailed vacancy,
     * not in the list view.
     */
    public String description;
}