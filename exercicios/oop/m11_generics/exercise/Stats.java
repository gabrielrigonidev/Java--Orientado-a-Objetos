package oop.m11_generics.exercise;

import java.util.List;

/**
 * Exercício 11.3 — Menor e maior de uma vez
 *
 * minMax(list): devolve um Pair (menor, maior), pela ordem natural (compareTo).
 * Lista vazia → IllegalArgumentException.
 * Funciona para Integer, String, LocalDate... qualquer T comparável.
 *
 * Repare na assinatura: Comparable<? super T>, e não Comparable<T>. LocalDate implementa
 * Comparable<ChronoLocalDate> (um supertipo dela), então Comparable<T> não aceitaria datas.
 */
public final class Stats {

    private Stats() {
    }

    public static <T extends Comparable<? super T>> Pair<T, T> minMax(List<T> list) {
        // TODO
        throw new UnsupportedOperationException("TODO: Stats.minMax()");
    }
}
