package org.headhunter.api.output;

import org.headhunter.api.VacancyProcessor;
import org.headhunter.api.contract.OutputColumn;
import org.headhunter.api.model.Vacancy;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


/**
 * A utility class for writing vacancies to a CSV file.
 */
public class CsvWriter {

    private final VacancyProcessor vacancyProcessor;

    public CsvWriter(VacancyProcessor vacancyProcessor) {
        this.vacancyProcessor = vacancyProcessor;
    }


    /**
     * Writes a list of vacancies to a CSV file.
     *
     * @param vacancies The list of vacancies to write.
     * @param outputContract The output contract, which defines the columns of the CSV file.
     * @param filePath The path to the CSV file.
     * @throws IOException If an I/O error occurs.
     */
    public void write(List<Vacancy> vacancies, List<OutputColumn> outputContract, String filePath) throws IOException {
        List<String> headers = outputContract.stream().map(OutputColumn::header).collect(Collectors.toList());
        headers.add("themes");
        headers.add("profitabilityScore");

        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println(headers.stream().map(this::escapeCsv).collect(Collectors.joining(",")));

            for (Vacancy vacancy : vacancies) {
                List<String> row = new ArrayList<>();
                for (OutputColumn column : outputContract) {
                    row.add(escapeCsv(getNestedProperty(vacancy, column.fieldPath()).orElse("")));
                }
                row.add(escapeCsv(String.join("; ", vacancyProcessor.categorizeVacancy(vacancy))));
                row.add(String.format("%.2f", vacancyProcessor.calculateProfitabilityScore(vacancy)));

                pw.println(String.join(",", row));
            }
        }
    }

    private Optional<String> getNestedProperty(Object obj, String path) {
        try {
            Object current = obj;
            for (String fieldName : path.split("\\.")) {
                if (current == null) {
                    return Optional.empty();
                }
                java.lang.reflect.Field field = current.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                current = field.get(current);
            }
            return Optional.ofNullable(current).map(Object::toString);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            return Optional.empty();
        }
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        String escaped = value.replace("\"", "\"\"");
        if (escaped.contains(",") || escaped.contains("\n") || escaped.contains("\r") || escaped.contains("\"")) {
            return "\"" + escaped + "\"";
        }
        return escaped;
    }
}
