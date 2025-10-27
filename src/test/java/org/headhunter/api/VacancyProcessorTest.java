package org.headhunter.api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.headhunter.api.model.Experience;
import org.headhunter.api.model.Salary;
import org.headhunter.api.model.Snippet;
import org.headhunter.api.model.Vacancy;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class VacancyProcessorTest {

    private VacancyProcessor vacancyProcessor;

    @BeforeEach
    void setUp() {
        Map<String, List<String>> themes = new HashMap<>();
        themes.put("Backend", Arrays.asList("java", "backend"));
        themes.put("QA", Arrays.asList("qa", "testing"));
        vacancyProcessor = new VacancyProcessor(themes);
    }

    @Test
    void testCalculateProfitabilityScore_withFullSalaryAndExperience() {
        Vacancy vacancy = new Vacancy();
        vacancy.salary = new Salary();
        vacancy.salary.from = 100000;
        vacancy.salary.to = 150000;
        vacancy.experience = new Experience();
        vacancy.experience.id = "between1And3"; // Score bonus: 3.0

        // Average salary = 125000. Score = (125000 / 1000.0) + 3.0 = 125.0 + 3.0 = 128.0
        double expectedScore = 128.0;
        double actualScore = vacancyProcessor.calculateProfitabilityScore(vacancy);

        assertEquals(expectedScore, actualScore, 0.001);
    }

    @Test
    void testCalculateProfitabilityScore_withoutSalary() {
        Vacancy vacancy = new Vacancy();
        vacancy.salary = null;
        vacancy.experience = new Experience();
        vacancy.experience.id = "noExperience"; // Score bonus: 5.0

        double expectedScore = 5.0;
        double actualScore = vacancyProcessor.calculateProfitabilityScore(vacancy);

        assertEquals(expectedScore, actualScore, 0.001);
    }

    @Test
    void testCategorizeVacancy_singleTheme() {
        Vacancy vacancy = new Vacancy();
        vacancy.name = "Senior Java Developer";
        vacancy.snippet = new Snippet();
        vacancy.snippet.requirement = "Experience with Spring and backend services.";

        List<String> themes = vacancyProcessor.categorizeVacancy(vacancy);

        assertNotNull(themes);
        assertEquals(1, themes.size());
        assertTrue(themes.contains("Backend"));
    }

    @Test
    void testCategorizeVacancy_multipleThemes() {
        Vacancy vacancy = new Vacancy();
        vacancy.name = "Automation QA Engineer (Java)";
        vacancy.snippet = new Snippet();
        vacancy.snippet.requirement = "We are testing a backend application.";

        List<String> themes = vacancyProcessor.categorizeVacancy(vacancy);

        assertNotNull(themes);
        assertEquals(2, themes.size());
        assertTrue(themes.contains("Backend"));
        assertTrue(themes.contains("QA"));
    }

    @Test
    void testCategorizeVacancy_noThemes() {
        Vacancy vacancy = new Vacancy();
        vacancy.name = "Project Manager";
        vacancy.snippet = new Snippet();
        vacancy.snippet.requirement = "Manages the team.";

        List<String> themes = vacancyProcessor.categorizeVacancy(vacancy);

        assertNotNull(themes);
        assertTrue(themes.isEmpty());
    }
}
