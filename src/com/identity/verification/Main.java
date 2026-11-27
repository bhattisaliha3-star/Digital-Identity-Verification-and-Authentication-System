package com.identity.verification;

import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

import com.identity.verification.model.Identity;
import com.identity.verification.model.NationalID;
import com.identity.verification.model.StudentID;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create manager only once
        IdentityManager manager = new IdentityManager();

        boolean running = true;

        while (running) {

            System.out.println("\n======================================");
            System.out.println(" DIGITAL IDENTITY VERIFICATION SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Register New Identity");
            System.out.println("2. Verify Existing Identity");
            System.out.println("3. retrieve registered information");
            System.out.println("4. Display Registered Identities");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            String choice = input.nextLine().trim();

            switch (choice) {

                case "1":
                    registerIdentity(input, manager);
                    break;

                case "2":
                    verifyIdentity(input, manager);
                    break;

                case "3":
                    retrieveIdentity(input, manager);
                    break;

                case "4":
                    displayIdentities(manager);
                    break;

                case "5":
                    running = false;
                    System.out.println("\nThank you for using our system!");
                    break;

                default:
                    System.out.println("\nInvalid choice. Try again.");
            }
        }

        input.close();
    }

    // Register a new identity
    private static void registerIdentity(
            Scanner input, IdentityManager manager) {

        System.out.println("\n--- NEW IDENTITY REGISTRATION ---");

        System.out.println("1. National ID (CNIC)");
        System.out.println("2. Student ID");

        System.out.print("Choose identity type: ");
        String choice = input.nextLine().trim();

        System.out.print("Enter full name: ");
        String fullName = input.nextLine().trim();

        // === SIMPLE FORM DATE PICKER ===
        String dateOfBirth = pickDateForm(input);
        // ================================

        System.out.print("Enter gender: ");
        String gender = input.nextLine().trim();

        if (fullName.isEmpty()
                || dateOfBirth.isEmpty()
                || gender.isEmpty()) {

            System.out.println("Registration failed: "
                    + "Required details cannot be empty.");
            return;
        }

        Identity identity;

        if (choice.equals("1")) {

            System.out.print("Enter CNIC (13 digits): ");
            String cnic = input.nextLine().trim();

            identity = new NationalID(
                    fullName, dateOfBirth, gender, cnic);

        } else if (choice.equals("2")) {

            System.out.print("Enter Student ID: ");
            String studentID = input.nextLine().trim();

            System.out.print("Enter university name: ");
            String university = input.nextLine().trim();

            identity = new StudentID(
                    fullName, dateOfBirth, gender,
                    studentID, university);

        } else {

            System.out.println("Invalid identity type.");
            return;
        }

        boolean registered = manager.registerIdentity(identity);

        if (registered) {

            System.out.println("\nIdentity registered successfully!");

            System.out.println("\n--- REGISTERED DETAILS ---");
            identity.displayIdentityDetails();

        } else {

            System.out.println("\nIdentity registration failed.");
            System.out.println(
                    "Invalid details or identity already registered.");
        }
    }

    // Verify an existing identity
    private static void verifyIdentity(
            Scanner input, IdentityManager manager) {

        System.out.println("\n--- IDENTITY VERIFICATION ---");

        System.out.println("1. National ID (CNIC)");
        System.out.println("2. Student ID");

        System.out.print("Choose identity type: ");
        String choice = input.nextLine().trim();

        Verification verification = new Verification();

        if (choice.equals("1")) {

            System.out.print("Enter CNIC to verify: ");
            String cnic = input.nextLine().trim();

            NationalID registered = manager.findByCNIC(cnic);

            if (registered == null) {

                System.out.println(
                        "\nIdentity not registered. Please register first.");
                return;
            }

            boolean result = verification.verifyIdentity(
                    registered.getCnicNumber(), cnic);

            if (result) {
                System.out.println(
                        "\nNational ID verified successfully!");
            } else {
                System.out.println("\nIdentity verification failed.");
            }

        } else if (choice.equals("2")) {

            System.out.print("Enter Student ID: ");
            String studentID = input.nextLine().trim();

            System.out.print("Enter university name: ");
            String university = input.nextLine().trim();

            StudentID registered =
                    manager.findByStudentID(studentID, university);

            if (registered == null) {

                System.out.println(
                        "\nIdentity not registered. Please register first.");
                return;
            }

            boolean result = verification.verifyIdentity(
                    registered.getStudentID(), studentID);

            if (result) {
                System.out.println(
                        "\nStudent ID verified successfully!");
            } else {
                System.out.println("\nIdentity verification failed.");
            }

        } else {

            System.out.println("Invalid identity type.");
        }
    }

    // Display all registered identities
    private static void displayIdentities(IdentityManager manager) {

        ArrayList<Identity> identities =
                manager.getRegisteredIdentities();

        System.out.println("\n--- REGISTERED IDENTITIES ---");

        if (identities.isEmpty()) {
            System.out.println("No identities registered yet.");
            return;
        }

        for (int i = 0; i < identities.size(); i++) {

            System.out.println("\nIdentity " + (i + 1));

            identities.get(i).displayIdentityDetails();
        }

        System.out.println("\nTotal registered identities: "
                + manager.getTotalRegisteredIdentities());
    }

    private static void retrieveIdentity(
            Scanner input, IdentityManager manager) {

        System.out.println("\n--- RETRIEVE IDENTITY ---");

        System.out.println("1. National ID (CNIC)");
        System.out.println("2. Student ID");

        System.out.print("Choose identity type: ");
        String choice = input.nextLine().trim();

        if (choice.equals("1")) {

            System.out.print("Enter CNIC: ");
            String cnic = input.nextLine().trim();

            NationalID found = manager.findByCNIC(cnic);

            if (found != null) {
                System.out.println("\nIdentity found!");
                found.displayIdentityDetails();
            } else {
                System.out.println("\nNo registered identity found.");
            }

        } else if (choice.equals("2")) {

            System.out.print("Enter Student ID: ");
            String studentID = input.nextLine().trim();

            System.out.print("Enter University Name: ");
            String university = input.nextLine().trim();

            StudentID found =
                    manager.findByStudentID(studentID, university);

            if (found != null) {
                System.out.println("\nIdentity found!");
                found.displayIdentityDetails();
            } else {
                System.out.println("\nNo registered identity found.");
            }

        } else {
            System.out.println("Invalid identity type.");
        }
    }

    // === SIMPLE FORM DATE PICKER ===
    private static String pickDateForm(Scanner input) {
        LocalDate today = LocalDate.now();

        while (true) {
            System.out.println("\nDate of Birth (or type full date like 01/10/2006 or 1.10.2006):");

            int year;
            while (true) {
                System.out.print("Year (1900-" + today.getYear() + "): ");
                String raw = input.nextLine().trim();

                LocalDate quick = tryParseQuickDate(raw, today);
                if (quick != null) {
                    return confirmDate(input, quick);
                }

                try {
                    year = Integer.parseInt(raw);
                    if (year >= 1900 && year <= today.getYear()) {
                        break;
                    }
                    System.out.println("Enter a year between 1900 and " + today.getYear() + ".");
                } catch (NumberFormatException e) {
                    System.out.println("Enter a 4-digit year (e.g., 2006) or full date (e.g., 01/10/2006).");
                }
            }

            int month;
            while (true) {
                System.out.print("Month (1-12): ");
                String raw = input.nextLine().trim();
                try {
                    month = Integer.parseInt(raw);
                    if (month >= 1 && month <= 12) {
                        break;
                    }
                    System.out.println("Month must be between 1 and 12.");
                } catch (NumberFormatException e) {
                    System.out.println("Enter a number from 1 to 12.");
                }
            }

            int maxDay = YearMonth.of(year, month).lengthOfMonth();
            int day;
            while (true) {
                System.out.print("Day (1-" + maxDay + "): ");
                String raw = input.nextLine().trim();
                try {
                    day = Integer.parseInt(raw);
                    if (day >= 1 && day <= maxDay) {
                        break;
                    }
                    System.out.println("Day must be between 1 and " + maxDay + ".");
                } catch (NumberFormatException e) {
                    System.out.println("Enter a number from 1 to " + maxDay + ".");
                }
            }

            LocalDate chosen = LocalDate.of(year, month, day);
            if (chosen.isAfter(today)) {
                System.out.println("Date of birth cannot be in the future. Try again.");
                continue;
            }

            String confirmed = confirmDate(input, chosen);
            if (confirmed != null) {
                return confirmed;
            }
        }
    }

    private static LocalDate tryParseQuickDate(String raw, LocalDate today) {
        if (!raw.contains("/") && !raw.contains("-") && !raw.contains(".")) {
            return null;
        }
        String normalized = raw.replace(".", "/").replace("-", "/");
        String[] parts = normalized.split("/");
        if (parts.length != 3) {
            return null;
        }
        try {
            int d = Integer.parseInt(parts[0].trim());
            int m = Integer.parseInt(parts[1].trim());
            int y = Integer.parseInt(parts[2].trim());
            if (y < 1900 || y > today.getYear() || m < 1 || m > 12) {
                return null;
            }
            int maxDay = YearMonth.of(y, m).lengthOfMonth();
            if (d < 1 || d > maxDay) {
                return null;
            }
            LocalDate date = LocalDate.of(y, m, d);
            return date.isAfter(today) ? null : date;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String confirmDate(Scanner input, LocalDate date) {
        String monthShort = date.getMonth().toString().substring(0, 3);
        System.out.println("\n+------+------+--------+");
        System.out.println("|  DD  |  MM  |  YYYY  |");
        System.out.printf("|  %02d  |  %02d  |  %04d  |%n",
                date.getDayOfMonth(), date.getMonthValue(), date.getYear());
        System.out.println("+------+------+--------+");
        System.out.println("Selected: " + String.format("%02d", date.getDayOfMonth())
                + " " + monthShort + " " + date.getYear());

        System.out.print("Confirm date? (Y/N, Enter = Y): ");
        String ans = input.nextLine().trim().toUpperCase();
        if (ans.isEmpty() || ans.equals("Y") || ans.equals("YES")) {
            return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        return null;
    }
    // ==================================
}