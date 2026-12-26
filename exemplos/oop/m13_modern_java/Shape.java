package oop.m13_modern_java;

/**
 * sealed: a interface diz exatamente QUAIS tipos podem implementá-la.
 * Ninguém fora da lista "permits" consegue criar um Shape novo.
 * Com isso, o compilador sabe todos os casos e confere se um switch cobre cada um.
 */
public sealed interface Shape permits Shape.Circle, Shape.Square, Shape.Rectangle {

    record Circle(double radius) implements Shape {
    }

    record Square(double side) implements Shape {
    }

    record Rectangle(double width, double height) implements Shape {
    }
}
