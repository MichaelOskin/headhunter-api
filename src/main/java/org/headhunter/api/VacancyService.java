package org.headhunter.api;

import org.headhunter.api.contract.ApiParameter;
import org.headhunter.api.exception.ApiClientException;
import org.headhunter.api.model.Vacancy;
import org.headhunter.api.model.VacancyList;
import org.headhunter.api.request.VacancySearchRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * A service for searching and retrieving vacancies.
 * This class provides methods for searching all vacancies that match the search criteria.
 */
public class VacancyService {

    private final HeadHunterApiClient apiClient;

    public VacancyService(HeadHunterApiClient apiClient) {
        this.apiClient = apiClient;
    }


    /**
     * Searches for all vacancies that match the search criteria.
     * This method paginates through all the pages of the search results and returns a single list of all vacancies.
     *
     * @param originalRequest The original vacancy search request.
     * @param contract The API contract.
     * @return A list of all vacancies matching the search criteria.
     * @throws ApiClientException If an error occurs while searching for vacancies.
     */
    public List<Vacancy> searchAllVacancies(VacancySearchRequest originalRequest, Map<String, ApiParameter> contract) {
        try {
            List<Vacancy> allVacancies = new ArrayList<>();
            int page = 0;
            int totalPages = 1; // Initialize to 1 to enter the loop

            while (page < totalPages) {
                System.out.printf("Fetching page %d of %d...%n", page + 1, totalPages);
                VacancySearchRequest.Builder currentPageRequestBuilder = new VacancySearchRequest.Builder()
                        .withText(originalRequest.getText())
                        .withArea(originalRequest.getArea())
                        .withExperience(originalRequest.getExperience())
                        .withSchedule(originalRequest.getSchedule())
                        .withEmployment(originalRequest.getEmployment());

                            if (originalRequest.getSalary() != null) {
                                currentPageRequestBuilder.withSalary(originalRequest.getSalary(), originalRequest.getCurrency());
                            }
                currentPageRequestBuilder.withPage(page);
                currentPageRequestBuilder.withPerPage(100); // Max per_page for HH API

                VacancyList pageResult = apiClient.searchVacancies(currentPageRequestBuilder.build(), contract);

                if (pageResult != null && pageResult.items != null) {
                    allVacancies.addAll(pageResult.items);
                    totalPages = pageResult.pages;
                    page++;
                } else {
                    break; // No more results or error
                }
            }
            return allVacancies;
        } catch (ApiClientException e) {
            throw new ApiClientException("Failed to fetch all vacancies", e);
        }
    }
}