package dev.cheercode;

import dev.cheercode.factory.RendererFactory;
import dev.cheercode.player.Bot;
import dev.cheercode.player.Player;
import dev.cheercode.player.RealPlayer;
import dev.cheercode.renderer.RouletteRenderer;
import dev.cheercode.roulette.Roulette;
import dev.cheercode.roulette.RouletteEuropean;
import dev.cheercode.roulette.sector.ColorSector;
import dev.cheercode.roulette.sector.Sector;

import java.math.BigDecimal;
import java.util.List;

public class TestMain {
    public static void main(String[] args) {
        Roulette roulette = new RouletteEuropean();
        RouletteRenderer renderer = RendererFactory.get(roulette);
        BetFactory betFactory = new BetFactory(roulette);
        List<Player> players = List.of(
                new Bot("James", new BigDecimal("5555")),
                new RealPlayer("Ron", new BigDecimal("4000"))
        );
        Game game = new Game(roulette, renderer, betFactory, players);
        game.start();
    }
}
