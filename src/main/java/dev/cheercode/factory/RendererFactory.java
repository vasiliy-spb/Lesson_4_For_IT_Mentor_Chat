package dev.cheercode.factory;

import dev.cheercode.renderer.AmericanRouletteRenderer;
import dev.cheercode.renderer.EuropeanRouletteRenderer;
import dev.cheercode.renderer.LasVegasRouletteRenderer;
import dev.cheercode.renderer.RouletteRenderer;
import dev.cheercode.roulette.Roulette;

public final class RendererFactory {
    private RendererFactory() {
    }

    public static RouletteRenderer get(Roulette roulette) {
        return switch (roulette.getClass().getSimpleName()) {
            case "RouletteEuropean" -> new EuropeanRouletteRenderer();
            case "RouletteAmerican" -> new AmericanRouletteRenderer();
            case "RouletteLasVegas" -> new LasVegasRouletteRenderer();
            default -> throw new IllegalArgumentException("Unknown roulette: " + roulette.getClass().getSimpleName());
        };
    }
}
