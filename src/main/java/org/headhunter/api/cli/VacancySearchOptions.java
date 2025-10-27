package org.headhunter.api.cli;

import picocli.CommandLine.Option;


/**
 * Command line options for vacancy search.
 */
public class VacancySearchOptions {

    @Option(names = {"-t", "--text"}, description = "The search text for vacancies.")
    public String text = "";

    @Option(names = {"-a", "--area"}, description = "The area ID or name for the search (e.g., 1 for Moscow, or \"Москва\").")
    public String area = "1"; // Default to Moscow

    @Option(names = {"-s", "--salary"}, description = "The desired salary.")
    public Integer salary;

    @Option(names = "--currency", description = "The currency for the salary (e.g., RUR, USD).")
    public String currency;

    @Option(names = "--only-with-salary", description = "Show only vacancies with specified salary.")
    public Boolean onlyWithSalary;

    @Option(names = {"-e", "--experience"}, description = "Required experience level (noExperience, between1And3, between3And6, moreThan6).")
    public String experience;

    @Option(names = "--schedule", description = "Work schedule (e.g., fullDay, flexible, remote).")
    public String schedule;

    @Option(names = "--employment", description = "Employment type (e.g., full, part, project).")
    public String employment;

    @Option(names = {"-f", "--fetch-all"}, description = "Fetch all available pages of vacancies.")
    public boolean fetchAll = false;

    @Option(names = {"-p", "--sort-by-profitability"}, description = "Sort the results by profitability score in descending order.")
    public boolean sortByProfitability = false;

    @Option(names = {"-o", "--output-file"}, description = "Output results to a specified CSV file.")
    public String outputFile;

    @Option(names = "--fetch-full-details", description = "Fetch and output the full raw JSON for each vacancy found.")
    public boolean fetchFullDetails = false;

    @Option(names = "--delay", description = "Average delay in seconds between fetching full details. The actual delay will be randomized between 50% and 150% of this value.", defaultValue = "1")
    public int delay = 1;

    @Option(names = "--output-dir", description = "Directory to save full vacancy JSON files to (used with --fetch-full-details).")
    public String outputDir;

    @Option(names = "--themes-file", description = "Path to the themes configuration YAML file.", defaultValue = "themes.yaml")
    public String themesFile;

    @Option(names = "--api-contract", description = "Path to the API contract XML file.", defaultValue = "api_contract.xml")
    public String apiContract;

    @Option(names = "--output-contract", description = "Path to the output contract XML file for CSV generation.", defaultValue = "output_contract.xml")
    public String outputContract;
}
