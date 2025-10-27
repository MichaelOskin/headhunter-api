package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Represents the response from a vacancy search request.
 * This is the top-level object returned by the HH API's /vacancies endpoint.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Poisk-vakansij/operation/get-vacancies">HH API Vacancy Search</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class VacancyList {
    /**
     * The list of vacancies found for the current page.
     * @see Vacancy
     */
    public List<Vacancy> items;

    /**
     * The total number of vacancies found for the search query.
     * Corresponds to the 'found' field.
     */
    public int found;

    /**
     * The total number of pages available for the search query.
     * Corresponds to the 'pages' field.
     */
    public int pages;

    /**
     * The current page number (0-indexed).
     * Corresponds to the 'page' field.
     */
    public int page;

    /**
     * The number of vacancies per page.
     * Corresponds to the 'per_page' field.
     */
    @JsonProperty("per_page")
    public int per_page;
}