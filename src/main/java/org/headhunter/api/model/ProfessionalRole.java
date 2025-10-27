package org.headhunter.api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents a professional role associated with a vacancy.
 * Corresponds to an object in the 'professional_roles' array in the HeadHunter API response.
 * @see <a href="https://api.hh.ru/openapi/redoc#tag/Vakansii/operation/get-vacancy">HH API Vacancy Schema</a>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfessionalRole {
    /**
     * The identifier of the professional role.
     * Corresponds to the 'professional_roles[].id' field.
     */
    public String id;

    /**
     * The name of the professional role (e.g., "Программист, разработчик").
     * Corresponds to the 'professional_roles[].name' field.
     */
    public String name;
}