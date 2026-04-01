package learn.solar.ui;

import learn.solar.data.DataException;
import learn.solar.models.Material;
import learn.solar.models.Panel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class View {

    private final Scanner console = new Scanner(System.in);

    void displayHeader() {
        System.out.println("Solar Panel Management");
    }

    public int selectMenuOption() {
        while (true) {
            System.out.println("""
                    
                    Menu:
                    
                    1. Find Panels By Section
                    2. Add Panel
                    3. Update Panel
                    4. Delete Panel
                    5. Exit
                    
                    Please Select [1-5]:
                    """);

            String input = console.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= 1 && choice <= 5) {
                    return choice; // valid choice
                } else {
                    System.out.println("Invalid choice. Enter a number from 1 to 5.\n");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a number from 1 to 5.\n");
            }
        }
    }
    void displayMessage(String message) {
        System.out.println(message);
    }

    void displayPanels(List<Panel> panels) {
        if (panels.isEmpty()) {
            System.out.println();
            System.out.println("No Panels Found.\n");
            return;
        }

        for (Panel p : panels) {
            System.out.printf("ID:%d | Section:%s | Row:%d | Column:%d | Year:%d | Material:%s | Tracking:%b%n",
                    p.getId(), p.getSection(), p.getRow(), p.getColumn(),
                    p.getInstallationYear(), p.getMaterial(), p.isTracking());
        }
    }


    public void displayErrors(List<String> errors) {
        for (String error : errors) {
            System.out.println();
            System.out.println("Error: " + error);
        }
    }

    public String chooseSection(List<String> sections) {
        if (sections == null || sections.isEmpty()) {
            sections = new ArrayList<>();
            sections.add("Main");
            sections.add("Upper Hill");
            sections.add("Lower Hill");
        }

        // Show available sections for guidance
        System.out.println("---Available Sections---");
        for (String s : sections) {
            System.out.println(s);
        }

        System.out.print("Enter the section name: ");
        String input = console.nextLine().trim();

        // Validate non-empty input
        if (input.isEmpty()) {
            System.out.println("Section name cannot be empty.");
            return chooseSection(sections); // retry
        }

        return input; // user-entered section
    }
    int promptId() {
        System.out.println("Enter Panel Id: ");
        return Integer.parseInt(console.nextLine());
    };


    public Panel makePanel() throws DataException {
        System.out.println("Add Panel");

        List<String> sections = new ArrayList<>();
        sections.add("Main");
        sections.add("Upper Hill");
        sections.add("Lower Hill");
        String section = chooseSection(sections);

        System.out.println("Row [1-250]: ");
        int row = Integer.parseInt(console.nextLine());

        System.out.println("Column [1-250]: ");
        int column = Integer.parseInt(console.nextLine());

        System.out.println("Installation Year (must be in past): ");
        int year = Integer.parseInt(console.nextLine());

        Material material = chooseMaterial();
        System.out.println("Tracking (true/false): ");
        boolean tracking = Boolean.parseBoolean(console.nextLine());

        return new Panel(0, section, row, column, year, material, tracking);
    }

    public Panel editPanel(Panel panelToUpdate) throws DataException {
        System.out.println("---Update Panel---");

        int id = panelToUpdate.getId();

        List<String> sections = new ArrayList<>();
        sections.add("Main");
        sections.add("Upper Hill");
        sections.add("Lower Hill");
        String section = chooseSection(sections);

        System.out.println("Row [1-250]");
        int row = Integer.parseInt(console.nextLine());

        System.out.println("Column [1-250]: ");
        int column = Integer.parseInt(console.nextLine());

        System.out.println("Installation Year (must be in past): ");
        int year = Integer.parseInt(console.nextLine());

        Material material = chooseMaterial();
        System.out.println("Tracking (true/false): ");
        boolean tracking = Boolean.parseBoolean(console.nextLine());

        return new Panel(id, section, row, column, year, material, tracking);
    }

    private Material chooseMaterial() {
        Material[] materials = Material.values();

        while (true) {
            System.out.println("Material Options: ");
            for (int i = 0; i < materials.length; i++) {
                System.out.printf("%d. %s%n", i + 1, materials[i]);
            }

            System.out.print("Select Material: ");
            String input = console.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= 1 && choice <= materials.length) {
                    return materials[choice - 1]; // valid choice
                } else {
                    System.out.println("Invalid choice. Enter a number between 1 and " + materials.length + ".\n");
                }

            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a number between 1 and " + materials.length + ".\n");
            }
        }
    }
}

