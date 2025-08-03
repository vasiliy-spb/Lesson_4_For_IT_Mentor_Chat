package dev.cheercode.roulette;

import dev.cheercode.roulette.sector.Sector;

import java.util.List;
import java.util.Random;

public abstract class AbstractRoulette implements Roulette {
    private static final Random RANDOM = new Random();

    public Sector spin() {
        List<Sector> sectors = getSectors();
        int index = RANDOM.nextInt(sectors.size());
        return sectors.get(index);
    }

    @Override
    public boolean contains(String value) {
        for (Sector sector : getSectors()) {
            if (sector.getValue().equals(value)) {
                return true;
            }
        }
        return false;
    }
}
