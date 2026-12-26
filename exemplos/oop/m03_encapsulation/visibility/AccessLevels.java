package oop.m03_encapsulation.visibility;

/**
 * Os quatro níveis de acesso em uma classe só.
 * Abra VisibilityDemo (mesmo pacote) e OtherPackageDemo (outro pacote) para ver quem enxerga o quê.
 */
public class AccessLevels {

    public String publicField = "public: qualquer classe";
    protected String protectedField = "protected: mesmo pacote + subclasses";
    String packageField = "package-private (sem modificador): só o mesmo pacote";
    private String privateField = "private: só esta classe";

    public String readPrivate() {
        return privateField;   // dentro da própria classe, tudo é acessível
    }
}
