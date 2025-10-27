package org.headhunter.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.headhunter.api.model.VacancyList;
import org.headhunter.api.request.VacancySearchRequest;
import picocli.CommandLine;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CliAppIntegrationTest {

    @Mock
    private HeadHunterApiClient mockApiClient;

    private final String outputCsvPath = "test_output.csv";

    @BeforeEach
    void setUp() {
        ObjectMapper objectMapper = new ObjectMapper();
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("sample_vacancies.json")) {
            VacancyList vacancyList = objectMapper.readValue(inputStream, VacancyList.class);
            when(mockApiClient.searchVacancies(any(VacancySearchRequest.class), any())).thenReturn(vacancyList);
        } catch (Exception e) {
            fail("Failed to set up test: " + e.getMessage());
        }
    }

    @AfterEach
    void tearDown() throws Exception {
        Files.deleteIfExists(Paths.get(outputCsvPath));
    }

    @Test
    void testCsvOutputGeneration() throws Exception {
        CliApp app = new CliApp(mockApiClient);
        String[] args = {"--output-file", outputCsvPath, "--text", "test"};

        new CommandLine(app).execute(args);

        File outputFile = new File(outputCsvPath);
        assertTrue(outputFile.exists(), "CSV file should be created");

        List<String> lines = Files.readAllLines(outputFile.toPath());
        assertEquals(3, lines.size(), "CSV file should have a header and two data rows");

        assertEquals("ID,Name,Employer,Salary From,Salary To,Currency,URL,Requirements,Responsibilities,themes,profitabilityScore", lines.get(0));
        assertTrue(lines.get(1).startsWith("12345,Test Java Developer,Test Employer 1,100000,150000,RUR"));
        assertTrue(lines.get(2).startsWith("67890,Test Python Developer,Test Employer 2,,,"));
    }

    @Test
    void testSortByProfitability() throws Exception {
        CliApp app = new CliApp(mockApiClient);
        String[] args = {"--sort-by-profitability", "--output-file", outputCsvPath};

        new CommandLine(app).execute(args);

        List<String> lines = Files.readAllLines(Paths.get(outputCsvPath));
        assertTrue(lines.get(1).contains("Data Scientist"));
        assertTrue(lines.get(2).contains("Test Java Developer"));
        assertTrue(lines.get(3).contains("Test Python Developer"));
    }

    @Test
    void testFilterByExperience() {
        CliApp app = new CliApp(mockApiClient);
        String[] args = {"--experience", "noExperience"};

        new CommandLine(app).execute(args);

        ArgumentCaptor<VacancySearchRequest> captor = ArgumentCaptor.forClass(VacancySearchRequest.class);
        verify(mockApiClient).searchVacancies(captor.capture(), any());
        assertEquals("noExperience", captor.getValue().getExperience());
    }

    @Test
    void testFilterByOnlyWithSalary() {
        CliApp app = new CliApp(mockApiClient);
        String[] args = {"--only-with-salary"};

        new CommandLine(app).execute(args);

        ArgumentCaptor<VacancySearchRequest> captor = ArgumentCaptor.forClass(VacancySearchRequest.class);
        verify(mockApiClient).searchVacancies(captor.capture(), any());
        assertTrue(captor.getValue().getOnlyWithSalary());
    }
}