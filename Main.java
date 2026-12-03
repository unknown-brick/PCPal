import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String DEFAULT_SAVE_FILE = "saved_build.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PartCatalog catalog = new PartCatalog();
        Build currentBuild = new Build();
        BuildStorage storage = new BuildStorage(DEFAULT_SAVE_FILE);

        boolean running = true;
        while (running) {
            displayMenu();
            System.out.println("       How can I help?");
            int choice = readInt(scanner, "       Enter your choice: ", 1, 6);

            switch (choice) {
                case 1 -> chooseComponentsMenu(scanner, catalog, currentBuild);
                case 2 -> runCompatibilityCheck(currentBuild);
                case 3 -> viewBuildSummary(currentBuild);
                case 4 -> saveCurrentBuild(storage, currentBuild);
                case 5 -> currentBuild = loadSavedBuild(storage, currentBuild);
                case 6 -> {
                    System.out.println("Exiting PCPal. Happy building!");
                    running = false;
                }
            }
        }
        scanner.close();
    }

    public static void displayMenu() {
        System.out.println("\n==========================================");
        System.out.println("=      PCPal - Smart PC Build Checker    =");
        System.out.println("==========================================");
        System.out.println("=      1. Choose Components              =");
        System.out.println("=      2. Check Build Compatibility      =");
        System.out.println("=      3. View Cost & Power Summary      =");
        System.out.println("=      4. Save Build                     =");
        System.out.println("=      5. Load Build                     =");
        System.out.println("=      6. Exit                           =");
        System.out.println("==========================================");
    }

    private static void chooseComponentsMenu(Scanner scanner, PartCatalog catalog, Build build) {
        System.out.println("\n==========================================");
        System.out.println("=            Choose Components           =");
        System.out.println("==========================================");
        System.out.println("=         1. Browse by Category          =");
        System.out.println("=     2. Input / Type Component Name     =");
        System.out.println("==========================================");
        int method = readInt(scanner, "           Enter your choice: ", 1, 2);

        if (method == 1) {
            selectComponentByCategory(scanner, catalog, build);
        } else {
            inputComponentByName(scanner, catalog, build);
        }
    }

    private static void selectComponentByCategory(Scanner scanner, PartCatalog catalog, Build build) {
        String[] categories = {"CPU", "Motherboard", "RAM", "GPU", "PSU", "Storage", "Case"};
        System.out.println("\n==========================================");
        System.out.println("=            Select a Category           =");
        System.out.println("==========================================");
        for (int i = 0; i < categories.length; i++) {
            System.out.printf("=      %d. %-31s=%n", i + 1, categories[i]);
        }
        System.out.println("==========================================");

        int catChoice = readInt(scanner, "       Enter your choice: ", 1, categories.length);
        String selectedCategory = categories[catChoice - 1];
        ArrayList<Component> options = catalog.getByCategory(selectedCategory);

        if (options.isEmpty()) {
            System.out.println("No parts available in this category.");
            return;
        }

        String header = "Available " + selectedCategory + "s";
        ArrayList<String> lines = new ArrayList<>();
        int maxLen = header.length();

        for (int i = 0; i < options.size(); i++) {
            String row = String.format("%d. %s", i + 1, options.get(i));
            lines.add(row);
            if (row.length() > maxLen) {
                maxLen = row.length();
            }
        }

        String border = "=".repeat(maxLen);
        System.out.println("\n" + border);
        System.out.println(header);
        System.out.println(border);
        for (String row : lines) {
            System.out.println(row);
        }
        System.out.println(border);

        int partChoice = readInt(scanner, "Choose part number: ", 1, options.size());
        Component chosen = options.get(partChoice - 1);

        placeComponentInBuild(scanner, build, chosen);
    }

    private static void inputComponentByName(Scanner scanner, PartCatalog catalog, Build build) {
        System.out.println("\n==========================================");
        System.out.println("=       Input / Type Component Name      =");
        System.out.println("==========================================");
        System.out.print("Enter component name (or brand + name): ");
        String query = scanner.nextLine().trim();

        if (query.isEmpty()) {
            System.out.println("Input cannot be empty.");
            return;
        }

        Component matched = catalog.findExactMatch(query);

        if (matched == null) {
            Component suggestion = catalog.findClosestMatch(query);
            System.out.println("Sorry, couldn't recognize inputted component.");

            if (suggestion != null) {
                System.out.println("Did you mean: " + suggestion + "?");
                if (readYesNo(scanner, "Confirm selection? (Y/N): ")) {
                    matched = suggestion;
                } else {
                    System.out.println("Component not added.");
                    return;
                }
            } else {
                System.out.println("No close match found in catalog. Try browsing the category list or check spelling.");
                return;
            }
        }

        placeComponentInBuild(scanner, build, matched);
    }

    private static void placeComponentInBuild(Scanner scanner, Build build, Component chosen) {
        Component existing = build.getByCategory(chosen.getCategory());

        if (existing != null) {
            System.out.println("You already have a component in this category.");
            if (!readYesNo(scanner, "Would you like to replace it? (Y/N): ")) {
                System.out.println("Kept existing " + chosen.getCategory() + ".");
                return;
            }
        }

        build.addPart(chosen);
        System.out.println("Added to build: " + chosen.getName());
    }

    private static void runCompatibilityCheck(Build build) {
        if (build.getParts().isEmpty()) {
            System.out.println("Your build is currently empty. Add components first!");
            return;
        }

        try {
            boolean compatible = build.checkCompatibility();
            if (compatible) {
                System.out.println("[COMPATIBLE] All selected components work together!");
            }
        } catch (IncompatibleComponentException e) {
            System.out.println("[INCOMPATIBLE] Issues detected:");
            System.out.println("- " + e.getMessage());
        }
    }

    private static void viewBuildSummary(Build build) {
        ArrayList<Component> parts = build.getParts();
        ArrayList<String> lines = new ArrayList<>();
        int maxLen = "Current Build Summary".length();

        if (parts.isEmpty()) {
            lines.add("No parts selected yet.");
        } else {
            for (Component p : parts) {
                String itemLine = "• " + p;
                lines.add(itemLine);
                if (itemLine.length() > maxLen) {
                    maxLen = itemLine.length();
                }
            }
        }

        String costLine = String.format("Total Estimated Cost : $%.2f", build.getTotalPrice());
        String powerLine = String.format("Total Power Draw     : %dW", build.getTotalPowerDraw());
        maxLen = Math.max(maxLen, Math.max(costLine.length(), powerLine.length()));

        String border = "=".repeat(maxLen);
        System.out.println("\n" + border);
        System.out.println("Current Build Summary");
        System.out.println(border);
        for (String line : lines) {
            System.out.println(line);
        }
        System.out.println(costLine);
        System.out.println(powerLine);
        System.out.println(border);
    }

    private static void saveCurrentBuild(BuildStorage storage, Build build) {
        if (build.getParts().isEmpty()) {
            System.out.println("Cannot save an empty build.");
            return;
        }
        try {
            storage.saveBuild(build);
            System.out.println("Build saved successfully to " + storage.getFilePath());
        } catch (IOException e) {
            System.out.println("Error saving build: " + e.getMessage());
        }
    }

    private static Build loadSavedBuild(BuildStorage storage, Build fallbackBuild) {
        try {
            Build loaded = storage.loadBuild();
            System.out.println("Build loaded successfully from " + storage.getFilePath());
            return loaded;
        } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Failed to load build: " + e.getMessage());
            return fallbackBuild;
        }
    }

    private static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.printf("Please enter a number between %d and %d.%n", min, max);
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static boolean readYesNo(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("YES")) {
                return true;
            }
            if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("NO")) {
                return false;
            }
            System.out.println("Invalid input. Please enter Y or N.");
        }
    }
}