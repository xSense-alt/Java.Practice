package semester1.homework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Homework_13 {
    public static void main(String[] args) {
        task1();
        System.out.println();
        task2();
    }

    // Завдання 1
    private static void task1() {
        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");
        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        System.out.println("=== Завдання 1. Електронний журнал ===");
        System.out.println("Студент: " + book.studentName);
        if (!book.setGrade("Java", 120)) {
            System.out.println("Оцінку Java = 120 відхилено");
        }
        System.out.printf("Середній бал: %.2f%n", book.getAverageGrade());
        System.out.println("Найкращий предмет: " + book.getBestSubject());
        System.out.println("Англійська: " + book.getGrade("Англійська"));
        System.out.println("Видалено предметів: " + book.removeFailingSubjects(60));
        System.out.printf("Новий середній бал: %.2f%n", book.getAverageGrade());
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("Предметів у копії: " + copy.size());
        System.out.println("Предметів у журналі: " + book.getGradesCopy().size());
    }

    // Завдання 2
    private static void task2() {
        Warehouse warehouse = new Warehouse();
        warehouse.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000), 3);
        warehouse.addProduct(new Product("SKU-2", "Мишка Logitech", 1200), 5);
        warehouse.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500), 2);
        warehouse.addProduct(new Product("SKU-4", "Кабель USB-C", 250), 4);

        System.out.println("=== Завдання 2. Склад товарів ===");
        System.out.printf("Початкова вартість: %.2f грн%n", warehouse.getTotalInventoryValue());
        warehouse.restock("SKU-2", 3);
        warehouse.sell("SKU-1", 1);
        warehouse.sell("SKU-3", 2);
        System.out.println("Продаж 10 кабелів: " + (warehouse.sell("SKU-4", 10) ? "успішно" : "відхилено"));
        warehouse.sell("SKU-4", 4);
        System.out.println("Видалено порожніх позицій: " + warehouse.removeOutOfStock());
        for (Map.Entry<String, Integer> entry : warehouse.getStockCopy().entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " шт.");
        }
        System.out.printf("Підсумкова вартість: %.2f грн%n", warehouse.getTotalInventoryValue());
        HashMap<String, Integer> copy = warehouse.getStockCopy();
        copy.clear();
        System.out.println("Позицій після очищення копії: " + warehouse.getStockCopy().size());
    }

    // Клас для завдання 1
    private static class StudentGradeBook {
        private final String studentName;
        private final HashMap<String, Integer> grades = new HashMap<>();

        StudentGradeBook(String studentName) {
            this.studentName = studentName;
        }

        boolean setGrade(String subject, int score) {
            if (subject == null || subject.trim().isEmpty() || score < 0 || score > 100) return false;
            grades.put(subject, score);
            return true;
        }

        int getGrade(String subject) {
            return grades.getOrDefault(subject, 0);
        }

        double getAverageGrade() {
            if (grades.isEmpty()) return 0.0;
            int sum = 0;
            for (int grade : grades.values()) sum += grade;
            return (double) sum / grades.size();
        }

        String getBestSubject() {
            String best = "Немає";
            int max = -1;
            for (Map.Entry<String, Integer> entry : grades.entrySet()) {
                if (entry.getValue() > max) {
                    max = entry.getValue();
                    best = entry.getKey();
                }
            }
            return best.equals("Немає") ? best : best + " (" + max + ")";
        }

        int removeFailingSubjects(int minPassScore) {
            int removed = 0;
            Iterator<Map.Entry<String, Integer>> it = grades.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() < minPassScore) {
                    it.remove();
                    removed++;
                }
            }
            return removed;
        }

        HashMap<String, Integer> getGradesCopy() {
            return new HashMap<>(grades);
        }
    }

    // Класи для завдання 2
    private static class Product {
        private final String sku;
        private final String name;
        private final double price;

        Product(String sku, String name, double price) {
            if (price <= 0) throw new IllegalArgumentException("Ціна має бути додатною");
            this.sku = sku;
            this.name = name;
            this.price = price;
        }

        String getSku() { return sku; }
        String getName() { return name; }
        double getPrice() { return price; }

        @Override
        public String toString() { return name + " (" + sku + ", " + price + " грн)"; }
    }

    private static class Warehouse {
        private final HashMap<String, Product> catalog = new HashMap<>();
        private final HashMap<String, Integer> stock = new HashMap<>();

        boolean addProduct(Product p, int initialQty) {
            if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())) return false;
            catalog.put(p.getSku(), p);
            stock.put(p.getSku(), initialQty);
            return true;
        }

        boolean restock(String sku, int amount) {
            if (!catalog.containsKey(sku) || amount <= 0) return false;
            stock.put(sku, stock.getOrDefault(sku, 0) + amount);
            return true;
        }

        boolean sell(String sku, int qty) {
            if (qty <= 0 || stock.getOrDefault(sku, 0) < qty) return false;
            stock.put(sku, stock.get(sku) - qty);
            return true;
        }

        int removeOutOfStock() {
            int removed = 0;
            Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Integer> entry = it.next();
                if (entry.getValue() == 0) {
                    catalog.remove(entry.getKey());
                    it.remove();
                    removed++;
                }
            }
            return removed;
        }

        double getTotalInventoryValue() {
            double total = 0;
            for (Map.Entry<String, Integer> entry : stock.entrySet()) {
                total += catalog.get(entry.getKey()).getPrice() * entry.getValue();
            }
            return total;
        }

        HashMap<String, Integer> getStockCopy() {
            return new HashMap<>(stock);
        }
    }
}
