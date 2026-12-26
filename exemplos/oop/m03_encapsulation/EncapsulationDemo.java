package oop.m03_encapsulation;

import java.util.List;

public class EncapsulationDemo {

    public static void main(String[] args) {
        // --- Sem encapsulamento ---
        BankAccountUnsafe unsafe = new BankAccountUnsafe("João");
        unsafe.deposit(100);
        unsafe.withdraw(500);          // saldo -400, sem nenhum aviso
        unsafe.balance = 1_000_000;    // qualquer um "cria dinheiro"
        System.out.println("Conta sem regras: " + unsafe.balance);

        // --- Com encapsulamento ---
        BankAccount account = new BankAccount("001", "Gabriel");
        account.deposit(100);
        boolean ok = account.withdraw(500);
        System.out.println("Saque de 500 permitido? " + ok + " | saldo: " + account.getBalance());
        // account.balance = 1_000_000;  // não compila: balance é private

        try {
            account.deposit(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Recusado: " + e.getMessage());
        }

        // --- Lista vazando pelo getter ---
        Classroom room = new Classroom();
        room.enroll("Ana");
        room.enroll("Bruno");
        room.enroll("Carla");
        room.enroll("Diego");          // recusado: turma cheia

        room.getStudentsLeaky().add("Intruso"); // furou a regra de capacidade!
        System.out.println("Depois do vazamento: " + room.getStudents());

        List<String> safeCopy = room.getStudents();
        try {
            safeCopy.add("Outro intruso");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cópia protegida: não aceita add()");
        }
    }
}
