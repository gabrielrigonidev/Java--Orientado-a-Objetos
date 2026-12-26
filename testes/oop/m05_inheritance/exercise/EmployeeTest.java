package oop.m05_inheritance.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Aula 05 · Exercício 5.1 · Employee, Manager, SalesPerson")
class EmployeeTest {

    @Nested
    @DisplayName("Employee")
    class EmployeeTests {

        @Test
        @DisplayName("salário é o salário base")
        void salary() {
            assertEquals(3000.0, new Employee("Ana", 3000).salary(), 1e-9);
        }

        @Test
        @DisplayName("describe() no formato 'Nome - R$ 0000.00'")
        void describe() {
            assertEquals("Ana - R$ 3000.00", new Employee("Ana", 3000).describe());
            assertEquals("Bia - R$ 1234.50", new Employee("Bia", 1234.5).describe());
        }

        @Test
        @DisplayName("nome vazio e salário negativo são recusados")
        void validation() {
            assertThrows(IllegalArgumentException.class, () -> new Employee("", 1000));
            assertThrows(IllegalArgumentException.class, () -> new Employee("Ana", -1));
        }

        @Test
        @DisplayName("guarda nome e salário base nos campos certos")
        void fieldsInTheRightOrder() {
            Employee e = new Employee("Ana", 3000);
            assertEquals("Ana", e.getName());
            assertEquals(3000.0, e.getBaseSalary(), 1e-9);
        }
    }

    @Nested
    @DisplayName("Manager")
    class ManagerTests {

        @Test
        @DisplayName("é um Employee")
        void isAnEmployee() {
            assertInstanceOf(Employee.class, new Manager("Carlos", 5000, 1500));
        }

        @Test
        @DisplayName("salário = base + bônus")
        void salary() {
            assertEquals(6500.0, new Manager("Carlos", 5000, 1500).salary(), 1e-9);
        }

        @Test
        @DisplayName("describe() herdado já usa o salary() sobrescrito")
        void describeUsesOverriddenSalary() {
            assertEquals("Carlos - R$ 6500.00", new Manager("Carlos", 5000, 1500).describe());
        }

        @Test
        @DisplayName("bônus negativo é recusado e nome/base passam pelo super")
        void validation() {
            assertThrows(IllegalArgumentException.class, () -> new Manager("Carlos", 5000, -1));
            assertThrows(IllegalArgumentException.class, () -> new Manager("", 5000, 100));
            Manager m = new Manager("Carlos", 5000, 100);
            assertEquals("Carlos", m.getName());
            assertEquals(5000.0, m.getBaseSalary(), 1e-9);
        }
    }

    @Nested
    @DisplayName("SalesPerson")
    class SalesPersonTests {

        @Test
        @DisplayName("salário = base + vendas x comissão")
        void salary() {
            SalesPerson s = new SalesPerson("Duda", 2000, 0.05);
            assertEquals(2000.0, s.salary(), 1e-9);
            s.registerSale(10_000);
            s.registerSale(4_000);
            assertEquals(14_000.0, s.getTotalSales(), 1e-9);
            assertEquals(2700.0, s.salary(), 1e-9);
            assertEquals("Duda - R$ 2700.00", s.describe());
        }

        @Test
        @DisplayName("comissão fora de 0..1 e venda não positiva são recusadas")
        void validation() {
            assertThrows(IllegalArgumentException.class, () -> new SalesPerson("Duda", 2000, 1.5));
            assertThrows(IllegalArgumentException.class, () -> new SalesPerson("Duda", 2000, -0.1));
            SalesPerson s = new SalesPerson("Duda", 2000, 0.1);
            assertThrows(IllegalArgumentException.class, () -> s.registerSale(0));
        }
    }
}
