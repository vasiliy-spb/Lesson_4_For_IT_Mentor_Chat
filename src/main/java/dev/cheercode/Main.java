package dev.cheercode;

import dev.cheercode.factory.RendererFactory;
import dev.cheercode.player.Player;
import dev.cheercode.player.RealPlayer;
import dev.cheercode.renderer.RouletteRenderer;
import dev.cheercode.roulette.Roulette;
import dev.cheercode.roulette.RouletteAmerican;
import dev.cheercode.roulette.RouletteEuropean;
import dev.cheercode.roulette.RouletteLasVegas;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Roulette roulette = new RouletteEuropean();
        RouletteRenderer renderer = RendererFactory.get(roulette);
        BetFactory betFactory = new BetFactory(roulette);
        List<Player> players = List.of(
                new RealPlayer("John", new BigDecimal("1000")),
                new RealPlayer("Mary", new BigDecimal("7777"))
        );
        Game game = new Game(roulette, renderer, betFactory, players);
        game.start();
    }
}