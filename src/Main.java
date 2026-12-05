/**
 * Main.java
 * Student: Bibek Devkota
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String answer = "yes";

        System.out.println("===================================");
        System.out.println("  ZIP+4 POSTNET Barcode Generator  ");
        System.out.println("===================================");
        System.out.println();

        // keep running until the user says no
        while (answer.equalsIgnoreCase("yes")) {

            // read the zip code from the user
            String zipCode = "";
            boolean validInput = false;

            // keep asking until a valid zip code is entered
            while (!validInput) {

                System.out.print("Enter a ZIP code (5 or 9 digits): ");
                String input = scanner.nextLine().trim();

                // a dash is only allowed in the 12345-6789 format
                boolean badDash = input.contains("-") && !input.matches("\\d{5}-\\d{4}");

                // remove dash if user typed it (e.g. 12345-6789)
                input = input.replace("-", "");

                // check if all characters are digits
                boolean allDigits = true;
                for (int i = 0; i < input.length(); i++) {
                    if (!Character.isDigit(input.charAt(i))) {
                        allDigits = false;
                    }
                }

                if (badDash) {
                    System.out.println("Error: Use a dash only in the format 12345-6789.");

                } else if (!allDigits) {
                    System.out.println("Error: Please enter digits only.");

                } else if (input.length() == 5) {
                    // pad with 0000 if only 5 digits entered
                    zipCode = input + "0000";
                    validInput = true;
                    System.out.println("5-digit ZIP detected. Using: " + zipCode.substring(0, 5) + "-" + zipCode.substring(5));

                } else if (input.length() == 9) {
                    zipCode = input;
                    validInput = true;

                } else if (input.length() < 5) {
                    System.out.println("Error: ZIP code is too short. Please enter 5 or 9 digits.");

                } else if (input.length() > 9) {
                    System.out.println("Error: ZIP code is too long. Please enter 5 or 9 digits.");

                } else {
                    System.out.println("Error: Please enter exactly 5 or 9 digits.");
                }

                System.out.println();
            }

            // create ZipBarcode object and print the result
            ZipBarcode zb = new ZipBarcode(zipCode);

            System.out.println("ZIP+4 Code  : " + zipCode.substring(0, 5) + "-" + zipCode.substring(5));
            System.out.println("Check Digit : " + zb.getCheckDigit());
            System.out.println("Barcode     : " + zb.getBarcode());
            System.out.println("( | = full bar,  : = short bar )");
            System.out.println();

            // ask if the user wants to go again
            System.out.print("Do you want to enter another ZIP code? (yes/no): ");
            answer = scanner.nextLine().trim();
            System.out.println();
        }

        System.out.println("Goodbye!");
        scanner.close();
    }
}