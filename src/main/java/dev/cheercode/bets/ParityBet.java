package dev.cheercode.bets;

import java.math.BigDecimal;
import java.math.BigInteger;

public class ParityBet extends Bet<ParityBet.Parity> {
    private static final BigDecimal COEFFICIENT = new BigDecimal("1");

    public ParityBet(BigDecimal money, Parity value) {
        super(money, COEFFICIENT, value);
    }

    public enum Parity {
        EVEN,
        ODD;
    }
}
