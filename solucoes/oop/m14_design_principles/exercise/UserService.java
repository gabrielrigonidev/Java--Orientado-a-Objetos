package oop.m14_design_principles.exercise;

/** Solução do exercício 14.2. */
public class UserService {

    private final UserRepository repository;
    private final NotificationSender sender;

    public UserService(UserRepository repository, NotificationSender sender) {
        this.repository = repository;
        this.sender = sender;
    }

    public User register(String name, String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido: " + email);
        }
        if (repository.existsByEmail(email)) {
            throw new IllegalStateException("E-mail já cadastrado: " + email);
        }
        User user = new User(name, email);
        repository.save(user);
        sender.send(email, "Bem-vindo, " + name + "!");
        return user;
    }
}
