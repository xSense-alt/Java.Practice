package semester1.homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class Homework_12 {

    public static void main(String[] args) {
        runTask1();
        System.out.println();
        runTask2();
    }

    // ===================== ЗАВДАННЯ 1 =====================

    private static final class Point2D {
        private final int x;
        private final int y;

        public Point2D(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public double distanceFromOrigin() {
            return Math.sqrt((double) x * x + (double) y * y);
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Point2D other)) {
                return false;
            }
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public String toString() {
            return "(" + x + "; " + y + ")";
        }
    }

    public static HashSet<Point2D> union(HashSet<Point2D> a, HashSet<Point2D> b) {
        HashSet<Point2D> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }

    public static HashSet<Point2D> intersection(HashSet<Point2D> a, HashSet<Point2D> b) {
        HashSet<Point2D> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }

    public static HashSet<Point2D> difference(HashSet<Point2D> a, HashSet<Point2D> b) {
        HashSet<Point2D> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

    public static int removeFarPoints(HashSet<Point2D> points, double maxRadius) {
        int removed = 0;
        Iterator<Point2D> iterator = points.iterator();
        while (iterator.hasNext()) {
            Point2D point = iterator.next();
            if (point.distanceFromOrigin() > maxRadius) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    private static void runTask1() {
        System.out.println("================ ЗАВДАННЯ 1: ГЕОДЕЗИЧНИЙ РАДАР ================");

        ArrayList<Point2D> rawA = new ArrayList<>(List.of(
                new Point2D(0, 0), new Point2D(3, 4), new Point2D(1, 2),
                new Point2D(3, 4), new Point2D(6, 8), new Point2D(5, 0),
                new Point2D(1, 2)
        ));
        ArrayList<Point2D> rawB = new ArrayList<>(List.of(
                new Point2D(3, 4), new Point2D(5, 0), new Point2D(2, 2),
                new Point2D(8, 6), new Point2D(2, 2), new Point2D(0, 10)
        ));

        HashSet<Point2D> setA = new HashSet<>(rawA);
        HashSet<Point2D> setB = new HashSet<>(rawB);
        System.out.println("Сенсор A: " + rawA.size() + " записів, унікальних: " + setA.size() + " " + setA);
        System.out.println("Сенсор B: " + rawB.size() + " записів, унікальних: " + setB.size() + " " + setB);

        HashSet<Point2D> all = union(setA, setB);
        HashSet<Point2D> shared = intersection(setA, setB);
        HashSet<Point2D> onlyA = difference(setA, setB);
        System.out.println("\n--- Операції над множинами ---");
        System.out.println("Об'єднання A U B [" + all.size() + "]: " + all);
        System.out.println("Перетин A ∩ B [" + shared.size() + "]: " + shared);
        System.out.println("Різниця A \\ B [" + onlyA.size() + "]: " + onlyA);

        System.out.println("\n--- Фільтрація через Iterator (R_max = 7.0) ---");
        int removed = removeFarPoints(all, 7.0);
        System.out.println("Видалено точок поза радіусом: " + removed);
        System.out.println("Залишилося в зоні [" + all.size() + "]: " + all);
        System.out.println("================================================================");
    }

    // ===================== ЗАВДАННЯ 2 =====================

    private static abstract class Payment {
        private final String id;
        private final String shopName;
        private final double amount;

        protected Payment(String id, String shopName, double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Сума платежу має бути додатною");
            }
            this.id = Objects.requireNonNull(id);
            this.shopName = Objects.requireNonNull(shopName);
            this.amount = amount;
        }

        public String getId() {
            return id;
        }

        public String getShopName() {
            return shopName;
        }

        public double getAmount() {
            return amount;
        }

        public abstract double calculateFee();

        public double getNetAmount() {
            return amount - calculateFee();
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Payment other)) {
                return false;
            }
            return id.equals(other.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    private static final class CardPayment extends Payment {
        public CardPayment(String id, String shopName, double amount) {
            super(id, shopName, amount);
        }

        @Override
        public double calculateFee() {
            return getAmount() * 0.015;
        }
    }

    private static final class TransferPayment extends Payment {
        public TransferPayment(String id, String shopName, double amount) {
            super(id, shopName, amount);
        }

        @Override
        public double calculateFee() {
            return getAmount() * 0.02 + 20.0;
        }
    }

    private static final class PaymentProcessor {
        private final ArrayList<Payment> payments = new ArrayList<>();
        private final HashSet<String> blockedShops;
        private final double maxLimit;

        public PaymentProcessor(HashSet<String> blockedShops, double maxLimit) {
            this.blockedShops = new HashSet<>(blockedShops);
            this.maxLimit = maxLimit;
        }

        public void addPayment(Payment payment) {
            payments.add(Objects.requireNonNull(payment));
        }

        public HashSet<String> getBlockedShopsCopy() {
            return new HashSet<>(blockedShops);
        }

        public ArrayList<Payment> getPaymentsCopy() {
            return new ArrayList<>(payments);
        }

        public int cleanPayments() {
            int removed = 0;
            HashSet<String> seenIds = new HashSet<>();
            Iterator<Payment> iterator = payments.iterator();

            while (iterator.hasNext()) {
                Payment payment = iterator.next();
                String reason = null;

                if (!seenIds.add(payment.getId())) {
                    reason = "ДУБЛІКАТ";
                } else if (blockedShops.contains(payment.getShopName())) {
                    reason = "ЧОРНИЙ СПИСОК";
                } else if (payment.getAmount() > maxLimit) {
                    reason = "ПОНАД ЛІМІТ";
                }

                if (reason != null) {
                    System.out.printf(Locale.US, "[%s] %s | %s (%.2f грн) — видалено%n",
                            reason, payment.getId(), payment.getShopName(), payment.getAmount());
                    iterator.remove();
                    removed++;
                }
            }
            return removed;
        }

        public double getTotalGross() {
            double total = 0;
            for (Payment payment : payments) {
                total += payment.getAmount();
            }
            return total;
        }

        public double getTotalFees() {
            double total = 0;
            for (Payment payment : payments) {
                total += payment.calculateFee();
            }
            return total;
        }

        public HashSet<String> getApprovedShops() {
            HashSet<String> shops = new HashSet<>();
            for (Payment payment : payments) {
                shops.add(payment.getShopName());
            }
            return shops;
        }
    }

    private static void runTask2() {
        System.out.println("================ ЗАВДАННЯ 2: ПЛАТІЖНИЙ ФІЛЬТР ================");

        PaymentProcessor processor = new PaymentProcessor(
                new HashSet<>(Set.of("ScamShop", "FakeStore")), 20000.0
        );
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000));
        processor.addPayment(new TransferPayment("P-02", "Comfy", 10000));
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000));
        processor.addPayment(new CardPayment("P-03", "ScamShop", 5000));
        processor.addPayment(new TransferPayment("P-04", "LuxWatch", 25000));
        processor.addPayment(new CardPayment("P-05", "Rozetka", 2000));
        processor.addPayment(new TransferPayment("P-06", "Allo", 5000));

        System.out.println("Чорний список магазинів: " + processor.getBlockedShopsCopy());
        System.out.println("Ліміт одного платежу: 20000.00 грн");
        System.out.println("Вхідних платежів: " + processor.getPaymentsCopy().size());

        System.out.println("\n--- Очищення черги через Iterator.remove() ---");
        int removed = processor.cleanPayments();

        ArrayList<Payment> approved = processor.getPaymentsCopy();
        System.out.println("\n--- Схвалені платежі (залишилося " + approved.size() + ") ---");
        for (Payment payment : approved) {
            System.out.printf(Locale.US,
                    "%s | %-8s | Сума: %8.2f | Комісія: %7.2f | Нетто: %8.2f грн%n",
                    payment.getId(), payment.getShopName(), payment.getAmount(),
                    payment.calculateFee(), payment.getNetAmount());
        }

        System.out.println("\n--- Фінансовий підсумок ---");
        System.out.println("Видалено платежів: " + removed + " | Схвалено: " + approved.size());
        System.out.printf(Locale.US, "Загальна сума (брутто): %.2f грн%n", processor.getTotalGross());
        System.out.printf(Locale.US, "Загальна комісія: %.2f грн%n", processor.getTotalFees());
        System.out.printf(Locale.US, "Чиста сума (нетто): %.2f грн%n",
                processor.getTotalGross() - processor.getTotalFees());
        System.out.println("Унікальні магазини [" + processor.getApprovedShops().size() + "]: "
                + processor.getApprovedShops());
        System.out.println("================================================================");
    }
}
