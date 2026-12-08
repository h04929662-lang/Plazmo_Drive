package com.plazmodrive.api.util;

import java.time.LocalDate;

public final class InputValidation {
    public static final int MAX_TEXT_LENGTH = 255;

    private InputValidation() {
    }

    public static boolean isDigits(String value) {
        return value != null && value.matches("[0-9]+");
    }

    public static boolean isValidBirthDate(LocalDate value) {
        return value != null && !value.isAfter(LocalDate.now());
    }

    public static boolean isValidVehicleYear(Integer year) {
        return year == null || year >= 1900 && year <= 2100;
    }

    public static boolean fitsTextLimit(String value) {
        return value == null || value.trim().length() <= MAX_TEXT_LENGTH;
    }

    public static boolean isValidReservationRange(LocalDate start, LocalDate end) {
        return start != null && end != null && !end.isBefore(start);
    }
}
