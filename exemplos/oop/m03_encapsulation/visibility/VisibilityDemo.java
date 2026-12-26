package oop.m03_encapsulation.visibility;

public class VisibilityDemo {

    public static void main(String[] args) {
        AccessLevels a = new AccessLevels();
        System.out.println(a.publicField);
        System.out.println(a.protectedField);  // ok: mesmo pacote
        System.out.println(a.packageField);    // ok: mesmo pacote
        // System.out.println(a.privateField); // não compila
        System.out.println(a.readPrivate());   // acesso indireto, pelo método público
    }
}
