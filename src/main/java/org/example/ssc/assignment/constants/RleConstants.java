package org.example.ssc.assignment.constants;

import lombok.experimental.UtilityClass;

@UtilityClass
public class RleConstants {
    public static final String WELCOME_PROMPT = "Enter string to encode or 'exit' to quit: ";
    public static final String EXIT_MESSAGE = "Exiting app";
    public static final String EXIT = "exit";
    public static final String INVALID_INPUT = "String must contain only letters! (no null, empty, numbers, whitespaces only, etc)";
    public static final String INVALID_INPUT_MESSAGE = "Input error: %s%n Try again with a valid string %n";
    public static final String UNEXPECTED_ERROR_MESSAGE = "Unexpected error occurred: %s%n";
}
