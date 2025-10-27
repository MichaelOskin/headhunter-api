package org.headhunter.api.cli;

import org.headhunter.api.CliApp;
import org.headhunter.api.HeadHunterApiClient;
import picocli.CommandLine.Command;
import picocli.CommandLine.ParentCommand;
import picocli.CommandLine.Parameters;

import java.util.concurrent.Callable;


/**
 * Command for fetching the full raw JSON for a specific vacancy by its ID.
 */
@Command(name = "get-details", description = "Fetches the full raw JSON for a specific vacancy by its ID.")
public class GetDetailsCommand implements Callable<Integer> {

    @Parameters(index = "0", description = "The ID of the vacancy to fetch.")
    private String vacancyId;

    @ParentCommand
    private CliApp parent; // Injected by picocli


    /**
     * Executes the command to fetch vacancy details.
     *
     * @return The exit code of the command.
     * @throws Exception If an error occurs during execution.
     */
    @Override
    public Integer call() throws Exception {
        HeadHunterApiClient client = parent.getClient();
        String vacancyDetailsJson = client.getVacancyDetailsRaw(vacancyId);
        System.out.println(vacancyDetailsJson);
        return 0;
    }
}
