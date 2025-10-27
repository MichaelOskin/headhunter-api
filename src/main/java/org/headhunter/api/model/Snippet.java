package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents a short snippet of the vacancy's details, often with highlighted search terms.
 * Corresponds to the 'snippet' object in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Snippet {
    /**
     * A snippet of the vacancy's requirements. May contain HTML highlighting tags.
     * Corresponds to the 'snippet.requirement' field.
     */
    public String requirement;

    /**
     * A snippet of the vacancy's responsibilities. May contain HTML highlighting tags.
     * Corresponds to the 'snippet.responsibility' field.
     */
    public String responsibility;
}