package oop.m09_exceptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CheckedVsUncheckedDemo {

    public static void main(String[] args) {
        // UNCHECKED (RuntimeException): o compilador não obriga a tratar. Normalmente indica bug ou entrada inválida.
        try {
            int age = Integer.parseInt("vinte");
            System.out.println(age);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }

        // CHECKED (Exception): o compilador obriga a tratar ou declarar com throws.
        // Sem o try/catch, a linha abaixo não compila.
        try {
            String content = Files.readString(Path.of("arquivo-que-nao-existe.txt"));
            System.out.println(content);
        } catch (IOException e) {
            System.out.println("IOException: " + e.getClass().getSimpleName());
        }

        // Multi-catch: mesmo tratamento para tipos diferentes.
        try {
            Object value = args.length > 0 ? args[0] : null;
            System.out.println(value.toString());
        } catch (NullPointerException | ClassCastException e) {
            System.out.println("Valor ausente ou de tipo errado");
        }

        // Encadeamento: a exceção nova carrega a original como "causa". Nada se perde.
        try {
            parsePort("http");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage() + " | causa: " + e.getCause().getClass().getSimpleName());
        }
    }

    static int parsePort(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Porta inválida: " + text, e); // e = causa
        }
    }
}
