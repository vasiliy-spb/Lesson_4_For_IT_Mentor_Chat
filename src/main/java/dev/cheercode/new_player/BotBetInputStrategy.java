package dev.cheercode.new_player;

import dev.cheercode.bets.Bet;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Random;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public class BotBetInputStrategy implements BetInputStrategy {
    private static final String ASK_BET_MONEY_MESSAGE = "Введите сумму ставки:";
    private static final String ASK_BET_TYPE_MESSAGE = "Введите тип ставки:";
    private static final Random RANDOM = new Random();

    @Override
    public BigDecimal getBetMoney(BigDecimal min, BigDecimal max) {
        System.out.println(ASK_BET_MONEY_MESSAGE);

        BigDecimal money = max.divide(BigDecimal.TWO, 0, RoundingMode.UP);

        System.out.printf("%.0f\n", money);

        return money;
    }

    @Override
    public Bet makeBet(BigDecimal money, Supplier<List<String>> sourceOfKeys, BiFunction<BigDecimal, String, Bet> mapper) {
        List<String> keys = sourceOfKeys.get();

        System.out.println(ASK_BET_TYPE_MESSAGE);
        System.out.println(keys);

        int index = RANDOM.nextInt(keys.size());
        String betKey = keys.get(index);

        System.out.println(betKey);

        return mapper.apply(money, betKey);
    }
}
