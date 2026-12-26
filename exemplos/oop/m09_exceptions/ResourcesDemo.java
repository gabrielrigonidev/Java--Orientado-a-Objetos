package oop.m09_exceptions;

/**
 * try-with-resources: tudo que implementa AutoCloseable é fechado no fim do bloco,
 * com ou sem exceção, na ordem inversa da abertura. Conexões de banco, arquivos e streams funcionam assim.
 */
public class ResourcesDemo {

    static class FakeConnection implements AutoCloseable {
        private final String name;

        FakeConnection(String name) {
            this.name = name;
            System.out.println("abriu " + name);
        }

        void query(String sql) {
            if (sql.contains("DROP")) {
                throw new IllegalStateException("comando proibido: " + sql);
            }
            System.out.println(name + " executou: " + sql);
        }

        @Override
        public void close() {
            System.out.println("fechou " + name);
        }
    }

    public static void main(String[] args) {
        try (FakeConnection db = new FakeConnection("banco");
             FakeConnection cache = new FakeConnection("cache")) {
            db.query("SELECT * FROM conta");
            cache.query("DROP TABLE conta");      // lança exceção...
            db.query("nunca chega aqui");
        } catch (IllegalStateException e) {
            System.out.println("tratado: " + e.getMessage()); // ...mas as duas conexões já foram fechadas
        } finally {
            System.out.println("finally roda sempre");
        }
    }
}
