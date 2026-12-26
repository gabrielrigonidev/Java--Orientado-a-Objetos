package oop.m11_generics;

import java.util.List;

public class GenericsDemo {

    public static void main(String[] args) {
        Box<String> name = new Box<>("Gabriel");   // <> (diamond): o compilador deduz o tipo
        Box<Integer> age = new Box<>(25);
        String n = name.get();                      // sem cast
        int a = age.get();
        System.out.println(n + ", " + a);

        Pair<String, Double> product = new Pair<>("Teclado", 150.0);
        System.out.println(product);

        // Método genérico: T é deduzido pelo argumento
        System.out.println(CalculationService.max(List.of(3, 9, 4)));            // 9
        System.out.println(CalculationService.max(List.of("pera", "uva", "maçã"))); // uva
    }
}
