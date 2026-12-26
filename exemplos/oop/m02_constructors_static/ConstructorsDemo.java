package oop.m02_constructors_static;

public class ConstructorsDemo {

    public static void main(String[] args) {
        Product pen = new Product("Caneta");                 // preço 0, quantidade 1
        Product notebook = new Product("Caderno", 25.0);     // quantidade 1
        Product box = new Product("Caixa de lápis", 12.0, 3);

        System.out.println(pen.name + ": " + pen.price + " x " + pen.quantity);
        System.out.println(notebook.name + ": total " + notebook.total());
        System.out.println(box.name + ": total " + box.total());

        // O contador é da classe: os três construtores passaram pelo mesmo createdCount++.
        System.out.println("Produtos criados: " + Product.getCreatedCount()); // 3

        // Sobrecarga: o compilador escolhe a versão pelos argumentos.
        notebook.applyDiscount(10);        // 10% de 25 = 2.50
        box.applyDiscount(50, 2.0);        // 50% de 12 = 6, mas o máximo é 2
        System.out.println("Caderno com desconto: " + notebook.price); // 22.5
        System.out.println("Caixa com desconto: " + box.price);        // 10.0

        // Fábricas static com nomes que explicam a intenção.
        Temperature body = Temperature.ofFahrenheit(98.6);
        Temperature room = Temperature.ofCelsius(25);
        System.out.printf("Corpo: %.1f °C%n", body.celsius);
        System.out.printf("Sala: %.1f °F%n", room.toFahrenheit());
    }
}
