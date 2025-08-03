package dev.cheercode;

import dev.cheercode.bets.Bet;
import dev.cheercode.bets.ColorBet;
import dev.cheercode.bets.ValueBet;
import dev.cheercode.roulette.sector.ColorSector;
import dev.cheercode.roulette.sector.Sector;

public class ResultAnalyzer {
    public ResultAnalyzer() {
    }

    public boolean isWin(Bet bet, Sector winSector) {
        if (bet instanceof ColorBet colorBet) {
            if (winSector instanceof ColorSector colorSector) {
                return colorBet.getValue() == colorSector.getColor();
            }
        }
        if (bet instanceof ValueBet valueBet) {
            String winValue = winSector.getValue();
            String betValue = valueBet.getValue();
            return winValue.equals(betValue);
        }
        throw new IllegalArgumentException("Unknown bet: " + bet);
    }
}
