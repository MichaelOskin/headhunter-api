package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents the salary information for a vacancy.
 * Corresponds to the 'salary' object in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Salary {
    /**
     * The lower bound of the salary fork. Can be null.
     * Corresponds to the 'salary.from' field.
     */
    public Integer from;

    /**
     * The upper bound of the salary fork. Can be null.
     * Corresponds to the 'salary.to' field.
     */
    public Integer to;

    /**
     * The currency of the salary (e.g., "RUR", "USD").
     * Corresponds to the 'salary.currency' field.
     */
    public String currency;

    /**
     * A flag indicating whether the salary is specified before tax (gross).
     * If true, the salary is gross. If false, it's net. Can be null.
     * Corresponds to the 'salary.gross' field.
     */
    public Boolean gross;
}