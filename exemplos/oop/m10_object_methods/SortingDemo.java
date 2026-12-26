package oop.m10_object_methods;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingDemo {

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>(List.of(
                new Product("Teclado", 150),
                new Product("Mouse", 80),
                new Product("Monitor", 900),
                new Product("Cabo", 80)));

        // Ordem natural (Comparable): pelo preço
        Collections.sort(products);
        System.out.println("Por preço:      " + products);

        // Maior elemento pela ordem natural
        System.out.println("Mais caro:      " + Collections.max(products));

        // Comparator: outras ordens, sem mudar a classe
        products.sort(Comparator.comparing(Product::getName));
        System.out.println("Por nome:       " + products);

        products.sort(Comparator.comparingDouble(Product::getPrice).reversed()
                .thenComparing(Product::getName));
        System.out.println("Preço desc, nome: " + products);
    }
}
