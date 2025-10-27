package org.headhunter.api.contract;

/**
 * Represents a column in the output CSV file.
 *
 * @param fieldPath The path to the field in the Vacancy object.
 * @param header The header of the column in the CSV file.
 */
public record OutputColumn(String fieldPath, String header) {
}
