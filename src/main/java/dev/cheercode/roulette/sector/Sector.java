package dev.cheercode.roulette.sector;

public class Sector {
    private final String value;

    public Sector(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Sector{" +
                "value='" + value + '\'' +
                '}';
    }
}
