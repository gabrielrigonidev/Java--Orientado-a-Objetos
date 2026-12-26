package oop.m08_interfaces;

import java.util.ArrayList;
import java.util.List;

/** Outra implementação do mesmo contrato: guarda em memória. Útil em testes. */
public class MemoryLogger implements Logger {

    private final List<String> lines = new ArrayList<>();

    @Override
    public void log(String message) {
        lines.add(message);
    }

    public List<String> getLines() {
        return List.copyOf(lines);
    }
}
