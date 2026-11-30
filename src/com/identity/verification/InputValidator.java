package com.identity.verification;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;

public class InputValidator {

    public static boolean isValidCNIC(String cnic) {
        if (cnic == null) {
            return false;
        }
        return cnic.trim().matches("\\d{13}|\\d{5}-\\d{7}-\\d");
    }

    public static boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }


    public static boolean isValidDate(String dateOfBirth) {

    if (dateOfBirth == null || dateOfBirth.trim().isEmpty()) {
        return false;
    }
    try {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);

        LocalDate date = LocalDate.parse(dateOfBirth, formatter);

        return !date.isAfter(LocalDate.now());

    } catch (DateTimeParseException e) {

        return false;
    }
}
}