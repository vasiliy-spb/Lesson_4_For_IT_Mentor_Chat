package dev.cheercode.dialoges;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Scanner;

public class BigDecimalDialog implements Dialog<BigDecimal> {
    private final BigDecimal min;
    private final BigDecimal max;
    private final String title;
    private final String error;
    private final Scanner scanner;

    public BigDecimalDialog(String title, String error, BigDecimal min, BigDecimal max) {
        this.title = title;
        this.error = error;
        this.min = min;
        this.max = max;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public BigDecimal input() {
        System.out.println(title);

        while (true) {
            String input = scanner.next();

            try {
                BigDecimal value = new BigDecimal(input);

                if (isMoreOrEquals(value, min) && isLessOrEquals(value, max) && value.scale() <= 0) {
                    return value;
                }

            } catch (NumberFormatException e) {
            }
            System.out.println(error);
        }
    }

    private boolean isMoreOrEquals(BigDecimal first, BigDecimal second) {
        return first.compareTo(second) >= 0;
    }

    private boolean isLessOrEquals(BigDecimal first, BigDecimal second) {
        return first.compareTo(second) <= 0;
    }
}
