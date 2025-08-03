package dev.cheercode.roulette;

import dev.cheercode.roulette.sector.ColorSector;
import dev.cheercode.roulette.sector.Sector;

import java.util.List;

public class RouletteLasVegas extends AbstractRoulette {
    private static final List<Sector> SECTORS = createSectors();

    @Override
    public List<Sector> getSectors() {
        return SECTORS;
    }

    private static List<Sector> createSectors() {
        return List.of(
                new Sector("000"),
                new Sector("00"),
                new ColorSector("27", ColorSector.Color.RED),
                new ColorSector("10", ColorSector.Color.BLACK),
                new ColorSector("25", ColorSector.Color.RED),
                new ColorSector("29", ColorSector.Color.BLACK),
                new ColorSector("12", ColorSector.Color.RED),
                new ColorSector("8", ColorSector.Color.BLACK),
                new ColorSector("19", ColorSector.Color.RED),
                new ColorSector("31", ColorSector.Color.BLACK),
                new ColorSector("18", ColorSector.Color.RED),
                new ColorSector("6", ColorSector.Color.BLACK),
                new ColorSector("21", ColorSector.Color.RED),
                new ColorSector("33", ColorSector.Color.BLACK),
                new ColorSector("16", ColorSector.Color.RED),
                new ColorSector("4", ColorSector.Color.BLACK),
                new ColorSector("23", ColorSector.Color.RED),
                new ColorSector("35", ColorSector.Color.BLACK),
                new ColorSector("14", ColorSector.Color.RED),
                new ColorSector("2", ColorSector.Color.BLACK),
                new Sector("0"),
                new ColorSector("28", ColorSector.Color.BLACK),
                new ColorSector("9", ColorSector.Color.RED),
                new ColorSector("26", ColorSector.Color.BLACK),
                new ColorSector("30", ColorSector.Color.RED),
                new ColorSector("11", ColorSector.Color.BLACK),
                new ColorSector("7", ColorSector.Color.RED),
                new ColorSector("20", ColorSector.Color.BLACK),
                new ColorSector("32", ColorSector.Color.RED),
                new ColorSector("17", ColorSector.Color.BLACK),
                new ColorSector("5", ColorSector.Color.RED),
                new ColorSector("22", ColorSector.Color.BLACK),
                new ColorSector("34", ColorSector.Color.RED),
                new ColorSector("15", ColorSector.Color.BLACK),
                new ColorSector("3", ColorSector.Color.RED),
                new ColorSector("24", ColorSector.Color.BLACK),
                new ColorSector("36", ColorSector.Color.RED),
                new ColorSector("13", ColorSector.Color.BLACK),
                new ColorSector("1", ColorSector.Color.RED)
        );
    }
}
