package dev.cheercode.bets;

import java.math.BigDecimal;
import java.math.BigInteger;

public class ValueBet extends Bet<String> {
    private static final BigDecimal COEFFICIENT = new BigDecimal("35");
    public ValueBet(BigDecimal money, String value) {
        super(money, COEFFICIENT, value);
    }
}
