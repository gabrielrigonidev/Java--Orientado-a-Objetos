package oop.m14_design_principles;

import java.util.List;

/**
 * S — Single Responsibility: uma classe deve ter UM motivo para mudar.
 */
public class SrpExample {

    record Sale(String product, double amount) {
    }

    // ---------- ANTES: calcula, formata e "salva". Três motivos para mudar na mesma classe. ----------
    static class ReportServiceBefore {
        String generateAndSave(List<Sale> sales) {
            double total = 0;
            for (Sale s : sales) {
                total += s.amount();
            }
            String text = "RELATÓRIO\nTotal: " + total;
            System.out.println("[salvando em disco] " + text.replace("\n", " | "));
            return text;
        }
    }

    // ---------- DEPOIS: cada classe com uma responsabilidade ----------
    static class SalesCalculator {
        double total(List<Sale> sales) {
            return sales.stream().mapToDouble(Sale::amount).sum();
        }
    }

    static class ReportFormatter {
        String format(double total) {
            return "RELATÓRIO\nTotal: " + total;
        }
    }

    interface ReportStorage {
        void save(String content);
    }

    static class ReportService {
        private final SalesCalculator calculator = new SalesCalculator();
        private final ReportFormatter formatter = new ReportFormatter();
        private final ReportStorage storage;

        ReportService(ReportStorage storage) {
            this.storage = storage;
        }

        String generate(List<Sale> sales) {
            String text = formatter.format(calculator.total(sales));
            storage.save(text);
            return text;
        }
    }

    public static void main(String[] args) {
        List<Sale> sales = List.of(new Sale("Teclado", 150), new Sale("Mouse", 80));
        new ReportServiceBefore().generateAndSave(sales);
        // Mudar o formato não mexe no cálculo; trocar disco por e-mail não mexe no formato.
        new ReportService(content -> System.out.println("[e-mail] " + content.replace("\n", " | "))).generate(sales);
    }
}
