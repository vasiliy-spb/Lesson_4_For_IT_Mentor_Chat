package dev.cheercode.new_player;

import dev.cheercode.bets.Bet;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public interface BetInputStrategy {
    BigDecimal getBetMoney(BigDecimal min, BigDecimal max);

    Bet makeBet(BigDecimal money, Supplier<List<String>> sourceOfKeys, BiFunction<BigDecimal, String, Bet> mapper);
}
