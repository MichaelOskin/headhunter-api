package org.headhunter.api.output;

import org.headhunter.api.VacancyProcessor;
import org.headhunter.api.model.Vacancy;
import picocli.CommandLine;

import java.util.List;


/**
 * A utility class for printing vacancies to the console.
 */
public class ConsolePrinter {

    private final VacancyProcessor vacancyProcessor;

    public ConsolePrinter(VacancyProcessor vacancyProcessor) {
        this.vacancyProcessor = vacancyProcessor;
    }


    /**
     * Prints a list of vacancies to the console.
     *
     * @param vacancies The list of vacancies to print.
     * @param totalFound The total number of vacancies found.
     * @param displayLimit The maximum number of vacancies to display.
     */
    public void print(List<Vacancy> vacancies, int totalFound, int displayLimit) {
        System.out.println("Found " + totalFound + " vacancies:");
        for (int i = 0; i < Math.min(vacancies.size(), displayLimit); i++) {
            Vacancy vacancy = vacancies.get(i);

            String vacancyName = vacancy.name != null ? vacancy.name : "N/A";
            String employerName = vacancy.employer != null && vacancy.employer.name != null ? vacancy.employer.name : "N/A";
            System.out.println(CommandLine.Help.Ansi.AUTO.string(
                    String.format("@|bold,yellow %d. %s|@ at @|bold,cyan %s|@", (i + 1), vacancyName, employerName))
            );

            if (vacancy.salary != null) {
                String salaryFrom = vacancy.salary.from != null ? "from " + vacancy.salary.from : "";
                String salaryTo = vacancy.salary.to != null ? " to " + vacancy.salary.to : "";
                String currencyStr = vacancy.salary.currency != null ? " " + vacancy.salary.currency : "";

                System.out.println(CommandLine.Help.Ansi.AUTO.string(
                        String.format("     @|green Salary: %s%s%s|@", salaryFrom, salaryTo, currencyStr))
                );
            }

            if (vacancy.alternate_url != null) {
                System.out.println("     URL: " + vacancy.alternate_url);
            }

            List<String> vacancyThemes = vacancyProcessor.categorizeVacancy(vacancy);
            if (!vacancyThemes.isEmpty()) {
                System.out.println(CommandLine.Help.Ansi.AUTO.string(
                        "     @|magenta Themes: " + String.join(", ", vacancyThemes) + "|@")
                );
            }

            double profitabilityScore = vacancyProcessor.calculateProfitabilityScore(vacancy);
            System.out.println(CommandLine.Help.Ansi.AUTO.string(
                    String.format("     @|blue Profitability Score: %.2f|@", profitabilityScore))
            );

            System.out.println("---------------------");
        }
    }
}
