package dev.cheercode.roulette;

import dev.cheercode.roulette.sector.Sector;

import java.util.List;

public interface Roulette {
    Sector spin();

    boolean contains(String value);

    List<Sector> getSectors();
}
