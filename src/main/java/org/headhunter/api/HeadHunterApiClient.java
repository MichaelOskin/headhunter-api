package org.headhunter.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.headhunter.api.contract.ApiParameter;
import org.headhunter.api.exception.ApiClientException;
import org.headhunter.api.model.Vacancy;
import org.headhunter.api.model.VacancyList;
import org.headhunter.api.request.VacancySearchRequest;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;


/**
 * A client for interacting with the HeadHunter API.
 * This class provides methods for searching vacancies and retrieving vacancy details.
 */
public class HeadHunterApiClient {

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public HeadHunterApiClient() {
        this.httpClient = HttpClient.newBuilder().build();
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }


    /**
     * Searches for vacancies based on the provided search request and API contract.
     *
     * @param request The vacancy search request.
     * @param contract The API contract.
     * @return A list of vacancies matching the search criteria.
     * @throws ApiClientException If an error occurs while searching for vacancies.
     */
    public VacancyList searchVacancies(VacancySearchRequest request, Map<String, ApiParameter> contract) {
        try {
            Map<String, String> params = request.toMap(contract);
            StringBuilder urlBuilder = new StringBuilder(ApiConstants.BASE_URL_RU + "/vacancies");
            if (!params.isEmpty()) {
                urlBuilder.append("?");
                params.forEach((key, value) -> urlBuilder.append(key).append("=").append(URLEncoder.encode(value, StandardCharsets.UTF_8)).append("&"));
                urlBuilder.deleteCharAt(urlBuilder.length() - 1);
            }

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(urlBuilder.toString()))
                    .header("User-Agent", AppConfig.getUserAgent())
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(response.body(), VacancyList.class);
        } catch (IOException | InterruptedException e) {
            throw new ApiClientException("Failed to search vacancies", e);
        }
    }


    /**
     * Retrieves the details of a specific vacancy.
     *
     * @param vacancyId The ID of the vacancy to retrieve.
     * @return The vacancy details.
     * @throws ApiClientException If an error occurs while retrieving the vacancy details.
     */
    public Vacancy getVacancyDetails(String vacancyId) {
        try {
            String rawJson = getVacancyDetailsRaw(vacancyId);
            return objectMapper.readValue(rawJson, Vacancy.class);
        } catch (IOException e) {
            throw new ApiClientException("Failed to parse vacancy details for ID: " + vacancyId, e);
        }
    }


    /**
     * Retrieves the raw JSON response for a specific vacancy.
     *
     * @param vacancyId The ID of the vacancy to retrieve.
     * @return The raw JSON response as a string.
     * @throws ApiClientException If an error occurs while retrieving the vacancy details.
     */
    public String getVacancyDetailsRaw(String vacancyId) {
        try {
            String url = ApiConstants.BASE_URL_RU + "/vacancies/" + vacancyId;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("User-Agent", AppConfig.getUserAgent())
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new ApiClientException("Failed to get raw vacancy details for ID: " + vacancyId, e);
        }
    }
}