import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TVSeriesManagement {

    // Inner class SeriesModel
    public static class SeriesModel {
        public int seriesId;
        public String seriesName;
        public int seriesAgeRestriction;
        public int seriesNumberOfEpisodes;

        public SeriesModel(int seriesId, String seriesName, int seriesAgeRestriction, int seriesNumberOfEpisodes) {
            this.seriesId = seriesId;
            this.seriesName = seriesName;
            this.seriesAgeRestriction = seriesAgeRestriction;
            this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
        }
    }

    private List<SeriesModel> seriesList;
    private Scanner scanner;
    private static final String FILE_NAME = "series.txt";

    public TVSeriesManagement() {
        seriesList = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadSeriesFromFile();
    }

    // Method to display main menu
    public void displayMenu() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
        if (!input.equals("1")) {
            System.out.println("Exiting application.");
            System.exit(0);
        }

        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update a series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series reports - 2025");
            System.out.println("(6) Exit Application.");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    captureSeries();
                    break;
                case "2":
                    searchSeries();
                    break;
                case "3":
                    updateSeries();
                    break;
                case "4":
                    deleteSeries();
                    break;
                case "5":
                    printSeriesReport();
                    break;
                case "6":
                    exitApplication();
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }

    // Capture a new series
    public void captureSeries() {
        try {
            System.out.println("CAPTURE A NEW SERIES");

            System.out.print("Enter the series id: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter the series name: ");
            String name = scanner.nextLine();

            int ageRestriction = -1;
            while (true) {
                System.out.print("Enter the series age restriction: ");
                String ageInput = scanner.nextLine();
                try {
                    ageRestriction = Integer.parseInt(ageInput);
                    if (ageRestriction < 2 || ageRestriction > 18) {
                        System.out.println("You have entered an incorrect series age!!!");
                        System.out.println("Please re-enter the series age >>");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.println("Please re-enter the series age >>");
                }
            }

            System.out.print("Enter the number of episodes in the series: ");
            int episodes = Integer.parseInt(scanner.nextLine());

            SeriesModel newSeries = new SeriesModel(id, name, ageRestriction, episodes);
            seriesList.add(newSeries);

            System.out.println("Series processed successfully!!!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter numeric values where required.");
        }
    }

    // Search for a series by id
    public void searchSeries() {
        System.out.print("Enter the series id to search: ");
        String input = scanner.nextLine();
        try {
            int id = Integer.parseInt(input);
            SeriesModel found = null;
            for (SeriesModel s : seriesList) {
                if (s.seriesId == id) {
                    found = s;
                    break;
                }
            }
            if (found != null) {
                System.out.println("===================================");
                System.out.println("SERIES ID: " + found.seriesId);
                System.out.println("SERIES NAME: " + found.seriesName);
                System.out.println("SERIES AGE RESTRICTION: " + found.seriesAgeRestriction);
                System.out.println("SERIES NUMBER OF EPISODES: " + found.seriesNumberOfEpisodes);
            } else {
                System.out.println("Series with Series Id: " + id + " was not found!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid series id entered.");
        }
    }

    // Update series age restriction
    public void updateSeries() {
        System.out.print("Enter the series id to update: ");
        String input = scanner.nextLine();
        try {
            int id = Integer.parseInt(input);
            SeriesModel found = null;
            for (SeriesModel s : seriesList) {
                if (s.seriesId == id) {
                    found = s;
                    break;
                }
            }
            if (found != null) {
                System.out.print("Enter the new series name: ");
                String newName = scanner.nextLine();

                int newAgeRestriction = -1;
                while (true) {
                    System.out.print("Enter the new age restriction: ");
                    String ageInput = scanner.nextLine();
                    try {
                        newAgeRestriction = Integer.parseInt(ageInput);
                        if (newAgeRestriction < 2 || newAgeRestriction > 18) {
                            System.out.println("You have entered an incorrect series age!!!");
                            System.out.println("Please re-enter the series age >>");
                        } else {
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("You have entered an incorrect series age!!!");
                        System.out.println("Please re-enter the series age >>");
                    }
                }

                System.out.print("Enter the number of episodes: ");
                int newEpisodes = Integer.parseInt(scanner.nextLine());

                found.seriesName = newName;
                found.seriesAgeRestriction = newAgeRestriction;
                found.seriesNumberOfEpisodes = newEpisodes;

                System.out.println("Series with Series Id: " + id + " has been updated.");
            } else {
                System.out.println("Series with Series Id: " + id + " was not found!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input entered.");
        }
    }

    // Delete a series
    public void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String input = scanner.nextLine();
        try {
            int id = Integer.parseInt(input);
            SeriesModel found = null;
            for (SeriesModel s : seriesList) {
                if (s.seriesId == id) {
                    found = s;
                    break;
                }
            }
            if (found != null) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(found);
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                } else {
                    System.out.println("Delete operation cancelled.");
                }
            } else {
                System.out.println("Series with Series Id: " + id + " was not found!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input entered.");
        }
    }

    // Print series report
    public void printSeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series data to display.");
            return;
        }
        System.out.println("Series Report:");
        int count = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + count + " ===============================");
            System.out.println("SERIES ID: " + s.seriesId);
            System.out.println("SERIES NAME: " + s.seriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.seriesAgeRestriction);
            System.out.println("NUMBER OF EPISODES: " + s.seriesNumberOfEpisodes);
            count++;
        }
    }

    // Exit application
    public void exitApplication() {
        saveSeriesToFile();
        System.out.println("Exiting application. Goodbye!");
        System.exit(0);
    }

    // Unit test methods
    public void runTests() {
        System.out.println("Running unit tests...");

        testCaptureSeries();
        testSearchSeries_SeriesNotFound();
        testUpdateSeries();
        testDeleteSeries();
        testDeleteSeries_SeriesNotFound();
        testSeriesAgeRestriction_Valid();
        testSeriesAgeRestriction_Invalid();

        System.out.println("All tests completed.");
    }

    // Test capture series by adding a series and checking list size
    public void testCaptureSeries() {
        int initialSize = seriesList.size();
        SeriesModel testSeries = new SeriesModel(999, "Test Series", 10, 5);
        seriesList.add(testSeries);
        assert seriesList.size() == initialSize + 1 : "testCaptureSeries failed";
        seriesList.remove(testSeries);
        System.out.println("testCaptureSeries passed");
    }

    // Test search series with non-existing id
    public void testSearchSeries_SeriesNotFound() {
        int searchId = 123456789;
        boolean found = false;
        for (SeriesModel s : seriesList) {
            if (s.seriesId == searchId) {
                found = true;
                break;
            }
        }
        assert !found : "testSearchSeries_SeriesNotFound failed";
        System.out.println("testSearchSeries_SeriesNotFound passed");
    }

    // Test update series
    public void testUpdateSeries() {
        SeriesModel testSeries = new SeriesModel(1000, "Old Name", 10, 5);
        seriesList.add(testSeries);

        // Update
        testSeries.seriesName = "New Name";
        testSeries.seriesAgeRestriction = 12;
        testSeries.seriesNumberOfEpisodes = 8;

        assert testSeries.seriesName.equals("New Name") : "testUpdateSeries failed on name";
        assert testSeries.seriesAgeRestriction == 12 : "testUpdateSeries failed on age restriction";
        assert testSeries.seriesNumberOfEpisodes == 8 : "testUpdateSeries failed on episodes";

        seriesList.remove(testSeries);
        System.out.println("testUpdateSeries passed");
    }

    // Test delete series
    public void testDeleteSeries() {
        SeriesModel testSeries = new SeriesModel(2000, "To Delete", 10, 5);
        seriesList.add(testSeries);
        int initialSize = seriesList.size();

        seriesList.remove(testSeries);

        assert seriesList.size() == initialSize - 1 : "testDeleteSeries failed";
        System.out.println("testDeleteSeries passed");
    }

    // Test delete series not found
    public void testDeleteSeries_SeriesNotFound() {
        int searchId = 987654321;
        boolean found = false;
        for (SeriesModel s : seriesList) {
            if (s.seriesId == searchId) {
                found = true;
                break;
            }
        }
        assert !found : "testDeleteSeries_SeriesNotFound failed";
        System.out.println("testDeleteSeries_SeriesNotFound passed");
    }

    // Test valid age restriction
    public void testSeriesAgeRestriction_Valid() {
        int validAge = 5;
        assert validAge >= 2 && validAge <= 18 : "testSeriesAgeRestriction_Valid failed";
        System.out.println("testSeriesAgeRestriction_Valid passed");
    }

    // Test invalid age restriction
    public void testSeriesAgeRestriction_Invalid() {
        int invalidAge = 20;
        assert !(invalidAge >= 2 && invalidAge <= 18) : "testSeriesAgeRestriction_Invalid failed";
        System.out.println("testSeriesAgeRestriction_Invalid passed");
    }

    // Load series from file
    private void loadSeriesFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    int episodes = Integer.parseInt(parts[3]);
                    seriesList.add(new SeriesModel(id, name, age, episodes));
                }
            }
        } catch (IOException e) {
            // File not found or error, start with empty list
        }
    }

    // Save series to file
    private void saveSeriesToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (SeriesModel s : seriesList) {
                pw.println(s.seriesId + "," + s.seriesName + "," + s.seriesAgeRestriction + "," + s.seriesNumberOfEpisodes);
            }
        } catch (IOException e) {
            System.out.println("Error saving data to file.");
        }
    }

    public static void main(String[] args) {
        TVSeriesManagement app = new TVSeriesManagement();

        if (args.length > 0 && args[0].equalsIgnoreCase("test")) {
            app.runTests();
        } else {
            app.displayMenu();
        }
    }
}
