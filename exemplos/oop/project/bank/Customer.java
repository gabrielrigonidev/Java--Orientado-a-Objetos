package oop.project.bank;

/** Cliente do banco. Record: imutável, igual por valor. O CPF é guardado só com dígitos. */
public record Customer(String name, String cpf) {

    public Customer {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (cpf == null) {
            throw new IllegalArgumentException("CPF é obrigatório");
        }
        cpf = cpf.replaceAll("[.\\-\\s]", "");
        if (!cpf.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF deve ter 11 dígitos: " + cpf);
        }
    }
}
