package oop.m11_generics;

/**
 * Classe genérica: T é um "parâmetro de tipo". Quem usa escolhe o tipo: Box<String>, Box<Integer>...
 * O código é escrito uma vez e funciona, com segurança de tipo, para qualquer um.
 */
public class Box<T> {

    private final T content;

    public Box(T content) {
        this.content = content;
    }

    public T get() {
        return content;
    }

    public boolean isEmpty() {
        return content == null;
    }
}
