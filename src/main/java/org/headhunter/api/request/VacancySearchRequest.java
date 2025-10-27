package org.headhunter.api.request;

import org.headhunter.api.contract.ApiParameter;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;


/**
 * Represents a request to search for vacancies.
 * This class uses the Builder pattern to create a search request.
 */
public class VacancySearchRequest {

    private final String text;
    private final String area;
    private final Integer salary;
    private final String currency;
    private final Boolean onlyWithSalary;
    private final String experience;
    private final String schedule;
    private final String employment;
    private final Integer page;
    private final Integer perPage;

    private VacancySearchRequest(Builder builder) {
        this.text = builder.text;
        this.area = builder.area;
        this.salary = builder.salary;
        this.currency = builder.currency;
        this.onlyWithSalary = builder.onlyWithSalary;
        this.experience = builder.experience;
        this.schedule = builder.schedule;
        this.employment = builder.employment;
        this.page = builder.page;
        this.perPage = builder.perPage;
    }

    // Getters for all fields
    public String getText() { return text; }
    public String getArea() { return area; }
    public Integer getSalary() { return salary; }
    public String getCurrency() { return currency; }
    public Boolean getOnlyWithSalary() { return onlyWithSalary; }
    public String getExperience() { return experience; }
    public String getSchedule() { return schedule; }
    public String getEmployment() { return employment; }
    public Integer getPage() { return page; }
    public Integer getPerPage() { return perPage; }


    /**
     * Converts the request to a map of API parameters.
     *
     * @param contract The API contract.
     * @return A map of API parameters.
     * @throws IllegalStateException If there is a mismatch between the API contract and the request class fields.
     */
    public Map<String, String> toMap(Map<String, ApiParameter> contract) {
        Map<String, String> map = new HashMap<>();
        for (ApiParameter param : contract.values()) {
            try {
                Field field = this.getClass().getDeclaredField(param.fieldName());
                field.setAccessible(true);
                Object value = field.get(this);
                if (value != null) {
                    map.put(param.apiName(), value.toString());
                }
            } catch (NoSuchFieldException | IllegalAccessException e) {
                // This should not happen if the contract and the class are in sync.
                // It indicates a programmer error (mismatch between contract and class fields).
                throw new IllegalStateException("Mismatch between API contract and request class field", e);
            }
        }
        return map;
    }


    /**
     * A builder for creating {@link VacancySearchRequest} objects.
     */
    public static class Builder {
        private String text;
        private String area;
        private Integer salary;
        private String currency;
        private Boolean onlyWithSalary;
        private String experience;
        private String schedule;
        private String employment;
        private Integer page;
        private Integer perPage;

        /**
         * Sets the search text.
         *
         * @param text The search text.
         * @return The builder.
         */
        public Builder withText(String text) {
            this.text = text;
            return this;
        }

        /**
         * Sets the area.
         *
         * @param area The area.
         * @return The builder.
         */
        public Builder withArea(String area) {
            this.area = area;
            return this;
        }

        /**
         * Sets the salary and currency.
         *
         * @param salary The salary.
         * @param currency The currency.
         * @return The builder.
         */
        public Builder withSalary(Integer salary, String currency) {
            this.salary = salary;
            this.currency = currency;
            return this;
        }

        /**
         * Sets whether to search only for vacancies with a salary.
         *
         * @param onlyWithSalary Whether to search only for vacancies with a salary.
         * @return The builder.
         */
        public Builder withOnlyWithSalary(Boolean onlyWithSalary) {
            this.onlyWithSalary = onlyWithSalary;
            return this;
        }

        /**
         * Sets the experience.
         *
         * @param experience The experience.
         * @return The builder.
         */
        public Builder withExperience(String experience) {
            this.experience = experience;
            return this;
        }

        /**
         * Sets the schedule.
         *
         * @param schedule The schedule.
         * @return The builder.
         */
        public Builder withSchedule(String schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * Sets the employment type.
         *
         * @param employment The employment type.
         * @return The builder.
         */
        public Builder withEmployment(String employment) {
            this.employment = employment;
            return this;
        }

        /**
         * Sets the page number.
         *
         * @param page The page number.
         * @return The builder.
         */
        public Builder withPage(Integer page) {
            this.page = page;
            return this;
        }

        /**
         * Sets the number of vacancies per page.
         *
         * @param perPage The number of vacancies per page.
         * @return The builder.
         */
        public Builder withPerPage(Integer perPage) {
            this.perPage = perPage;
            return this;
        }

        /**
         * Builds the {@link VacancySearchRequest} object.
         *
         * @return The {@link VacancySearchRequest} object.
         */
        public VacancySearchRequest build() {
            return new VacancySearchRequest(this);
        }
    }
}