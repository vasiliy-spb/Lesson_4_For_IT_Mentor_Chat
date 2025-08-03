package dev.cheercode.player;

import java.math.BigDecimal;

public abstract class Player {
    private final String name;
    private BigDecimal money;

    public Player(String name, BigDecimal money) {
        this.name = name;
        this.money = money;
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
