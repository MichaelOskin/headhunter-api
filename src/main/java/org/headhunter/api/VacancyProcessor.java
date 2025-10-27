package org.headhunter.api;

import org.headhunter.api.model.Vacancy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * Processes vacancy data, including categorization by themes and profitability scoring.
 */
public class VacancyProcessor {

    private static final double SALARY_SCORE_DIVISOR = 1000.0;
    private static final double EXPERIENCE_SCORE_NO_EXPERIENCE = 5.0;
    private static final double EXPERIENCE_SCORE_1_TO_3_YEARS = 3.0;
    private static final double EXPERIENCE_SCORE_3_TO_6_YEARS = 1.0;
    private static final double EXPERIENCE_SCORE_OVER_6_YEARS = 0.5;

    private static final String EXP_ID_NO_EXPERIENCE = "noExperience";
    private static final String EXP_ID_1_TO_3_YEARS = "between1And3";
    private static final String EXP_ID_3_TO_6_YEARS = "between3And6";
    private static final String EXP_ID_OVER_6_YEARS = "moreThan6";

    private final Map<String, List<String>> themes;

    public VacancyProcessor(Map<String, List<String>> themes) {
        this.themes = themes;
    }


    /**
     * Categorizes a given vacancy into themes based on keywords found in its name, requirements, and responsibilities.
     *
     * @param vacancy The vacancy to categorize.
     * @return A list of themes that the vacancy belongs to.
     */
    public List<String> categorizeVacancy(Vacancy vacancy) {
        List<String> identifiedThemes = new ArrayList<>();
        String text = (vacancy.name != null ? vacancy.name.toLowerCase() : "") +
                      (vacancy.snippet != null && vacancy.snippet.requirement != null ? vacancy.snippet.requirement.toLowerCase() : "") +
                      (vacancy.snippet != null && vacancy.snippet.responsibility != null ? vacancy.snippet.responsibility.toLowerCase() : "");

        for (Map.Entry<String, List<String>> entry : themes.entrySet()) {
            String themeName = entry.getKey();
            List<String> keywords = entry.getValue();
            for (String keyword : keywords) {
                if (text.contains(keyword.trim())) {
                    identifiedThemes.add(themeName);
                    break; // Move to the next theme once a keyword is found
                }
            }
        }
        return identifiedThemes;
    }


    /**
     * Calculates a profitability score for a given vacancy.
     * The score is based on salary and experience, with higher salary contributing positively
     * and certain experience levels contributing differently.
     *
     * @param vacancy The vacancy for which to calculate the score.
     * @return The calculated profitability score.
     */
    public double calculateProfitabilityScore(Vacancy vacancy) {
        double score = 0.0;

        // Salary component (Profit)
        if (vacancy.salary != null) {
            double averageSalary = 0.0;
            if (vacancy.salary.from != null && vacancy.salary.to != null) {
                averageSalary = (vacancy.salary.from + vacancy.salary.to) / 2.0;
            } else if (vacancy.salary.from != null) {
                averageSalary = vacancy.salary.from;
            } else if (vacancy.salary.to != null) {
                averageSalary = vacancy.salary.to;
            }

            // Simple scaling for salary (adjust as needed)
            score += averageSalary / SALARY_SCORE_DIVISOR;
        }

        // Experience component (Difficulty - inverse relationship with profitability/desirability)
        if (vacancy.experience != null && vacancy.experience.id != null) {
            switch (vacancy.experience.id) {
                case EXP_ID_NO_EXPERIENCE:
                    score += EXPERIENCE_SCORE_NO_EXPERIENCE;
                    break;
                case EXP_ID_1_TO_3_YEARS:
                    score += EXPERIENCE_SCORE_1_TO_3_YEARS;
                    break;
                case EXP_ID_3_TO_6_YEARS:
                    score += EXPERIENCE_SCORE_3_TO_6_YEARS;
                    break;
                case EXP_ID_OVER_6_YEARS:
                    score += EXPERIENCE_SCORE_OVER_6_YEARS;
                    break;
            }
        }

        // Placeholder for other factors like location, technologies, etc.
        // For now, this is a basic score.
        return score;
    }
}