package dev.cheercode.renderer;

public abstract class RouletteRenderer {
    public void show() {
        for (String line : getTable()) {
            System.out.println(line);
        }
    }

    abstract protected String[] getTable();
}
