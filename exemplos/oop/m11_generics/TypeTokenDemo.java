package oop.m11_generics;

import java.util.Map;

/**
 * Type erasure: depois de compilado, o <T> some. Por isso, dentro de um método genérico,
 * não dá para fazer new T() nem perguntar "qual é o T?".
 *
 * A saída é receber o tipo como parâmetro: Class<T>. Bibliotecas de JSON fazem isso,
 * por exemplo: mapper.readValue(json, Movie.class). A interface abaixo segue o mesmo formato.
 */
public class TypeTokenDemo {

    interface Converter {
        <T> T convert(String text, Class<T> type);
    }

    /** Conversor de brinquedo: entende texto de números e booleanos. */
    static class SimpleConverter implements Converter {
        private static final Map<Class<?>, java.util.function.Function<String, ?>> PARSERS = Map.of(
                Integer.class, Integer::valueOf,
                Double.class, Double::valueOf,
                Boolean.class, Boolean::valueOf,
                String.class, s -> s);

        @Override
        public <T> T convert(String text, Class<T> type) {
            var parser = PARSERS.get(type);
            if (parser == null) {
                throw new IllegalArgumentException("Tipo não suportado: " + type.getSimpleName());
            }
            return type.cast(parser.apply(text));   // cast seguro, conferido pelo Class<T>
        }
    }

    public static void main(String[] args) {
        Converter converter = new SimpleConverter();
        int age = converter.convert("42", Integer.class);       // T = Integer, sem cast na chamada
        double price = converter.convert("9.90", Double.class);
        boolean active = converter.convert("true", Boolean.class);
        System.out.println(age + 1);
        System.out.println(price * 2);
        System.out.println(!active);
    }
}
