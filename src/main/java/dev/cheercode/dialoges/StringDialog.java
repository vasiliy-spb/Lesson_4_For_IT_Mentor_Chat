package dev.cheercode.dialoges;

import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class StringDialog implements Dialog<String> {
    private final String title;
    private final String errorMessage;
    private final List<String> keys;
    private final Predicate<String> validator;
    private final Scanner scanner;

    public StringDialog(String title, String errorMessage, List<String> keys, Predicate<String> validator) {
        this.title = title;
        this.errorMessage = errorMessage;
        this.keys = keys;
        this.validator = validator;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public String input() {
        System.out.println(title);
        System.out.println(keys);

        while (true) {
            String input = scanner.nextLine();

            String key = input.trim().toLowerCase();

            if (validator.test(key)) {
                return key;
            }

            System.out.println(errorMessage);
        }
    }
}
