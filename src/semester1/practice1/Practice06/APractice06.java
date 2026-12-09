package semester1.practice1.Practice06;

import java.util.Locale;
import java.util.Objects;

public class APractice06 {
    public static void main(String[] args) {
        System.out.println("=== Завдання 1 ===");
        Student s1 = new Student();
        s1.name = "Сергій";
        s1.age = 17;
        s1.gpa = 4.75;
        System.out.println(s1.name + ", " + s1.age + ", " + s1.gpa);
        System.out.println();

        System.out.println("=== Завдання 2 ===");
        Car car1 = new Car();
        car1.brand = "Toyota"; car1.model = "Camry"; car1.year = 2021; car1.speed = 180;
        Car car2 = new Car();
        car2.brand = "BMW"; car2.model = "M5"; car2.year = 2023; car2.speed = 250;
        System.out.println(car1.brand + " " + car1.model + ", " + car1.year + ", " + car1.speed);
        System.out.println(car2.brand + " " + car2.model + ", " + car2.year + ", " + car2.speed);
        System.out.println("Новіший автомобіль: " + (car1.year > car2.year ? car1.brand : car2.brand));
        System.out.println();

        System.out.println("=== Завдання 3 ===");
        Book emptyBook = new Book();
        System.out.println("Назва: " + emptyBook.title);
        System.out.println("Автор: " + emptyBook.author);
        System.out.println("Сторінок: " + emptyBook.pages);
        System.out.println("Прочитано: " + emptyBook.isRead);
        System.out.println();

        System.out.println("=== Завдання 4 ===");
        Rectangle rectangle = new Rectangle();
        rectangle.width = 7.5;
        rectangle.height = 4.0;
        double area = rectangle.width * rectangle.height;
        double perimeter = 2 * (rectangle.width + rectangle.height);
        System.out.println("Площа: " + area);
        System.out.println("Периметр: " + perimeter);
        System.out.println();

        System.out.println("=== Завдання 5 ===");
        Product product = new Product();
        product.name = "Монітор";
        product.price = 6500.0;
        product.quantity = 8;
        System.out.println(product.name + ": " + (product.price * product.quantity) + " грн");
        System.out.println();

        System.out.println("=== Завдання 6 ===");
        Smartphone phone = new Smartphone();
        phone.model = "Samsung Galaxy";
        phone.batteryLevel = 100;
        phone.isTurnedOn = true;
        phone.batteryLevel = Math.max(0, phone.batteryLevel - 35);
        if (phone.batteryLevel == 0) phone.isTurnedOn = false;
        System.out.println(phone.model + ", заряд: " + phone.batteryLevel + "%, увімкнено: " + phone.isTurnedOn);
        System.out.println();

        System.out.println("=== Завдання 7 ===");
        Point2D a = new Point2D();
        a.x = 0; a.y = 0;
        Point2D b = new Point2D();
        b.x = 3; b.y = 4;
        double distance = Math.sqrt(Math.pow(b.x - a.x, 2) + Math.pow(b.y - a.y, 2));
        System.out.println("Відстань: " + distance);
        System.out.println();

        System.out.println("=== Завдання 8 ===");
        Student first = new Student();
        first.name = "Іван";
        Student second = first;
        second.name = "Петро";
        // Обидві змінні посилаються на той самий об'єкт у пам'яті.
        System.out.println(first.name);
        System.out.println();

        System.out.println("=== Завдання 9 ===");
        Greeter greeter = new Greeter();
        greeter.sayHello();
        greeter.sayHelloTo("Олена");
        System.out.println();

        System.out.println("=== Завдання 10 ===");
        Animal cat = new Animal();
        cat.species = "Кіт"; cat.name = "Барсик";
        Animal dog = new Animal();
        dog.species = "Собака"; dog.name = "Рекс";
        cat.printInfo(); cat.makeSound();
        dog.printInfo(); dog.makeSound();
        System.out.println();

        System.out.println("=== Завдання 11 ===");
        Counter counter = new Counter();
        counter.increment(); counter.increment(); counter.increment();
        counter.decrement();
        counter.printCount();
        counter.reset();
        counter.printCount();
        System.out.println();

        System.out.println("=== Завдання 12 ===");
        TrafficLight light = new TrafficLight();
        light.changeColor("Червоний"); light.showSignal();
        light.changeColor("Жовтий"); light.showSignal();
        light.changeColor("Зелений"); light.showSignal();
        System.out.println();

        System.out.println("=== Завдання 13 ===");
        Player player = new Player();
        player.nickname = "USEC";
        player.takeDamage(45);
        System.out.println("Здоров'я після шкоди: " + player.health);
        player.heal(20);
        System.out.println("Після лікування: " + player.health);
        player.takeDamage(100);
        System.out.println();

        System.out.println("=== Завдання 14 ===");
        Lamp lamp = new Lamp();
        lamp.turnOn(); lamp.status();
        lamp.toggle(); lamp.status();
        lamp.toggle(); lamp.status();
        lamp.turnOff(); lamp.status();
        System.out.println();

        System.out.println("=== Завдання 15 ===");
        Stopwatch watch = new Stopwatch();
        watch.tick();
        watch.addSeconds(124);
        watch.displayTime();
        System.out.println();

        System.out.println("=== Завдання 16 ===");
        Printer printer = new Printer();
        printer.model = "HP LaserJet";
        printer.paperCount = 12;
        printer.printDocument("Звіт", 5);
        printer.printDocument("Посібник", 10);
        System.out.println("Залишок паперу: " + printer.paperCount);
        System.out.println();

        System.out.println("=== Завдання 17 ===");
        SimpleCalculator calculator = new SimpleCalculator();
        int sum = calculator.add(12, 4);
        int difference = calculator.subtract(12, 4);
        int prod = calculator.multiply(12, 4);
        double quotient = calculator.divide(12, 4);
        System.out.println(sum + ", " + difference + ", " + product + ", " + quotient);
        calculator.divide(12, 0);
        System.out.println();

        System.out.println("=== Завдання 18 ===");
        Circle circle = new Circle();
        circle.radius = 5.0;
        System.out.println("Площа: " + circle.getArea());
        System.out.println("Довжина кола: " + circle.getCircumference());
        System.out.println();

        System.out.println("=== Завдання 19 ===");
        TemperatureConverter converter = new TemperatureConverter();
        double fahrenheit = converter.celsiusToFahrenheit(25);
        System.out.println("25°C = " + fahrenheit + "°F");
        System.out.println(fahrenheit + "°F = " + converter.fahrenheitToCelsius(fahrenheit) + "°C");
        System.out.println();

        System.out.println("=== Завдання 20 ===");
        NumberChecker checker = new NumberChecker();
        for (int number : new int[]{7, 12, -5}) {
            System.out.println(number + ": парне=" + checker.isEven(number)
                + ", додатне=" + checker.isPositive(number)
                + ", просте=" + checker.isPrime(number));
        }
        System.out.println();

        System.out.println("=== Завдання 21 ===");
        CurrencyExchange exchange = new CurrencyExchange();
        System.out.printf(Locale.US, "10000 грн = %.2f USD%n", exchange.toUSD(10000));
        System.out.printf(Locale.US, "100 USD = %.2f грн%n", exchange.toUAH(100));
        System.out.println();

        System.out.println("=== Завдання 22 ===");
        Employee employee = new Employee();
        employee.name = "Олександр";
        employee.baseSalary = 30000;
        employee.bonusPercentage = 15;
        System.out.println("Співробітник: " + employee.name);
        System.out.println("Повна зарплата: " + employee.calculateTotalSalary());
        System.out.println("Податки: " + employee.calculateTax());
        System.out.println();

        System.out.println("=== Завдання 23 ===");
        TextFormatter formatter = new TextFormatter();
        System.out.println(formatter.formatTitle("Програмування"));
        System.out.println("Голосних: " + formatter.countVowels("Програмування"));
        System.out.println();

        System.out.println("=== Завдання 24 ===");
        Triangle triangle = new Triangle();
        triangle.a = 3; triangle.b = 4; triangle.c = 5;
        System.out.println("Існує: " + triangle.isValid());
        System.out.println("Периметр: " + triangle.getPerimeter());
        System.out.println("Площа: " + triangle.getArea());
        System.out.println();

        System.out.println("=== Завдання 25 ===");
        SecretVault vault = new SecretVault();
        // vault.secretCode = "hacked"; // Помилка компілятора: secretCode has private access
        System.out.println("Вірний код: " + vault.verifyCode("Pass123"));
        System.out.println("Хибний код: " + vault.verifyCode("hacked"));
        System.out.println();

        System.out.println("=== Завдання 26 ===");
        UserAccount user = new UserAccount();
        user.setCredentials("student", "java123");
        System.out.println("Вхід: " + user.login("student", "java123"));
        user.changePassword("wrong", "new123");
        user.changePassword("java123", "new123");
        System.out.println("Вхід із новим паролем: " + user.login("student", "new123"));
        System.out.println();

        System.out.println("=== Завдання 27 ===");
        BankAccount account = new BankAccount();
        account.setAccountNumber("UA123456");
        account.deposit(1000);
        System.out.println("Зняти 1500: " + account.withdraw(1500));
        System.out.println("Зняти 400: " + account.withdraw(400));
        System.out.println("Залишок: " + account.getBalance());
        System.out.println();

        System.out.println("=== Завдання 28 ===");
        Thermometer thermometer = new Thermometer();
        thermometer.setTemperature(22.5);
        thermometer.setTemperature(-300);
        System.out.println("Температура: " + thermometer.getTemperature());
        System.out.println();

        System.out.println("=== Завдання 29 ===");
        CarSpeedometer speedometer = new CarSpeedometer();
        speedometer.accelerate(300);
        System.out.println("Після розгону: " + speedometer.getSpeed());
        speedometer.brake(500);
        System.out.println("Після гальмування: " + speedometer.getSpeed());
        System.out.println();

        System.out.println("=== Завдання 30 ===");
        Person firstPerson = new Person();
        firstPerson.setName("Андрій"); firstPerson.setAge(18);
        Person secondPerson = new Person();
        secondPerson.setName("Марія"); secondPerson.setAge(20);
        firstPerson.printSummary();
        secondPerson.printSummary();
        System.out.println();

        System.out.println("=== Завдання 31 ===");
        DiscountCard card = new DiscountCard();
        card.setOwnerName("Іван");
        card.addPurchase(3000); card.printCardInfo();
        card.addPurchase(4000); card.printCardInfo();
        System.out.println();

        System.out.println("=== Завдання 32 ===");
        SmartDoorLock lock = new SmartDoorLock();
        lock.enterPin(1111);
        lock.enterPin(2222);
        lock.enterPin(3333);
        lock.enterPin(1234);
        System.out.println();

        System.out.println("=== Завдання 33 ===");
        GradeBook book = new GradeBook();
        book.setData("Денис", new int[]{85, 92, 78, 96, 65});
        System.out.println("Середня: " + book.getAverage());
        System.out.println("Найвища: " + book.getHighestGrade());
        System.out.println("Найнижча: " + book.getLowestGrade());
        System.out.println();

        System.out.println("=== Завдання 34 ===");
        ArrayStats stats = new ArrayStats();
        stats.setNumbers(new int[]{3, 8, 12, 5, 0, -3, 4, 11, 6, 7});
        System.out.println("Парних: " + stats.countEvens());
        System.out.println("Непарних: " + stats.countOdds());
        System.out.println("Сума: " + stats.calculateSum());
        System.out.println();

        System.out.println("=== Завдання 35 ===");
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(100); cart.addItem(250); cart.addItem(400);
        System.out.println("Чек до знижки: " + cart.getTotalCost());
        cart.applyDiscount(15);
        System.out.println("Чек після знижки: " + cart.getTotalCost());
        System.out.println();

        System.out.println("=== Завдання 36 ===");
        TemperatureTracker tracker = new TemperatureTracker();
        tracker.setTemps(new double[]{15.5, 17, 19, 18.5, 21, 16, 14});
        tracker.printWeeklyReport();
        System.out.println("Днів вище 18°C: " + tracker.countDaysAbove(18));
        System.out.println();

        System.out.println("=== Завдання 37 ===");
        ArraySearcher searcher = new ArraySearcher();
        searcher.setData(new int[]{5, 12, 8, 12, 3});
        System.out.println("Число 8 є: " + searcher.contains(8) + ", індекс: " + searcher.findIndex(8));
        System.out.println("Число 99 є: " + searcher.contains(99) + ", індекс: " + searcher.findIndex(99));
        System.out.println();

        System.out.println("=== Завдання 38 ===");
        Vector3D vector = new Vector3D();
        vector.setCoords(2, 3, 6);
        System.out.println("Довжина: " + vector.getMagnitude());
        vector.multiplyByScalar(2);
        vector.printVector();
        System.out.println();

        System.out.println("=== Завдання 39 ===");
        Matrix2D matrix = new Matrix2D();
        matrix.setGrid(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        matrix.printMatrix();
        System.out.println("Загальна сума: " + matrix.getTotalSum());
        System.out.println("Сума другого рядка: " + matrix.getRowSum(1));
        System.out.println();

        System.out.println("=== Завдання 40 ===");
        MatrixDiagonals diagonals = new MatrixDiagonals();
        diagonals.setMatrix(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        System.out.println("Головна діагональ: " + diagonals.getMainDiagonalSum());
        System.out.println("Побічна діагональ: " + diagonals.getAntiDiagonalSum());
        System.out.println("Суми однакові: " + diagonals.isDiagonalSymmetric());
    }
}

class Student { public String name; public int age; public double gpa; }
class Car { public String brand, model; public int year, speed; }
class Book { public String title, author; public int pages; public boolean isRead; }
class Rectangle { public double width, height; }
class Product { public String name; public double price; public int quantity; }
class Smartphone { public String model; public int batteryLevel; public boolean isTurnedOn; }
class Point2D { public double x, y; }

class Greeter {
    public void sayHello() { System.out.println("Привіт усім!"); }
    public void sayHelloTo(String name) { System.out.println("Привіт, " + name + "! Раді тебе бачити."); }
}

class Animal {
    public String species, name;
    public void makeSound() { System.out.println(name + " видає звук!"); }
    public void printInfo() { System.out.println("Вид: " + species + ", кличка: " + name); }
}

class Counter {
    public int count;
    public void increment() { count++; }
    public void decrement() { count--; }
    public void reset() { count = 0; }
    public void printCount() { System.out.println("Лічильник: " + count); }
}

class TrafficLight {
    public String currentColor;
    public void changeColor(String newColor) { currentColor = newColor; }
    public void showSignal() {
        if ("Червоний".equals(currentColor)) System.out.println("Стій!");
        else if ("Жовтий".equals(currentColor)) System.out.println("Увага!");
        else if ("Зелений".equals(currentColor)) System.out.println("Їдь!");
        else System.out.println("Невідомий сигнал");
    }
}

class Player {
    public String nickname;
    public int health = 100;
    public void takeDamage(int damage) {
        if (damage <= 0) return;
        health = Math.max(0, health - damage);
        if (health == 0) System.out.println(nickname + " загинув!");
    }
    public void heal(int amount) { if (amount > 0) health = Math.min(100, health + amount); }
}

class Lamp {
    public boolean isOn;
    public void turnOn() { isOn = true; }
    public void turnOff() { isOn = false; }
    public void toggle() { isOn = !isOn; }
    public void status() { System.out.println(isOn ? "Лампа світить" : "Лампа вимкнена"); }
}

class Stopwatch {
    public int seconds;
    public void tick() { seconds++; }
    public void addSeconds(int s) { if (s > 0) seconds += s; }
    public void displayTime() { System.out.printf("%02d:%02d%n", seconds / 60, seconds % 60); }
}

class Printer {
    public String model;
    public int paperCount;
    public void printDocument(String title, int pages) {
        if (pages <= 0) { System.out.println("Некоректна кількість сторінок"); return; }
        if (paperCount >= pages) {
            paperCount -= pages;
            System.out.println("Надруковано: " + title + " (" + pages + " стор.)");
        } else {
            System.out.println("Помилка: Недостатньо паперу в принтері " + model + "!");
        }
    }
}

class SimpleCalculator {
    public int add(int a, int b) { return a + b; }
    public int subtract(int a, int b) { return a - b; }
    public int multiply(int a, int b) { return a * b; }
    public double divide(int a, int b) {
        if (b == 0) { System.out.println("Ділення на нуль!"); return 0.0; }
        return (double) a / b;
    }
}

class Circle {
    public double radius;
    public double getArea() { return Math.PI * radius * radius; }
    public double getCircumference() { return 2 * Math.PI * radius; }
}

class TemperatureConverter {
    public double celsiusToFahrenheit(double c) { return c * 1.8 + 32; }
    public double fahrenheitToCelsius(double f) { return (f - 32) / 1.8; }
}

class NumberChecker {
    public boolean isEven(int n) { return n % 2 == 0; }
    public boolean isPositive(int n) { return n > 0; }
    public boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int divisor = 2; divisor <= n / divisor; divisor++) {
            if (n % divisor == 0) return false;
        }
        return true;
    }
}

