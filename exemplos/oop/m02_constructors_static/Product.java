package oop.m02_constructors_static;

/**
 * Construtores sobrecarregados, encadeamento com this(...), sobrecarga de métodos e membros static.
 */
public class Product {

    // static final = constante da CLASSE. Uma só cópia, compartilhada, que nunca muda.
    static final int DEFAULT_QUANTITY = 1;

    // static = pertence à classe, não a cada objeto. Todos os produtos enxergam o mesmo contador.
    static int createdCount = 0;

    // Atributos de instância: cada produto tem os seus.
    String name;
    double price;
    int quantity;

    // Três construtores com assinaturas diferentes (sobrecarga).
    // Os dois mais curtos repassam para o mais completo com this(...): a lógica fica num lugar só.
    Product(String name) {
        this(name, 0.0);
    }

    Product(String name, double price) {
        this(name, price, DEFAULT_QUANTITY);
    }

    Product(String name, double price, int quantity) {
        this.name = name;        // this.name = atributo; name = parâmetro
        this.price = price;
        this.quantity = quantity;
        createdCount++;          // só este construtor incrementa, e todos passam por ele
    }

    double total() {
        return price * quantity;
    }

    // Sobrecarga de método: mesmo nome, parâmetros diferentes.
    void applyDiscount(double percent) {
        price -= price * percent / 100;
    }

    void applyDiscount(double percent, double maxDiscount) {
        double discount = Math.min(price * percent / 100, maxDiscount);
        price -= discount;
    }

    // Método static: chamado pela classe (Product.getCreatedCount()), sem precisar de objeto.
    // Não enxerga name, price ou quantity: de qual produto seriam?
    static int getCreatedCount() {
        return createdCount;
    }
}
