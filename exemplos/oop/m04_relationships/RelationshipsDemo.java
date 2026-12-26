package oop.m04_relationships;

public class RelationshipsDemo {

    public static void main(String[] args) {
        // Agregação + associação
        Student ana = new Student("Ana");
        Student bruno = new Student("Bruno");

        Course java = new Course("Java");
        Course sql = new Course("SQL");
        java.assignTeacher(new Teacher("Marcos"));

        java.enroll(ana);
        java.enroll(bruno);
        sql.enroll(ana);   // o mesmo aluno em dois cursos: ele não pertence a nenhum

        System.out.println(java.getTitle() + " com " + java.getTeacher().getName()
                + ": " + java.getStudents().size() + " alunos");
        System.out.println("Ana está em Java e em SQL: " + (java.getStudents().contains(ana)
                && sql.getStudents().contains(ana)));

        // Composição + dependência
        Product keyboard = new Product("Teclado", 150.0);
        Product mouse = new Product("Mouse", 80.0);

        Order order = new Order();
        order.addLine(keyboard, 1);  // o pedido cria a linha
        order.addLine(mouse, 2);
        System.out.println("Total: " + order.total());                       // 310.0
        System.out.println("Com cupom: " + order.checkout(new Coupon("BEMVINDO", 30))); // 280.0
    }
}
