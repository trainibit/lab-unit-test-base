package com.trainibit.first_api.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class GenerationUtil {
    public static String determinateGeneration(String birthdate) {

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate fecha = LocalDate.parse(birthdate, formatter);
            int year = fecha.getYear();

            if (year > 1945 && year < 1965) {
                return "Baby Boomer";
            } else if (year > 1964 && year < 1981) {
                return "Generation X";
            } else if (year > 1980 && year < 1997) {
                return "Generation Y (Millennials)";
            } else if (year > 1996 && year < 2013) {
                return "Generation Z";
            } else if (year > 2012) {
                return "Generation Alpha";
            } else {
                return "Generation Before Babby boomers";
            }
        } catch (DateTimeParseException e) {
            return "Invalid date format";
        }
    }
}
