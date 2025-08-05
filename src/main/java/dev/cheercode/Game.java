package dev.cheercode;

import dev.cheercode.bets.Bet;
import dev.cheercode.dialoges.BetDialog;
import dev.cheercode.dialoges.BigDecimalDialog;
import dev.cheercode.dialoges.Dialog;
import dev.cheercode.player.Bot;
import dev.cheercode.new_player.Player;
//import dev.cheercode.player.Player;
import dev.cheercode.player.RealPlayer;
import dev.cheercode.renderer.RouletteRenderer;
import dev.cheercode.roulette.Roulette;
import dev.cheercode.roulette.sector.Sector;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Game {

//    private static final String ASK_BET_MONEY_MESSAGE = "Введите количество денег:";
//    private static final String ASK_BET_TYPE_MESSAGE = "Введите тип ставки:";
    private final Roulette roulette;
    private final RouletteRenderer renderer;
    private final BetFactory betFactory;
    private final ResultAnalyzer resultAnalyzer;
    private final List<Player> players;

    public Game(Roulette roulette, RouletteRenderer renderer, BetFactory betFactory, List<Player> players) {
        this.roulette = roulette;
        this.renderer = renderer;
        this.betFactory = betFactory;
        this.players = players;
        this.resultAnalyzer = new ResultAnalyzer();
    }

    public void start() {
        System.out.println("Игра началась");
        renderer.show();
        System.out.println();

        Map<Player, Bet> bets = new HashMap<>();

        for (Player player : players) {

            System.out.printf("%s, сделайте ставку:\n", player.getName());

            BigDecimal money = player.getBetMoney(BigDecimal.ONE, player.getMoney());
            Bet bet = player.makeBet(money, this::getAvailableKeys, betFactory::get);

//            BigDecimal money;
//            Bet bet;
//            if (player instanceof RealPlayer realPlayer) {
//                money = askBetMoney(realPlayer.getMoney());
//                bet = askBet(money);
//            } else {
//                Bot bot = (Bot) player;
//                money = askBetMoneyFromBot(bot);
//                bet = askBetFromBot(bot, money);
//            }

            bets.put(player, bet);
        }

        Sector winSector = roulette.spin();

        // TODO сделать красиво
        System.out.println("Выиграл сектор: " + winSector.toString());

        for (Player player : players) {
            Bet bet = bets.get(player);

            if (resultAnalyzer.isWin(bet, winSector)) {
                BigDecimal profit = calculateProfit(bet);
                System.out.printf("%s, вы выиграли %.1f\n", player.getName(), profit);
            } else {
                System.out.printf("%s, вы проиграли..\n", player.getName());
            }
        }
    }

    private BigDecimal calculateProfit(Bet bet) {
        BigDecimal money = new BigDecimal(bet.getMoney().toString());
        return money.multiply(bet.getCoefficient());
    }

    private List<String> getAvailableKeys() {
        List<String> commonKeys = List.of("red", "black");
        List<String> sectorKeys = roulette.getSectors().stream()
                .map(Sector::getValue)
                .toList();

        List<String> availableKeys = new ArrayList<>();
        availableKeys.addAll(commonKeys);
        availableKeys.addAll(sectorKeys);

        return availableKeys;
    }

//    private Bet askBetFromBot(Bot bot, BigDecimal money) {
//        System.out.println(ASK_BET_TYPE_MESSAGE);
//        String key = bot.makeBet();
//        System.out.println(key);
//        return betFactory.get(money, key);
//    }
//
//    private BigDecimal askBetMoneyFromBot(Bot bot) {
//        System.out.println(ASK_BET_MONEY_MESSAGE);
//        BigDecimal betMoney = bot.getBetMoney();
//        System.out.println(betMoney);
//        return betMoney;
//    }
//
//    private Bet askBet(BigDecimal money) {
//        Dialog<Bet> dialog = new BetDialog(ASK_BET_TYPE_MESSAGE, "Неправильный ввод", money, betFactory::get);
//        return dialog.input();
//    }
//
//    private BigDecimal askBetMoney(BigDecimal max) {
//        Dialog<BigDecimal> moneyDialog = new BigDecimalDialog(
//                ASK_BET_MONEY_MESSAGE,
//                "Неправильный ввод.",
//                BigDecimal.ONE,
//                max
//        );
//        return moneyDialog.input();
//    }
}
