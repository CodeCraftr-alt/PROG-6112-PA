# PROG_PA Project

This project contains two Java applications: LibraryApp and TVSeriesManagement, along with their respective unit tests.

## Project Structure

- `Library App/`
  - `LibraryApp.java`: Main class for the library book report application.
- `TV Series/`
  - `TVSeriesManagement.java`: Main class for the TV series management application.
- `tests/`
  - `LibraryApptest.java`: Unit tests for LibraryApp.
  - `TVSeriesManagementtest.java`: (Currently empty) Placeholder for additional tests for TVSeriesManagement.

## Prerequisites

- Java Development Kit (JDK) installed (version 8 or higher).
- Ensure `javac` and `java` are in your PATH.

## Compilation

Compile the main classes:

```bash
javac "Library App/LibraryApp.java"
javac "TV Series/TVSeriesManagement.java"
```

Compile the test classes:

```bash
javac -cp "Library App" tests/LibraryApptest.java
```

## Running the Applications

### LibraryApp

Run the library book report:

```bash
java -cp "Library App" LibraryApp
```

This will display a report of sample books.

### TVSeriesManagement

Run the TV series management menu:

```bash
java -cp "TV Series" TVSeriesManagement
```

Follow the on-screen prompts to capture, search, update, delete series, or print reports.

**Note:** If running from VSCode, ensure the classpath includes the "TV Series" directory. The correct classpath is `-cp "TV Series"`, not the default bin directory if the classes are compiled in subdirectories.

## Running Tests

### TVSeriesManagement Tests

The TVSeriesManagement class includes built-in unit tests. Run them with:

```bash
java -cp "TV Series" TVSeriesManagement test
```

### LibraryApp Tests

Run the unit tests for LibraryApp:

```bash
java -ea -cp "Library App:tests" LibraryApptest
```

Note: The `-ea` flag enables Java assertions, which are used in the test methods.

## Test Coverage

- **TVSeriesManagement**: Tests cover capturing, searching, updating, deleting series, and age restriction validation.
- **LibraryApp**: Tests cover Book, Fiction, and NonFiction classes, including constructors, getters, and getDetails() methods.

All tests should pass if the implementations are correct.

## Notes

- The project uses default packages (no package declarations).
- Directory names contain spaces, so use quotes in commands.
- For TVSeriesManagement, the application uses console input; run in an interactive terminal.
- If using an IDE, ensure the classpath includes the respective directories.


## References 

- Lowe, D. (2005) Java All-in-One Desk Reference for Dummies. Hoboken, NJ: Wiley Publishing, Inc. ISBN 9780764589614. Available at: Wiley (Accessed: 25 August 2025).
- Farrell, J. (2016) Java Programming. 8th ed. Boston, MA: Cengage Learning. ISBN 9781285856919. Available at: Cengage (Accessed: 28 August 2025).
- Farrell, J. (2019) Java Programming. 9th ed. Boston, MA: Cengage Learning. ISBN 9781337397070. Available at: Cengage (Accessed:  30 August 2025).
- OpenAI (2025) ChatGPT [Java]. Available at: https://chat.openai.com/ (Accessed: 5 September 2025).

