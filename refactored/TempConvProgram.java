package Assignment4.example;

import java.util.Scanner;

/**
 * A console-based temperature conversion application.
 * Supports conversions between Celsius, Fahrenheit, and Kelvin.
 * Follows clean code principles: meaningful names, no duplication, input validation.
 */
public class TempConvProgram {

    // Conversion constants to avoid magic numbers
    private static final double FAHRENHEIT_OFFSET = 32.0;
    private static final double FAHRENHEIT_MULTIPLIER = 9.0 / 5.0;
    private static final double KELVIN_OFFSET = 273.15;

    // Menu and message constants (DRY)
    private static final String WELCOME_MESSAGE = "Welcome to the Temperature Converter App!";
    private static final String MENU_OPTION_1 = "1. Convert Celsius to Fahrenheit";
    private static final String MENU_OPTION_2 = "2. Convert Fahrenheit to Celsius";
    private static final String MENU_OPTION_3 = "3. Convert Celsius to Kelvin";
    private static final String MENU_OPTION_4 = "4. Exit";
    private static final String CHOICE_PROMPT_MESSAGE = "Enter your choice (1-4): ";
    private static final String INVALID_CHOICE_MESSAGE = "Invalid choice. Please enter a number between 1 and 4.";
    private static final String INVALID_TEMPERATURE_MESSAGE = "Invalid input. Please enter a valid number.";
    private static final String ENTER_TEMPERATURE_PROMPT = "Enter the temperature value: ";
    private static final String RESULT_PREFIX_C_TO_F = "Fahrenheit: ";
    private static final String RESULT_PREFIX_F_TO_C = "Celsius: ";
    private static final String RESULT_PREFIX_C_TO_K = "Kelvin: ";
    private static final String GOODBYE_MESSAGE = "Thank you for using the Temperature Converter. Goodbye!";

    private static final int MIN_MENU_CHOICE = 1;
    private static final int MAX_MENU_CHOICE = 4;
    private static final int EXIT_CHOICE = 4;

    /**
     * Converts Celsius to Fahrenheit using the formula: F = (C * 9/5) + 32.
     *
     * @param celsius Temperature in Celsius
     * @return Temperature in Fahrenheit
     */
    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * FAHRENHEIT_MULTIPLIER) + FAHRENHEIT_OFFSET;
    }

    /**
     * Converts Fahrenheit to Celsius using the formula: C = (F - 32) * 5/9.
     *
     * @param fahrenheit Temperature in Fahrenheit
     * @return Temperature in Celsius
     */
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - FAHRENHEIT_OFFSET) * (1.0 / FAHRENHEIT_MULTIPLIER);
    }

    /**
     * Converts Celsius to Kelvin using the formula: K = C + 273.15.
     *
     * @param celsius Temperature in Celsius
     * @return Temperature in Kelvin
     */
    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }

    /**
     * Displays the main menu options to the console.
     */
    private static void displayMenu() {
        System.out.println(MENU_OPTION_1);
        System.out.println(MENU_OPTION_2);
        System.out.println(MENU_OPTION_3);
        System.out.println(MENU_OPTION_4);
    }

    /**
     * Reads and validates an integer menu choice from the user.
     * Loops until a valid choice (1-4) is entered.
     *
     * @param scanner Input scanner
     * @return Valid menu choice
     */
    private static int getValidMenuChoice(Scanner scanner) {
        int choice;
        while (true) {
            try {
                System.out.print(CHOICE_PROMPT_MESSAGE);
                choice = scanner.nextInt();
                if (choice >= MIN_MENU_CHOICE && choice <= MAX_MENU_CHOICE) {
                    return choice;
                } else {
                    System.out.println(INVALID_CHOICE_MESSAGE);
                }
            } catch (Exception e) {
                System.out.println(INVALID_CHOICE_MESSAGE);
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    /**
     * Reads and validates a double temperature value from the user.
     * Loops until a valid number is entered (handles non-numeric input).
     *
     * @param scanner Input scanner
     * @return Valid temperature value
     */
    private static double getValidTemperature(Scanner scanner) {
        while (true) {
            try {
                System.out.print(ENTER_TEMPERATURE_PROMPT);
                return scanner.nextDouble();
            } catch (Exception e) {
                System.out.println(INVALID_TEMPERATURE_MESSAGE);
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    /**
     * Performs the selected temperature conversion and prints the result.
     *
     * @param choice  Menu choice (1-3)
     * @param scanner Input scanner
     */
    private static void performConversion(int choice, Scanner scanner) {
        double inputTemperature;
        double result;

        switch (choice) {
            case 1:
                inputTemperature = getValidTemperature(scanner);
                result = convertCelsiusToFahrenheit(inputTemperature);
                System.out.println(RESULT_PREFIX_C_TO_F + result);
                break;
            case 2:
                inputTemperature = getValidTemperature(scanner);
                result = convertFahrenheitToCelsius(inputTemperature);
                System.out.println(RESULT_PREFIX_F_TO_C + result);
                break;
            case 3:
                inputTemperature = getValidTemperature(scanner);
                result = convertCelsiusToKelvin(inputTemperature);
                System.out.println(RESULT_PREFIX_C_TO_K + result);
                break;
            default:
                // Should not reach here due to validation
                break;
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println(WELCOME_MESSAGE);

            while (true) {
                displayMenu();
                int userChoice = getValidMenuChoice(scanner);

                if (userChoice == EXIT_CHOICE) {
                    System.out.println(GOODBYE_MESSAGE);
                    break;
                }

                performConversion(userChoice, scanner);
            }
        } // Auto-closes scanner
    }
}
