package dev.cheercode.new_player;

import dev.cheercode.bets.Bet;
import dev.cheercode.dialoges.BigDecimalDialog;
import dev.cheercode.dialoges.Dialog;
import dev.cheercode.dialoges.StringDialog;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ConsoleBetInputStrategy implements BetInputStrategy {
    private static final String ASK_BET_MONEY_MESSAGE = "Введите сумму ставки:";
    private static final String ASK_BET_TYPE_MESSAGE = "Введите тип ставки:";
    private static final String ERROR_MESSAGE = "Неправильный ввод.";

    @Override
    public BigDecimal getBetMoney(BigDecimal min, BigDecimal max) {
        Dialog<BigDecimal> dialog = new BigDecimalDialog(
                ASK_BET_MONEY_MESSAGE,
                ERROR_MESSAGE,
                min,
                max
        );
        return dialog.input();
    }

    @Override
    public Bet makeBet(BigDecimal money, Supplier<List<String>> sourceOfKeys, BiFunction<BigDecimal, String, Bet> mapper) {
        List<String> keys = sourceOfKeys.get();

        Predicate<String> validator = keys::contains;

        Dialog<String> keyDialog = new StringDialog(
                ASK_BET_TYPE_MESSAGE,
                ERROR_MESSAGE,
                keys,
                validator
        );

        String betKey = keyDialog.input();

        return mapper.apply(money, betKey);
    }
}
