package org.headhunter.api;

import org.headhunter.api.cli.GetDetailsCommand;
import org.headhunter.api.cli.VacancySearchOptions;
import org.headhunter.api.contract.*;
import org.headhunter.api.exception.ApiClientException;
import org.headhunter.api.exception.ConfigurationException;
import org.headhunter.api.model.Vacancy;
import org.headhunter.api.model.VacancyList;
import org.headhunter.api.request.VacancySearchRequest;
import org.headhunter.api.output.ConsolePrinter;
import org.headhunter.api.output.CsvWriter;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.stream.Collectors;


/**
 * The main entry point for the command-line application.
 * This class is responsible for parsing command-line arguments and executing the appropriate actions.
 */
@Command(name = "headhunter-analyzer", mixinStandardHelpOptions = true, version = "HeadHunter Analyzer 1.0",
        description = "Analyzes vacancies from HeadHunter API.", subcommands = {GetDetailsCommand.class})
public class CliApp implements Callable<Integer> {

    private static final int DEFAULT_DISPLAY_LIMIT = 20;

    @Mixin
    VacancySearchOptions searchOptions = new VacancySearchOptions();

    private VacancyProcessor vacancyProcessor;
    private final HeadHunterApiClient client;

    public CliApp() throws IOException {
        this.client = new HeadHunterApiClient();
    }

    // Constructor for testing with a mock client
    public CliApp(HeadHunterApiClient client) {
        this.client = client;
    }

    public HeadHunterApiClient getClient() {
        return client;
    }


        /**
         * The main logic of the command-line application.
         *
         * @return The exit code of the application.
         */
        @Override

        public Integer call() {
            try {
                VacancyService vacancyService = new VacancyService(client);
                Map<String, List<String>> themes = ThemeConfigParser.parse(searchOptions.themesFile);
                vacancyProcessor = new VacancyProcessor(themes);
                Map<String, ApiParameter> apiContract = ApiContractParser.parse(searchOptions.apiContract);
                        List<OutputColumn> outputContract = OutputContractParser.parse(searchOptions.outputContract);
                
                        String resolvedArea = AreaMapper.getAreaId(searchOptions.area);

                VacancySearchRequest.Builder requestBuilder = new VacancySearchRequest.Builder()
                        .withText(searchOptions.text)
                        .withArea(resolvedArea)
                        .withExperience(searchOptions.experience)
                        .withSchedule(searchOptions.schedule)
                        .withEmployment(searchOptions.employment);
                if (searchOptions.onlyWithSalary != null) {
                    requestBuilder.withOnlyWithSalary(searchOptions.onlyWithSalary);
                }
                        if (searchOptions.salary != null) {
                            requestBuilder.withSalary(searchOptions.salary, searchOptions.currency);
                        }
                System.out.println("Searching for vacancies...");
                List<Vacancy> vacanciesToProcess;
                int totalFound;
                if (searchOptions.fetchAll) {
                    vacanciesToProcess = vacancyService.searchAllVacancies(requestBuilder.build(), apiContract);
                    totalFound = vacanciesToProcess.size();
                } else {
                    VacancyList vacancyList = client.searchVacancies(requestBuilder.build(), apiContract);
                    vacanciesToProcess = vacancyList.items != null ? new ArrayList<>(vacancyList.items) : new ArrayList<>();
                    if (searchOptions.text != null && !searchOptions.text.isEmpty()) {
                        vacanciesToProcess = vacanciesToProcess.stream()
                                .filter(v -> v.name != null && v.name.toLowerCase().contains(searchOptions.text.toLowerCase()))
                                .collect(Collectors.toList());
                    }
                    totalFound = vacancyList.found;
                }

                if (searchOptions.sortByProfitability) {
                    vacanciesToProcess.sort(Comparator.comparingDouble((Vacancy v) -> vacancyProcessor.calculateProfitabilityScore(v)).reversed());
                }

                if (searchOptions.fetchFullDetails) {
                    System.out.println("Fetching full details for " + vacanciesToProcess.size() + " vacancies...");
                    Path outputDir = null;
                    if (searchOptions.outputDir != null) {
                        outputDir = Paths.get(searchOptions.outputDir);
                        Files.createDirectories(outputDir);
                        System.out.println("Saving JSON files to: " + outputDir.toAbsolutePath());
                    }

                    for (int i = 0; i < vacanciesToProcess.size(); i++) {
                        Vacancy vacancy = vacanciesToProcess.get(i);
                        System.out.printf("Fetching details for vacancy %d of %d: %s (ID: %s)%n", (i + 1), vacanciesToProcess.size(), vacancy.name, vacancy.id);
                        String rawJson = client.getVacancyDetailsRaw(vacancy.id);
                        if (outputDir != null) {
                            Path outputFile = outputDir.resolve(vacancy.id + ".json");
                            try (PrintWriter out = new PrintWriter(new FileWriter(outputFile.toFile()))) {
                                out.println(rawJson);
                            }
                        } else {
                            System.out.println("--- START JSON FOR VACANCY " + vacancy.id + " ---");
                            System.out.println(rawJson);
                            System.out.println("--- END JSON FOR VACANCY " + vacancy.id + " ---");
                        }

                        if (i < vacanciesToProcess.size() - 1) {
                            try {
                                long averageMillis = searchOptions.delay * 1000L;
                                long minMillis = averageMillis / 2;
                                long maxMillis = averageMillis + minMillis;
                                long randomDelayMillis = minMillis + (long) (Math.random() * (maxMillis - minMillis + 1));
                                System.out.printf("Delaying for %.2f seconds...%n", randomDelayMillis / 1000.0);
                                Thread.sleep(randomDelayMillis);
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                System.err.println("Delay interrupted. Aborting.");
                                break;
                            }
                        }
                    }
                    System.out.println("Done fetching full details.");
                } else {
                    if (searchOptions.outputFile != null) {
                        CsvWriter csvWriter = new CsvWriter(vacancyProcessor);
                        csvWriter.write(vacanciesToProcess, outputContract, searchOptions.outputFile);
                        System.out.println("Results saved to " + searchOptions.outputFile);
                    } else {
                        ConsolePrinter consolePrinter = new ConsolePrinter(vacancyProcessor);
                        consolePrinter.print(vacanciesToProcess, totalFound, searchOptions.fetchAll ? vacanciesToProcess.size() : DEFAULT_DISPLAY_LIMIT);
                    }
                }
                return 0;
                    } catch (ConfigurationException | ApiClientException e) {
                        System.err.println("Error: " + e.getMessage());
                        if (e.getCause() != null) {
                            System.err.println("Caused by: " + e.getCause().getMessage());
                        }
                        return 1;
                    } catch (Exception e) {
                        System.err.println("An unexpected error occurred: " + e.getMessage());
                        e.printStackTrace(); // For unexpected errors, it's useful to see the stack trace
                        return 1;
                    }

        }



    /**
     * The main entry point of the application.
     *
     * @param args The command-line arguments.
     */
    public static void main(String[] args) {
        int exitCode;
        try {
            exitCode = new CommandLine(new CliApp()).execute(args);
        } catch (IOException e) {
            System.err.println("Failed to initialize application: " + e.getMessage());
            exitCode = 1;
        }
        System.exit(exitCode);
    }
}