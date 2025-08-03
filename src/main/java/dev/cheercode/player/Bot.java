package dev.cheercode.player;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Random;

public class Bot extends Player {
    // todo синхронизировать константы с BetFactory
    private static final String RED = "red";
    private static final String BLACK = "black";
    private static final List<String> BET_KEYS = List.of(RED, BLACK);
    private static final Random RANDOM = new Random();

    public Bot(String name, BigDecimal money) {
        super(name, money);
    }

    public BigDecimal getBetMoney() {
        return getMoney().divide(BigDecimal.TWO, 0, RoundingMode.DOWN);
    }

    public String makeBet() {
        int index = RANDOM.nextInt(BET_KEYS.size());
        return BET_KEYS.get(index);
    }
}