class CurrencyExchange {
    public double usdRate = 41.5;
    public double toUSD(double uah) { return uah / usdRate; }
    public double toUAH(double usd) { return usd * usdRate; }
}

class Employee {
    public String name;
    public double baseSalary, bonusPercentage;
    public double calculateTotalSalary() { return baseSalary * (1 + bonusPercentage / 100); }
    public double calculateTax() { return calculateTotalSalary() * 0.195; }
}

class TextFormatter {
    public String formatTitle(String text) { return "*** " + text.toUpperCase(Locale.ROOT) + " ***"; }
    public int countVowels(String text) {
        int count = 0;
        String vowels = "аоуеиіяюєїaeiou";
        for (char ch : text.toLowerCase(Locale.ROOT).toCharArray()) {
            if (vowels.indexOf(ch) >= 0) count++;
        }
        return count;
    }
}

class Triangle {
    public double a, b, c;
    public boolean isValid() {
        return a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a;
    }
    public double getPerimeter() { return a + b + c; }
    public double getArea() {
        if (!isValid()) return 0.0;
        double p = getPerimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}

class SecretVault {
    private String secretCode = "Pass123";
    public boolean verifyCode(String attempt) { return secretCode.equals(attempt); }
}

class UserAccount {
    private String username, password;
    public void setCredentials(String u, String p) { username = u; password = p; }
    public boolean login(String enteredUser, String enteredPass) {
        return Objects.equals(username, enteredUser) && Objects.equals(password, enteredPass);
    }
    public void changePassword(String oldPass, String newPass) {
        if (password != null && password.equals(oldPass)) {
            password = newPass;
            System.out.println("Пароль змінено");
        } else {
            System.out.println("Неправильний старий пароль");
        }
    }
}

class BankAccount {
    private String accountNumber;
    private double balance;
    public void setAccountNumber(String number) { this.accountNumber = number; }
    public void deposit(double amount) { if (amount > 0) balance += amount; }
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
    public double getBalance() { return balance; }
}

class Thermometer {
    private double temperature;
    public void setTemperature(double t) {
        if (t < -273.15) System.out.println("Помилка: температура нижча за абсолютний нуль");
        else temperature = t;
    }
    public double getTemperature() { return temperature; }
}

class CarSpeedometer {
    private int speed = 0;
    public void accelerate(int delta) {
        if (delta > 0) speed = (int) Math.min(240L, (long) speed + delta);
    }
    public void brake(int delta) {
        if (delta > 0) speed = (int) Math.max(0L, (long) speed - delta);
    }
    public int getSpeed() { return speed; }
}

class Person {
    private String name;
    private int age;
    public void setName(String name) { this.name = name; }
    public void setAge(int age) {
        if (age >= 0 && age <= 120) this.age = age;
        else System.out.println("Некоректний вік: " + age);
    }
    public void printSummary() { System.out.println(name + ", " + age + " років"); }
}

class DiscountCard {
    private String ownerName;
    private double totalSpent;
    private int discountPercent = 1;
    public void setOwnerName(String name) { ownerName = name; }
    public void addPurchase(double cost) {
        if (cost <= 0) return;
        totalSpent += cost;
        if (totalSpent >= 10000) discountPercent = 10;
        else if (totalSpent >= 5000) discountPercent = 5;
        else discountPercent = 1;
    }
    public void printCardInfo() {
        System.out.println(ownerName + ": витрачено " + totalSpent + " грн, знижка " + discountPercent + "%");
    }
}

class SmartDoorLock {
    private int pinCode = 1234;
    private boolean isLocked = true;
    private int failedAttempts = 0;
    public void enterPin(int enteredPin) {
        if (failedAttempts >= 3) {
            System.out.println("СИСТЕМА ЗАБЛОКОВАНА! Викличте охорону.");
            return;
        }
        if (enteredPin == pinCode) {
            isLocked = false;
            failedAttempts = 0;
            System.out.println("Замок відчинено");
        } else {
            failedAttempts++;
            System.out.println("Невірний PIN. Спроб: " + failedAttempts);
        }
    }
}

class GradeBook {
    private String studentName;
    private int[] grades;
    public void setData(String name, int[] g) {
        studentName = name;
        grades = g == null ? new int[0] : g.clone();
    }
    public double getAverage() {
        if (grades == null || grades.length == 0) return 0;
        int sum = 0;
        for (int grade : grades) sum += grade;
        return (double) sum / grades.length;
    }
    public int getHighestGrade() {
        if (grades == null || grades.length == 0) return 0;
        int highest = grades[0];
        for (int grade : grades) if (grade > highest) highest = grade;
        return highest;
    }
    public int getLowestGrade() {
        if (grades == null || grades.length == 0) return 0;
        int lowest = grades[0];
        for (int grade : grades) if (grade < lowest) lowest = grade;
        return lowest;
    }
}

class ArrayStats {
    private int[] numbers;
    public void setNumbers(int[] nums) { numbers = nums == null ? new int[0] : nums.clone(); }
    public int countEvens() {
        int count = 0;
        if (numbers != null) for (int n : numbers) if (n % 2 == 0) count++;
        return count;
    }
    public int countOdds() {
        int count = 0;
        if (numbers != null) for (int n : numbers) if (n % 2 != 0) count++;
        return count;
    }
    public int calculateSum() {
        int sum = 0;
        if (numbers != null) for (int n : numbers) sum += n;
        return sum;
    }
}

class ShoppingCart {
    private double[] itemPrices = new double[10];
    private int count;
    public void addItem(double price) {
        if (price >= 0 && count < itemPrices.length) itemPrices[count++] = price;
        else System.out.println("Неможливо додати товар");
    }
    public double getTotalCost() {
        double sum = 0;
        for (int i = 0; i < count; i++) sum += itemPrices[i];
        return sum;
    }
    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) return;
        for (int i = 0; i < count; i++) itemPrices[i] *= 1 - percent / 100;
    }
}

