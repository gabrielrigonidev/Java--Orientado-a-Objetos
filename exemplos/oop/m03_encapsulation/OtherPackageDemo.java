package oop.m03_encapsulation;

import oop.m03_encapsulation.visibility.AccessLevels;

/** Outro pacote: só o que é public continua visível. */
public class OtherPackageDemo {

    public static void main(String[] args) {
        AccessLevels a = new AccessLevels();
        System.out.println(a.publicField);
        // System.out.println(a.protectedField); // não compila: outro pacote e não é subclasse
        // System.out.println(a.packageField);   // não compila: outro pacote
        // System.out.println(a.privateField);   // não compila
    }
}
