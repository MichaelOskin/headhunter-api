# HeadHunter-Analyzer

A powerful command-line tool for searching, filtering, and analyzing job vacancies from the HeadHunter API (hh.ru).

## Features

- **Advanced Search:** Search for vacancies using text queries and various filters.
- **Flexible Filtering:** Filter results by salary, experience, location, employment type, and schedule.
- **Thematic Analysis:** Automatically categorize vacancies into themes (e.g., Backend, Frontend, QA) based on keywords.
- **Profitability Score:** Calculates a score for each vacancy based on salary and required experience to identify the most "profitable" offers.
- **Pagination Handling:** Fetch all available pages of vacancies for comprehensive analysis.
- **Sorting:** Sort results by the calculated profitability score.
- **CSV Output:** Save search results to a CSV file for further processing.
- **User-configurable:** Themes and API parameters are defined in external configuration files (`themes.yaml`, `api_contract.xml`, `areas.yaml`) for easy customization and extension.
- **Rich CLI:** Built with `picocli` for a user-friendly experience, including colorful output and detailed help messages.

## Requirements

- Java 21 or higher
- Gradle 8.0 or higher

## Installation and Build

1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd headhunter-analyzer
   ```

2. **Build the project using Gradle:**
   ```bash
   ./gradlew build
   ```
   This will download all necessary dependencies and compile the source code.
3. **JavaDoc if needed**
   The project's JavaDoc documentation is generated in English.
    ```bash
    javadoc -d docs/javadoc -sourcepath src/main/java -classpath "$CLASSPATH" -subpackages org.strategyCalculator
    ```

## Usage

The application is run via the Gradle `run` task, with arguments passed using the `--args` flag.

### Command-Line Options

```
Usage: headhunter-analyzer [-fhVp] [--only-with-salary] [-a=<area>]
                           [--currency=<currency>] [-e=<experience>]
                           [--employment=<employment>] [-o=<outputFile>]
                           [-s=<salary>] [--schedule=<schedule>] [-t=<text>]
```

- `-t, --text=<text>`: The search text for vacancies (e.g., "Java developer").
- `-a, --area=<area>`: The area ID or name for the search (e.g., `1` for Moscow, or "Москва"). Defaults to `1`.
- `-s, --salary=<salary>`: The desired salary.
- `--currency=<currency>`: The currency for the salary (e.g., `RUR`, `USD`, `EUR`).
- `--only-with-salary`: A flag to show only vacancies where a salary is specified.
- `-e, --experience=<experience>`: Required experience level. Valid values:
    - `noExperience`
    - `between1And3`
    - `between3And6`
    - `moreThan6`
- `--schedule=<schedule>`: Work schedule (e.g., `fullDay`, `flexible`, `remote`).
- `--employment=<employment>`: Employment type (e.g., `full`, `part`, `project`).
- `-f, --fetch-all`: Fetch all available pages of vacancies.
- `-p, --sort-by-profitability`: Sort the results by profitability score in descending order.
- `-o, --output-file=<outputFile>`: Output results to a specified CSV file.
- `-h, --help`: Show the help message and exit.
- `-V, --version`: Print version information and exit.

### Examples

**1. Search for "Python developer" in Saint Petersburg:**
```bash
./gradlew run --args="--text 'Python developer' --area 'Санкт-Петербург'"
```

**2. Search for remote vacancies for a QA Engineer with 1 to 3 years of experience, fetching all pages and sorting by profitability:**
```bash
./gradlew run --args="--text 'QA Engineer' --schedule remote --experience between1And3 --fetch-all --sort-by-profitability"
```

**3. Search for any job in Moscow with a salary of at least 150,000 RUR, and save to a CSV file:**
```bash
./gradlew run --args="--area Москва --salary 150000 --currency RUR --only-with-salary --output-file moscow_high_salary.csv"
```

## Configuration

The application's flexibility comes from its external configuration files.

### Theme Configuration (`src/main/resources/themes.yaml`)

This file allows you to define which keywords belong to which job theme. The application uses this to categorize the found vacancies.

**Format:**
```yaml
Theme Name:
  - keyword1
  - keyword2
  - "keyword with spaces"
```

**Example:**
```yaml
Backend Development:
  - java
  - spring
  - kotlin
  - backend
```
You can easily add new themes or modify keywords to tailor the analysis to your needs.

### Area Configuration (`src/main/resources/areas.yaml`)

This file maps human-readable area names to their corresponding HeadHunter API IDs. You can extend this file with more cities as needed.

**Format:**
```yaml
areas:
  City Name: "ID"
  "City With Spaces": "ID"
```

**Example:**
```yaml
areas:
  Москва: "1"
  "Санкт-Петербург": "2"
```

### API Contract (`src/main/resources/api_contract.xml`)

This file defines the mapping between the application's internal field names and the parameter names used by the HeadHunter API. This makes the application resilient to API changes and easy to extend.

**Format:**
```xml
<parameters>
    <parameter apiName="api_parameter_name" fieldName="java_class_field_name" />
</parameters>
```

To add a new filter, you would:
1. Add the new parameter to this XML file.
2. Add the corresponding field and builder method to `VacancySearchRequest.java`.
3. Add the new `@Option` to `CliApp.java` (or `VacancySearchOptions.java` if it's a search-related option).