class TemperatureTracker {
    private double[] dailyTemps = new double[7];
    public void setTemps(double[] temps) {
        if (temps == null || temps.length != 7) {
            System.out.println("Потрібно 7 температур");
            return;
        }
        dailyTemps = temps.clone();
    }
    public int countDaysAbove(double threshold) {
        int count = 0;
        for (double temp : dailyTemps) if (temp > threshold) count++;
        return count;
    }
    public void printWeeklyReport() {
        int warmest = 0;
        for (int i = 0; i < dailyTemps.length; i++) {
            System.out.println("День " + (i + 1) + ": " + dailyTemps[i] + "°C");
            if (dailyTemps[i] > dailyTemps[warmest]) warmest = i;
        }
        System.out.println("Найтепліший день: " + (warmest + 1));
    }
}

class ArraySearcher {
    private int[] data;
    public void setData(int[] data) { this.data = data == null ? new int[0] : data.clone(); }
    public boolean contains(int target) { return findIndex(target) >= 0; }
    public int findIndex(int target) {
        if (data == null) return -1;
        for (int i = 0; i < data.length; i++) if (data[i] == target) return i;
        return -1;
    }
}

class Vector3D {
    private double[] coords = new double[3];
    public void setCoords(double x, double y, double z) {
        coords[0] = x; coords[1] = y; coords[2] = z;
    }
    public double getMagnitude() {
        double sum = 0;
        for (double coord : coords) sum += coord * coord;
        return Math.sqrt(sum);
    }
    public void multiplyByScalar(double scalar) {
        for (int i = 0; i < coords.length; i++) coords[i] *= scalar;
    }
    public void printVector() {
        System.out.println("(" + coords[0] + ", " + coords[1] + ", " + coords[2] + ")");
    }
}

