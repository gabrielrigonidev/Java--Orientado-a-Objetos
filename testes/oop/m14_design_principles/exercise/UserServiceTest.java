package oop.m14_design_principles.exercise;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Aula 14 · Exercício 14.2 · UserService com dependências injetadas")
class UserServiceTest {

    /** Fake do repositório: guarda em memória. */
    static class FakeUserRepository implements UserRepository {
        final List<User> saved = new ArrayList<>();

        @Override
        public boolean existsByEmail(String email) {
            return saved.stream().anyMatch(u -> u.email().equals(email));
        }

        @Override
        public void save(User user) {
            saved.add(user);
        }
    }

    /** Fake do envio: só anota o que seria enviado. */
    static class RecordingSender implements NotificationSender {
        final List<String> sent = new ArrayList<>();

        @Override
        public void send(String to, String message) {
            sent.add(to + ": " + message);
        }
    }

    private FakeUserRepository repository;
    private RecordingSender sender;
    private UserService service;

    @BeforeEach
    void setUp() {
        repository = new FakeUserRepository();
        sender = new RecordingSender();
        service = new UserService(repository, sender);
    }

    @Test
    @DisplayName("cadastra, salva e envia boas-vindas")
    void register() {
        User user = service.register("Ana", "ana@exemplo.com");
        assertEquals(new User("Ana", "ana@exemplo.com"), user);
        assertEquals(List.of(user), repository.saved);
        assertEquals(List.of("ana@exemplo.com: Bem-vindo, Ana!"), sender.sent);
    }

    @Test
    @DisplayName("e-mail inválido é recusado sem salvar nem enviar")
    void invalidEmail() {
        assertThrows(IllegalArgumentException.class, () -> service.register("Ana", "ana.exemplo.com"));
        assertTrue(repository.saved.isEmpty());
        assertTrue(sender.sent.isEmpty());
    }

    @Test
    @DisplayName("e-mail repetido: IllegalStateException, sem salvar de novo nem enviar")
    void duplicateEmail() {
        service.register("Ana", "ana@exemplo.com");
        assertThrows(IllegalStateException.class, () -> service.register("Ana Paula", "ana@exemplo.com"));
        assertEquals(1, repository.saved.size());
        assertEquals(1, sender.sent.size());
    }
}
