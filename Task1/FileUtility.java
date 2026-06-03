package Task1;

import java.io.*;
import java.util.Scanner;

/**
 * Advanced File Handling Utility
 *
 * This application demonstrates various file operations in Java,
 * including file creation, reading, writing, appending, searching,
 * modifying, deleting, and generating file statistics.
 *
 * Author: Your Name
 * Internship: CODTECH
 * Task: File Handling Utility
 */
public class FileUtility {

    // Scanner object used throughout the application for user input
    static Scanner sc = new Scanner(System.in);

    /**
     * Creates a new file if it does not already exist.
     *
     * @param fileName Name of the file to be created
     */
    public static void createFile(String fileName) {
        try {
            File file = new File(fileName);

            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }

        } catch (IOException e) {
            System.out.println("Error while creating file: " + e.getMessage());
        }
    }

    /**
     * Writes user-provided content into the file.
     * Existing content will be overwritten.
     *
     * @param fileName Name of the file to write data into
     */
    public static void writeFile(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {

            System.out.println("Enter content:");
            String content = sc.nextLine();

            writer.write(content);

            System.out.println("Data written successfully.");

        } catch (IOException e) {
            System.out.println("Error while writing file: " + e.getMessage());
        }
    }

    /**
     * Appends new content to the end of an existing file.
     * Existing data remains unchanged.
     *
     * @param fileName Name of the file where content will be appended
     */
    public static void appendFile(String fileName) {
        try (FileWriter writer = new FileWriter(fileName, true)) {

            System.out.println("Enter text to append:");
            String content = sc.nextLine();

            writer.write("\n" + content);

            System.out.println("Data appended successfully.");

        } catch (IOException e) {
            System.out.println("Error while appending file: " + e.getMessage());
        }
    }

    /**
     * Reads and displays all contents of the file.
     *
     * @param fileName Name of the file to be read
     */
    public static void readFile(String fileName) {
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            System.out.println("\n========== FILE CONTENT ==========");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }

    /**
     * Searches for a specific word or phrase within the file.
     * Displays whether the text was found.
     *
     * @param fileName Name of the file to search
     */
    public static void searchText(String fileName) {
        try {

            System.out.print("Enter word to search: ");
            String search = sc.nextLine();

            BufferedReader reader =
                    new BufferedReader(new FileReader(fileName));

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {

                if (line.contains(search)) {
                    found = true;
                    break;
                }
            }

            reader.close();

            if (found) {
                System.out.println("Search text found in file.");
            } else {
                System.out.println("Search text not found.");
            }

        } catch (IOException e) {
            System.out.println("Error during search operation: " + e.getMessage());
        }
    }

    /**
     * Replaces an existing word or phrase with new text
     * throughout the file.
     *
     * @param fileName Name of the file to be modified
     */
    public static void modifyText(String fileName) {
        try {

            System.out.print("Enter text to replace: ");
            String oldText = sc.nextLine();

            System.out.print("Enter replacement text: ");
            String newText = sc.nextLine();

            File file = new File(fileName);

            BufferedReader reader =
                    new BufferedReader(new FileReader(file));

            StringBuilder content = new StringBuilder();
            String line;

            /*
             * Read the entire file line by line,
             * replace occurrences of oldText with newText,
             * and store updated content in StringBuilder.
             */
            while ((line = reader.readLine()) != null) {
                content.append(line.replace(oldText, newText))
                       .append("\n");
            }

            reader.close();

            FileWriter writer = new FileWriter(file);

            // Write updated content back to the file
            writer.write(content.toString());
            writer.close();

            System.out.println("File updated successfully.");

        } catch (IOException e) {
            System.out.println("Error while modifying file: " + e.getMessage());
        }
    }

    /**
     * Calculates and displays file statistics.
     * Statistics include:
     * - Number of lines
     * - Number of words
     * - Number of characters
     *
     * @param fileName Name of the file to analyze
     */
    public static void fileStatistics(String fileName) {
        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader(fileName));

            int lines = 0;
            int words = 0;
            int chars = 0;

            String line;

            while ((line = reader.readLine()) != null) {

                lines++;
                chars += line.length();
                words += line.split("\\s+").length;
            }

            reader.close();

            System.out.println("\n========== FILE STATISTICS ==========");
            System.out.println("Total Lines      : " + lines);
            System.out.println("Total Words      : " + words);
            System.out.println("Total Characters : " + chars);

        } catch (IOException e) {
            System.out.println("Error while generating statistics: " + e.getMessage());
        }
    }

    /**
     * Deletes the specified file from the system.
     *
     * @param fileName Name of the file to delete
     */
    public static void deleteFile(String fileName) {

        File file = new File(fileName);

        if (file.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("Unable to delete file.");
        }
    }

    /**
     * Main method - Entry point of the application.
     *
     * Displays a menu-driven interface that allows users
     * to perform different file operations repeatedly until
     * they choose to exit the program.
     */
    public static void main(String[] args) {

        String fileName = "Task1File.txt";

        // Create file when application starts
        createFile(fileName);

        while (true) {

            System.out.println("\n===== FILE HANDLING UTILITY =====");
            System.out.println("1. Write File");
            System.out.println("2. Append File");
            System.out.println("3. Read File");
            System.out.println("4. Search Text");
            System.out.println("5. Modify Text");
            System.out.println("6. File Statistics");
            System.out.println("7. Delete File");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            /*
             * Execute the selected operation
             * based on the user's menu choice.
             */
            switch (choice) {

                case 1:
                    writeFile(fileName);
                    break;

                case 2:
                    appendFile(fileName);
                    break;

                case 3:
                    readFile(fileName);
                    break;

                case 4:
                    searchText(fileName);
                    break;

                case 5:
                    modifyText(fileName);
                    break;

                case 6:
                    fileStatistics(fileName);
                    break;

                case 7:
                    deleteFile(fileName);
                    break;

                case 8:
                    System.out.println("Program terminated successfully.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}