class Matrix2D {
    private int[][] grid;
    public void setGrid(int[][] grid) { this.grid = grid; }
    public void printMatrix() {
        if (grid == null) return;
        for (int[] row : grid) {
            for (int number : row) System.out.printf("%4d", number);
            System.out.println();
        }
    }
    public int getTotalSum() {
        int sum = 0;
        if (grid != null) for (int[] row : grid) for (int n : row) sum += n;
        return sum;
    }
    public int getRowSum(int rowIndex) {
        if (grid == null || rowIndex < 0 || rowIndex >= grid.length) return 0;
        int sum = 0;
        for (int n : grid[rowIndex]) sum += n;
        return sum;
    }
}

class MatrixDiagonals {
    private int[][] matrix;
    public void setMatrix(int[][] matrix) { this.matrix = matrix; }
    public int getMainDiagonalSum() {
        int sum = 0;
        if (matrix == null) return sum;
        for (int i = 0; i < matrix.length; i++) sum += matrix[i][i];
        return sum;
    }
    public int getAntiDiagonalSum() {
        int sum = 0;
        if (matrix == null) return sum;
        for (int i = 0; i < matrix.length; i++) sum += matrix[i][matrix.length - 1 - i];
        return sum;
    }
    public boolean isDiagonalSymmetric() { return getMainDiagonalSum() == getAntiDiagonalSum(); }
}