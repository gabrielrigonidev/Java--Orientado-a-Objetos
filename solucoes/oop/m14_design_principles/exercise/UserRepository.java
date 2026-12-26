package oop.m14_design_principles.exercise;

/** Pronto: abstração do armazenamento de usuários. */
public interface UserRepository {

    boolean existsByEmail(String email);

    void save(User user);
}
