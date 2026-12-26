package oop.m09_exceptions;

/**
 * Erro comum: "engolir" a exceção, imprimir e devolver null.
 * O problema não some: ele reaparece longe dali como NullPointerException, sem a causa real.
 */
public class SwallowedExceptionDemo {

    static class Connection {
    }

    // ERRADO
    static Connection connectBad(boolean serverUp) {
        try {
            if (!serverUp) {
                throw new IllegalStateException("servidor fora do ar");
            }
            return new Connection();
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());   // imprime e segue como se nada tivesse acontecido
            return null;
        }
    }

    // CERTO: deixa a exceção subir (ou embrulha com mais contexto). Quem chama decide o que fazer.
    static Connection connectGood(boolean serverUp) {
        if (!serverUp) {
            throw new IllegalStateException("Não foi possível conectar: servidor fora do ar");
        }
        return new Connection();
    }

    public static void main(String[] args) {
        Connection c = connectBad(false);
        try {
            System.out.println(c.hashCode()); // NPE aqui, bem longe do problema de verdade
        } catch (NullPointerException e) {
            System.out.println("NPE: a causa real foi perdida");
        }

        try {
            connectGood(false);
        } catch (IllegalStateException e) {
            System.out.println("Erro claro, no lugar certo: " + e.getMessage());
        }
    }
}
