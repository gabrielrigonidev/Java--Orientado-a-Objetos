package oop.m10_object_methods;

import java.util.HashSet;
import java.util.Set;

public class EqualsDemo {

    public static void main(String[] args) {
        // 1. Sem equals: dois pontos iguais "por dentro" são diferentes
        System.out.println("Point equals? " + new Point(1, 2).equals(new Point(1, 2)));           // false

        // 2. Só equals: equals funciona, mas o HashSet não acha
        Set<PointEqualsOnly> broken = new HashSet<>();
        broken.add(new PointEqualsOnly(1, 2));
        System.out.println("equals sem hashCode, contains? " + broken.contains(new PointEqualsOnly(1, 2))); // quase sempre false

        // 3. equals + hashCode: tudo funciona
        Set<PointValue> ok = new HashSet<>();
        ok.add(new PointValue(1, 2));
        ok.add(new PointValue(1, 2));                       // duplicado: não entra
        System.out.println("equals + hashCode, contains? " + ok.contains(new PointValue(1, 2)));    // true
        System.out.println("tamanho do set: " + ok.size() + " -> " + ok);                          // 1 -> [(1, 2)]

        // 4. A pegadinha da String
        String a = "java";
        String b = new String("java");
        System.out.println("a == b ? " + (a == b));            // false: objetos diferentes
        System.out.println("a.equals(b) ? " + a.equals(b));    // true: mesmo conteúdo
    }
}
