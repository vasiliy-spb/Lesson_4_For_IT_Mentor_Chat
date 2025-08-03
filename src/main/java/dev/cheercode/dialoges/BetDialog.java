package dev.cheercode.dialoges;

import dev.cheercode.bets.Bet;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Scanner;
import java.util.function.BiFunction;

// TODO сделать абстрактный диалог
public class BetDialog implements Dialog<Bet> {
    private final String title;
    private final String error;
    private final Scanner scanner;
    private final BigDecimal money;
    private final BiFunction<BigDecimal, String, Bet> mapper;

    public BetDialog(String title, String error, BigDecimal money, BiFunction<BigDecimal, String, Bet> mapper) {
        this.title = title;
        this.error = error;
        this.money = money;
        this.mapper = mapper;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Bet input() {
        System.out.println(title);

        while (true) {
            String key = scanner.next();

            try {
                Bet bet = mapper.apply(money, key);
                return bet;
            } catch (IllegalArgumentException e) {
            }

            System.out.println(error);
        }

    }
}
