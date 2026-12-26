package oop.m14_design_principles.exercise;

/**
 * Exercício 14.2 — Serviço que depende de abstrações (DIP + injeção pelo construtor)
 *
 * - O construtor recebe UserRepository e NotificationSender. Nada de "new" de implementações aqui dentro.
 * - register(name, email):
 *     - email sem "@" → IllegalArgumentException
 *     - email já cadastrado (repository.existsByEmail) → IllegalStateException, e não salva nem envia nada
 *     - senão: salva new User(name, email) e envia para o email a mensagem "Bem-vindo, Ana!"
 *     - devolve o User salvo
 *
 * O teste usa implementações falsas (fakes) das interfaces. É assim que se testa serviço
 * sem banco e sem servidor de e-mail.
 *
 * Teste: testes/oop/m14_design_principles/exercise/UserServiceTest.java
 */
public class UserService {

    private final UserRepository repository;
    private final NotificationSender sender;

    public UserService(UserRepository repository, NotificationSender sender) {
        // TODO
        throw new UnsupportedOperationException("TODO: construtor de UserService");
    }

    public User register(String name, String email) {
        // TODO
        throw new UnsupportedOperationException("TODO: UserService.register()");
    }
}
