package oop.m09_exceptions;

/** throw, throws, try/catch e uma exceção própria com contexto. */
public class CountdownDemo {

    /** "throws" avisa na assinatura: este método pode lançar InvalidRangeException. */
    static void count(int start, int end) throws InvalidRangeException {
        if (start > end) {
            throw new InvalidRangeException(start, end);   // "throw" lança de fato
        }
        for (int i = start; i <= end; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] attempts = {{1, 5}, {10, 3}, {7, 9}};
        for (int[] pair : attempts) {
            try {
                count(pair[0], pair[1]);
            } catch (InvalidRangeException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}
