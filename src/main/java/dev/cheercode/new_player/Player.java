package dev.cheercode.new_player;

import dev.cheercode.bets.Bet;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class Player {
    private final String name;
    private final BetInputStrategy betInputStrategy;
    private BigDecimal money;

    public Player(String name, BigDecimal money, BetInputStrategy betInputStrategy) {
        this.name = name;
        this.money = money;
        this.betInputStrategy = betInputStrategy;
    }

    public BigDecimal getBetMoney(BigDecimal min, BigDecimal max) {
        return betInputStrategy.getBetMoney(min, max);
    }

    public Bet makeBet(BigDecimal money, Supplier<List<String>> sourceOfKeys, BiFunction<BigDecimal, String, Bet> mapper) {
        return betInputStrategy.makeBet(money, sourceOfKeys, mapper);
    }

    public String getName() {
        return name;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void addMoney(BigDecimal money) {
        validateMoney(money);
        this.money = this.money.add(money);
    }

    public void subMoney(BigDecimal money) {
        validateMoney(money);
        this.money = this.money.subtract(money);
    }

    private static void validateMoney(BigDecimal money) {
        if (money.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Illegal money value: " + money);
        }
    }
}
