package org.headhunter.api.contract;

/**
 * Represents a parameter in the API contract.
 *
 * @param apiName The name of the parameter in the API.
 * @param fieldName The name of the field in the request object.
 */
public record ApiParameter(String apiName, String fieldName) {
}