package oop.m08_interfaces;

/** Interface = contrato. Diz O QUE um telefone faz, não COMO. */
public interface Phone {

    void call(String number);   // métodos de interface são public e abstract por padrão

    void answer();
}
