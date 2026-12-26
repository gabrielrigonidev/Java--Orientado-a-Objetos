package oop.m11_generics.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 11 · Exercício 11.1 · GenericStack")
class GenericStackTest {

    @Test
    @DisplayName("último a entrar é o primeiro a sair")
    void lifo() {
        GenericStack<String> stack = new GenericStack<>();
        stack.push("a");
        stack.push("b");
        stack.push("c");
        assertEquals(3, stack.size());
        assertEquals("c", stack.pop());
        assertEquals("b", stack.pop());
        assertEquals(1, stack.size());
    }

    @Test
    @DisplayName("peek() olha o topo sem remover")
    void peek() {
        GenericStack<Integer> stack = new GenericStack<>();
        stack.push(10);
        stack.push(20);
        assertEquals(20, stack.peek());
        assertEquals(2, stack.size());
    }

    @Test
    @DisplayName("pilha vazia: isEmpty, e pop/peek lançam IllegalStateException")
    void empty() {
        GenericStack<Double> stack = new GenericStack<>();
        assertTrue(stack.isEmpty());
        assertThrows(IllegalStateException.class, stack::pop);
        assertThrows(IllegalStateException.class, stack::peek);
        stack.push(1.0);
        assertFalse(stack.isEmpty());
    }

    @Test
    @DisplayName("null é recusado")
    void nullItem() {
        GenericStack<String> stack = new GenericStack<>();
        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
    }
}
