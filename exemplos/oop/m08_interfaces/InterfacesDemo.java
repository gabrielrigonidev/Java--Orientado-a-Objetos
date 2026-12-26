package oop.m08_interfaces;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class InterfacesDemo {

    public static void main(String[] args) {
        // O mesmo objeto visto por cada contrato.
        Smartphone device = new Smartphone();
        Phone phone = device;
        MusicPlayer player = device;
        phone.call("11 99999-0000");
        player.play("Trem-Bala");
        // phone.play("x"); // não compila: pela variável Phone, só se enxerga o contrato Phone

        // Programar para a interface: quem usa o logger não sabe (nem quer saber) qual é.
        process(Logger.console());
        MemoryLogger memory = new MemoryLogger();
        process(memory);
        System.out.println("Guardado em memória: " + memory.getLines());

        // Lambda: implementação de interface funcional em uma linha.
        process(message -> System.out.println(">> " + message.toUpperCase()));

        // O mesmo princípio na biblioteca padrão: List é interface, ArrayList e LinkedList são implementações.
        List<String> names = new ArrayList<>();   // trocar por new LinkedList<>() não quebra nada abaixo
        names.add("Ana");
        names.add("Bruno");
        printAll(names);
        printAll(new LinkedList<>(names));
    }

    /** Depende só do contrato Logger. Qualquer implementação serve. */
    static void process(Logger logger) {
        logger.info("Processando pedido 42");
        logger.error("Estoque insuficiente");
    }

    static void printAll(List<String> items) {
        for (String item : items) {
            System.out.println("- " + item);
        }
    }
}
