package semester1.Practice13;

import java.util.*;

// Допоміжні класи для завдань 19–24, 27–28.
class Student {
    private String id, fullName;
    private double gpa;
    Student(String id, String fullName, double gpa) { this.id = id; this.fullName = fullName; this.gpa = gpa; }
    String getId() { return id; }
    double getGpa() { return gpa; }
    void setGpa(double gpa) { this.gpa = gpa; }
    public String toString() { return fullName + " (" + id + ", GPA=" + gpa + ")"; }
}
class Point2D {
    // final захищає ключ від зміни координат після додавання в HashMap.
    private final int x, y;
    Point2D(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Point2D)) return false;
        Point2D p = (Point2D) obj;
        return x == p.x && y == p.y;
    }
    @Override public int hashCode() { return Objects.hash(x, y); }
    @Override public String toString() { return "(" + x + ", " + y + ")"; }
}
class ConfigManager {
    private HashMap<String, String> params = new HashMap<>();
    void setParam(String key, String value) {
        if (key != null && !key.trim().isEmpty()) params.put(key, value);
    }
    String getParam(String key, String defaultValue) { return params.getOrDefault(key, defaultValue); }
    HashMap<String, String> getAllParamsCopy() { return new HashMap<>(params); }
}
class Product {
    private String sku, name;
    private double price;
    Product(String sku, String name, double price) { this.sku = sku; this.name = name; this.price = price; }
    String getSku() { return sku; }
    double getPrice() { return price; }
    @Override public String toString() { return name + " (" + sku + ", " + price + " грн)"; }
}
class StoreCatalog {
    private HashMap<String, Product> productsBySku = new HashMap<>();
    boolean addProduct(Product p) {
        if (productsBySku.containsKey(p.getSku())) return false;
        productsBySku.put(p.getSku(), p); return true;
    }
    Product findBySku(String sku) { return productsBySku.get(sku); }
    void removeExpensive(double maxPrice) {
        Iterator<Map.Entry<String, Product>> it = productsBySku.entrySet().iterator();
        while (it.hasNext()) if (it.next().getValue().getPrice() > maxPrice) it.remove();
    }
    double getAveragePrice() {
        if (productsBySku.isEmpty()) return 0;
        double sum = 0; for (Product p : productsBySku.values()) sum += p.getPrice();
        return sum / productsBySku.size();
    }
}
abstract class Shape {
    private String id;
    Shape(String id) { this.id = id; }
    String getId() { return id; }
    abstract double getArea();
}
class Circle extends Shape {
    private double radius;
    Circle(String id, double radius) { super(id); this.radius = radius; }
    @Override double getArea() { return Math.PI * radius * radius; }
}
class Rectangle extends Shape {
    private double width, height;
    Rectangle(String id, double width, double height) { super(id); this.width = width; this.height = height; }
    @Override double getArea() { return width * height; }
}
interface Command { void execute(); }
class HelpCommand implements Command { public void execute() { System.out.println("Доступні команди: /help, /status, /version"); } }
class StatusCommand implements Command { public void execute() { System.out.println("Статус: працює"); } }
class VersionCommand implements Command { public void execute() { System.out.println("Версія: 1.0"); } }
class Vector2D {
    private double x, y;
    Vector2D(double x, double y) { this.x = x; this.y = y; }
    double length() { return Math.sqrt(x * x + y * y); }
}
class Transaction {
    private String client;
    private double amount;
    Transaction(String client, double amount) { this.client = client; this.amount = amount; }
    String getClient() { return client; }
    double getAmount() { return amount; }
}
