package oop.m08_interfaces;

/**
 * Uma classe só pode estender UMA classe, mas pode implementar VÁRIAS interfaces.
 * O smartphone cumpre três contratos diferentes.
 */
public class Smartphone implements Phone, WebBrowser, MusicPlayer {

    @Override
    public void call(String number) {
        System.out.println("Ligando para " + number);
    }

    @Override
    public void answer() {
        System.out.println("Atendendo...");
    }

    @Override
    public void open(String url) {
        System.out.println("Abrindo " + url);
    }

    @Override
    public void newTab() {
        System.out.println("Nova aba");
    }

    @Override
    public void play(String song) {
        System.out.println("Tocando " + song);
    }

    @Override
    public void pause() {
        System.out.println("Pausado");
    }
}
