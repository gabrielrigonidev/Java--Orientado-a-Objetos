package oop.m01_classes_objects;

/**
 * Uma variável de tipo objeto guarda uma REFERÊNCIA (o "endereço" do objeto), não o objeto em si.
 */
public class ReferencesDemo {

    public static void main(String[] args) {
        Pen a = new Pen();
        a.color = "azul";

        Pen b = a;          // b aponta para o MESMO objeto que a. Nenhuma caneta nova foi criada.
        b.color = "verde";
        System.out.println("a.color = " + a.color); // verde: só existe uma caneta

        Pen c = new Pen();
        c.color = "verde";
        System.out.println("a == b ? " + (a == b)); // true: mesma referência
        System.out.println("a == c ? " + (a == c)); // false: objetos diferentes, mesmo com o mesmo conteúdo

        // Atributos não inicializados recebem um valor padrão: 0, false ou null.
        Pen empty = new Pen();
        System.out.println("brand padrão = " + empty.brand); // null

        // Variável sem objeto: chamar um método nela gera NullPointerException.
        // (try/catch é assunto da aula 09; aqui só evita que o programa pare.)
        Pen nobody = null;
        try {
            nobody.write("oi");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: não existe objeto para receber a chamada.");
        }
    }
}
