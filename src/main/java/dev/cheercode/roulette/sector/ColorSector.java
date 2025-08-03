package dev.cheercode.roulette.sector;

public class ColorSector extends Sector {
    private final Color color;

    public ColorSector(String value, Color color) {
        super(value);
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public String toString() {
        return "ColorSector{" +
                "color=" + color +
                ", value=" + getValue() +
                '}';
    }

    public enum Color {
        RED,
        BLACK;
    }
}
