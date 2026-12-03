package semester1.Practice13;

import java.util.*;

public class Practice13 {
    public static void main(String[] args) {
        task1(); task2(); task3(); task4(); task5(); task6();
        task7(); task8(); task9(); task10(); task11(); task12();
        task13(); task14(); task15(); task16(); task17(); task18();
        task19(); task20(); task21(); task22(); task23(); task24();
        task25(); task26(); task27(); task28(); task29(); runFinalSummary();
    }
    static void title(int n) { System.out.println("\n--- Завдання " + n + " ---"); }

    static void task1() {
        title(1);
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "0501111111"); phoneBook.put("Анна", "0502222222");
        phoneBook.put("Максим", "0503333333"); phoneBook.put("Ірина", "0504444444");
        System.out.println("Анна: " + phoneBook.get("Анна") + ", Тарас: " + phoneBook.get("Тарас"));
        phoneBook.put("Олег", "0679999999"); phoneBook.remove("Максим");
        System.out.println("Розмір: " + phoneBook.size() + ", контакти: " + phoneBook);
    }
    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) { System.out.println("Невідома валюта: " + currency); return 0.0; }
        return amount * rates.get(currency);
    }
    static void task2() {
        title(2);
        HashMap<String, Double> rates = new HashMap<>();
        rates.put("USD", 41.2); rates.put("EUR", 44.8); rates.put("GBP", 52.1);
        System.out.println("100 USD = " + convertToUah(rates, "USD", 100));
        System.out.println("PLN: " + rates.getOrDefault("PLN", 0.0) + ", є 44.8: " + rates.containsValue(44.8));
        convertToUah(rates, "PLN", 50);
    }
    static void task3() {
        title(3);
        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark"); settings.put("lang", "uk");
        System.out.println(settings.putIfAbsent("theme", "light"));
        System.out.println(settings.putIfAbsent("fontSize", "14") + " -> " + settings);
        System.out.println(settings.replace("lang", "en"));
        System.out.println(settings.replace("missingKey", "123") + " -> " + settings);
    }
    public static String translate(HashMap<String, String> dict, String word) {
        if (word == null) return "Невідомо";
        return dict.getOrDefault(word.trim().toLowerCase(Locale.ROOT), "Переклад не знайдено");
    }
    static void task4() {
        title(4);
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко"); dict.put("book", "книга"); dict.put("cat", "кіт");
        dict.put("dog", "собака"); dict.put("sun", "сонце"); dict.put("water", "вода");
        for (String word : new String[]{"Apple", "  BOOK  ", "unknown", null})
            System.out.println(word + " -> " + translate(dict, word));
    }
    public static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) return "Користувача не знайдено";
        return Objects.equals(db.get(user), pass) ? "Вхід успішний" : "Невірний пароль";
    }
    static void task5() {
        title(5);
        HashMap<String, String> db = new HashMap<>();
        db.put("oleh", "a123"); db.put("anna", "b234"); db.put("max", "c345"); db.put("ira", "d456");
        System.out.println(login(db, "anna", "b234"));
        System.out.println(login(db, "anna", "wrong"));
        System.out.println(login(db, "taras", "123"));
    }
    public static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points > 0) map.put(client, map.getOrDefault(client, 0) + points);
    }
    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        if (cost < 0 || map.getOrDefault(client, 0) < cost) return false;
        map.put(client, map.get(client) - cost); return true;
    }
    static void task6() {
        title(6);
        HashMap<String, Integer> bonuses = new HashMap<>();
        addPoints(bonuses, "Анна", 40); addPoints(bonuses, "Анна", 30);
        System.out.println("Списати 100: " + spendPoints(bonuses, "Анна", 100));
        System.out.println("Списати 25: " + spendPoints(bonuses, "Анна", 25) + ", " + bonuses);
    }
    static void task7() {
        title(7);
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 90); grades.put("Математика", 78); grades.put("Англійська", 85);
        grades.put("Фізика", 72); grades.put("Історія", 95);
        System.out.println("Предмети: " + grades.keySet());
        int sum = 0; for (int grade : grades.values()) sum += grade;
        System.out.println("Сума: " + sum + ", середній: " + (double) sum / grades.size());
        for (Map.Entry<String, Integer> e : grades.entrySet()) System.out.println(e.getKey() + ": " + e.getValue());
    }
    static void task8() {
        title(8);
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Борщ", 90.0); menu.put("Піца", 210.0); menu.put("Чай", 35.0);
        menu.put("Кава", 60.0); menu.put("Салат", 120.0); menu.put("Паста", 175.0);
        String maxName = "", minName = ""; double max = -1, min = Double.MAX_VALUE, sum = 0;
        for (Map.Entry<String, Double> e : menu.entrySet()) {
            double p = e.getValue(); sum += p;
            if (p > max) { max = p; maxName = e.getKey(); }
            if (p < min) { min = p; minName = e.getKey(); }
        }
        System.out.println("Найдорожча: " + maxName + " " + max + ", найдешевша: " + minName + " " + min);
        System.out.println("Середня ціна: " + sum / menu.size());
    }
    public static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        for (Map.Entry<String, Double> e : prices.entrySet()) e.setValue(e.getValue() * (1 + percent / 100.0));
    }
    static void task9() {
        title(9);
        HashMap<String, Double> prices = new HashMap<>();
        for (int i = 1; i <= 5; i++) prices.put("Товар " + i, i * 100.0);
        applyPercentChange(prices, 10); System.out.println("+10%: " + prices);
        applyPercentChange(prices, -5); System.out.println("-5%: " + prices);
    }
    static void task10() {
        title(10);
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("A", 3); stock.put("B", 0); stock.put("C", 4);
        stock.put("D", 0); stock.put("E", 2); stock.put("F", 1);
        try {
            for (String key : stock.keySet()) if (stock.get(key) == 0) stock.remove(key);
        } catch (ConcurrentModificationException e) {
            System.out.println("Очікуваний виняток: " + e.getClass().getSimpleName());
        }
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) if (it.next().getValue() <= 0) it.remove();
        System.out.println("Після очищення: " + stock);
    }
    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> e : all.entrySet())
            if (e.getValue() >= minScore) passed.put(e.getKey(), e.getValue());
        return passed;
    }
    static void task11() {
        title(11);
        HashMap<String, Integer> results = new HashMap<>();
        int[] scores = {95, 42, 65, 58, 88, 71, 35};
        for (int i = 0; i < scores.length; i++) results.put("Студент " + (i + 1), scores[i]);
        System.out.println("Усього: " + results.size() + ", склали: " + filterPassed(results, 60));
    }
    public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry) {
        ArrayList<String> cities = new ArrayList<>();
        for (Map.Entry<String, String> e : map.entrySet())
            if (Objects.equals(e.getValue(), targetCountry)) cities.add(e.getKey());
        return cities;
    }
    static void task12() {
        title(12);
        HashMap<String, String> cities = new HashMap<>();
        cities.put("Київ", "Україна"); cities.put("Львів", "Україна");
        cities.put("Варшава", "Польща"); cities.put("Краків", "Польща"); cities.put("Берлін", "Німеччина");
        System.out.println("Україна: " + findCitiesByCountry(cities, "Україна"));
        System.out.println("Польща: " + findCitiesByCountry(cities, "Польща"));
    }
    static void task13() {
        title(13);
        String sentence = "Java це мова і Java це інструмент і Java це круто";
        HashMap<String, Integer> counts = new HashMap<>();
        for (String word : sentence.toLowerCase(Locale.ROOT).split(" "))
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        String top = ""; int max = 0;
        for (Map.Entry<String, Integer> e : counts.entrySet())
            if (e.getValue() > max) { top = e.getKey(); max = e.getValue(); }
        System.out.println(counts + ", найчастіше: " + top + " (" + max + ")");
    }
    public static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char c : text.toLowerCase(Locale.ROOT).toCharArray())
            if (!Character.isWhitespace(c)) counts.put(c, counts.getOrDefault(c, 0) + 1);
        return counts;
    }
    public static boolean areAnagrams(String a, String b) { return countChars(a).equals(countChars(b)); }
    static void task14() {
        title(14);
        System.out.println("listen/silent: " + areAnagrams("listen", "silent"));
        System.out.println("Java/avaj: " + areAnagrams("Java", "avaj"));
        System.out.println("hello/world: " + areAnagrams("hello", "world"));
    }
    static void task15() {
        title(15);
        ArrayList<String> ballots = new ArrayList<>(Arrays.asList(
            "Анна", "Олег", "Анна", "Ірина", "Олег", "Анна", "Ірина", "Анна",
            "Олег", "Анна", "Ірина", "Анна"));
        HashMap<String, Integer> tally = new HashMap<>();
        for (String name : ballots) tally.put(name, tally.getOrDefault(name, 0) + 1);
        String winner = ""; int best = 0;
        for (Map.Entry<String, Integer> e : tally.entrySet()) {
            System.out.printf("%s: %d (%.1f%%)%n", e.getKey(), e.getValue(), 100.0 * e.getValue() / ballots.size());
            if (e.getValue() > best) { best = e.getValue(); winner = e.getKey(); }
        }
        System.out.println("Переможець: " + winner);
    }
    static void task16() {
        title(16);
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};
        HashMap<String, Double> totals = new HashMap<>();
        for (int i = 0; i < categories.length; i++)
            totals.put(categories[i], totals.getOrDefault(categories[i], 0.0) + amounts[i]);
        String top = ""; double max = -1;
        for (Map.Entry<String, Double> e : totals.entrySet())
            if (e.getValue() > max) { max = e.getValue(); top = e.getKey(); }
        System.out.println(totals + ", найбільші витрати: " + top);
    }
    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> result = new HashMap<>(a);
        for (Map.Entry<String, Integer> e : b.entrySet())
            result.put(e.getKey(), result.getOrDefault(e.getKey(), 0) + e.getValue());
        return result;
    }
    static void task17() {
        title(17);
        HashMap<String, Integer> a = new HashMap<>(), b = new HashMap<>();
        a.put("Wood", 5); a.put("Iron", 2); b.put("Iron", 3); b.put("Coal", 7);
        System.out.println("Об'єднаний склад: " + mergeStocks(a, b));
        System.out.println("Оригінали: " + a + " / " + b);
    }
    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        for (Map.Entry<String, Integer> e : order.entrySet())
            if (warehouse.getOrDefault(e.getKey(), 0) < e.getValue()) return false;
        return true;
    }
    static void task18() {
        title(18);
        HashMap<String, Integer> warehouse = new HashMap<>(), order = new HashMap<>();
        warehouse.put("Wood", 5); warehouse.put("Iron", 3);
        order.put("Wood", 2); order.put("Iron", 4);
        if (canFulfillOrder(warehouse, order)) {
            for (Map.Entry<String, Integer> e : order.entrySet())
                warehouse.put(e.getKey(), warehouse.get(e.getKey()) - e.getValue());
            System.out.println("Залишки: " + warehouse);
        } else {
            for (Map.Entry<String, Integer> e : order.entrySet()) {
                int missing = e.getValue() - warehouse.getOrDefault(e.getKey(), 0);
                if (missing > 0) System.out.println("Не вистачає " + e.getKey() + ": " + missing);
            }
        }
    }
    static void task19() {
        title(19);
        HashMap<String, Student> registry = new HashMap<>();
        for (Student s : new Student[]{new Student("ST-101", "Олег", 80), new Student("ST-102", "Анна", 72),
                new Student("ST-103", "Ірина", 48), new Student("ST-104", "Максим", 91)}) registry.put(s.getId(), s);
        System.out.println("Знайдено: " + registry.get("ST-102"));
        registry.get("ST-102").setGpa(95);
        Iterator<Map.Entry<String, Student>> it = registry.entrySet().iterator();
        while (it.hasNext()) if (it.next().getValue().getGpa() < 60) it.remove();
        System.out.println("Реєстр: " + registry);
    }
    static void task20() {
        title(20);
        HashMap<Point2D, String> cells = new HashMap<>();
        cells.put(new Point2D(0, 0), "Ліс"); cells.put(new Point2D(1, 2), "Річка");
        cells.put(new Point2D(2, 3), "Місто"); cells.put(new Point2D(4, 1), "Поле");
        System.out.println("Клітинка (2,3): " + cells.get(new Point2D(2, 3)));
    }
    static void task21() {
        title(21);
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("theme", "dark"); cfg.setParam("lang", "uk"); cfg.setParam("", "ignored");
        HashMap<String, String> copy = cfg.getAllParamsCopy(); copy.clear();
        System.out.println("Копія: " + copy + ", оригінал: " + cfg.getAllParamsCopy());
        System.out.println("Невідомий параметр: " + cfg.getParam("font", "default"));
    }
    static void task22() {
        title(22);
        StoreCatalog catalog = new StoreCatalog();
        System.out.println("Додано: " + catalog.addProduct(new Product("P1", "Миша", 800)));
        catalog.addProduct(new Product("P2", "Ноутбук", 25000));
        catalog.addProduct(new Product("P3", "Клавіатура", 1500));
        System.out.println("Дублікат: " + catalog.addProduct(new Product("P1", "Інша миша", 900)));
        System.out.println("Пошук: " + catalog.findBySku("P1"));
        catalog.removeExpensive(5000);
        System.out.println("Середня ціна після видалення: " + catalog.getAveragePrice());
    }
    static void task23() {
        title(23);
        HashMap<String, Shape> canvas = new HashMap<>();
        for (Shape s : new Shape[]{new Circle("C-1", 3), new Circle("C-2", 2),
                new Rectangle("R-1", 5, 4), new Rectangle("R-2", 2, 3)}) canvas.put(s.getId(), s);
        System.out.println("C-1: " + canvas.get("C-1").getArea());
        double total = 0; for (Shape s : canvas.values()) total += s.getArea();
        System.out.println("Сумарна площа: " + total);
        Iterator<Map.Entry<String, Shape>> it = canvas.entrySet().iterator();
        while (it.hasNext()) if (it.next().getValue().getArea() < 15) it.remove();
        System.out.println("Залишилися: " + canvas.keySet());
    }
    static void task24() {
        title(24);
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand()); commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());
        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            Command cmd = commands.get(name);
            if (cmd != null) cmd.execute();
        }
    }
    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) groups.put(groupName, new ArrayList<>());
        groups.get(groupName).add(studentName);
    }
    static void task25() {
        title(25);
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        String[] names = {"Анна", "Олег", "Ірина", "Максим", "Тарас", "Марія"};
        String[] codes = {"КН-11", "КН-11", "КН-12", "КН-12", "ІПЗ-11", "ІПЗ-11"};
        for (int i = 0; i < names.length; i++) addStudentToGroup(groups, codes[i], names[i]);
        for (Map.Entry<String, ArrayList<String>> e : groups.entrySet())
            System.out.println(e.getKey() + " (" + e.getValue().size() + "): " + e.getValue());
    }
    public static void registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        map.computeIfAbsent(event, k -> new HashSet<>()).add(visitor);
    }
    static void task26() {
        title(26);
        HashMap<String, HashSet<String>> visitors = new HashMap<>();
        registerVisitor(visitors, "Java Meetup", "Анна"); registerVisitor(visitors, "Java Meetup", "Олег");
        registerVisitor(visitors, "Java Meetup", "Анна"); registerVisitor(visitors, "Hackathon", "Анна");
        registerVisitor(visitors, "Hackathon", "Ірина"); registerVisitor(visitors, "Hackathon", "Ірина");
        HashSet<String> common = new HashSet<>(visitors.get("Java Meetup"));
        common.retainAll(visitors.get("Hackathon"));
        System.out.println(visitors + ", спільні гості: " + common);
    }
    static void task27() {
        title(27);
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3, 4)); vectors.put("v2", new Vector2D(5, 12));
        vectors.put("v3", new Vector2D(1, 1)); vectors.put("v4", new Vector2D(8, 6));
        vectors.put("v5", new Vector2D(0, 7));
        HashMap<String, Double> lengths = new HashMap<>();
        String longest = ""; double max = -1;
        for (Map.Entry<String, Vector2D> e : vectors.entrySet()) {
            double length = e.getValue().length(); lengths.put(e.getKey(), length);
            if (length > max) { max = length; longest = e.getKey(); }
        }
        System.out.println("Довжини: " + lengths + ", найдовший: " + longest + " (" + max + ")");
    }
    static void task28() {
        title(28);
        ArrayList<Transaction> tx = new ArrayList<>(Arrays.asList(
            new Transaction("Анна", 1000), new Transaction("Олег", 500), new Transaction("Ірина", 800),
            new Transaction("Анна", -200), new Transaction("Олег", 300), new Transaction("Ірина", -100),
            new Transaction("Анна", 600), new Transaction("Олег", -50)));
        HashMap<String, Double> balances = new HashMap<>();
        HashMap<String, Integer> counts = new HashMap<>();
        for (Transaction t : tx) {
            balances.put(t.getClient(), balances.getOrDefault(t.getClient(), 0.0) + t.getAmount());
            counts.put(t.getClient(), counts.getOrDefault(t.getClient(), 0) + 1);
        }
        String top = ""; double max = -Double.MAX_VALUE;
        for (Map.Entry<String, Double> e : balances.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue() + ", операцій: " + counts.get(e.getKey()));
            if (e.getValue() > max) { max = e.getValue(); top = e.getKey(); }
        }
        System.out.println("Найбільший баланс: " + top);
    }
    public static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe) {
        for (Map.Entry<String, Integer> e : recipe.entrySet())
            if (inv.getOrDefault(e.getKey(), 0) < e.getValue()) return false;
        for (Map.Entry<String, Integer> e : recipe.entrySet())
            inv.put(e.getKey(), inv.get(e.getKey()) - e.getValue());
        Iterator<Map.Entry<String, Integer>> it = inv.entrySet().iterator();
        while (it.hasNext()) if (it.next().getValue() == 0) it.remove();
        return true;
    }
    static void task29() {
        title(29);
        HashMap<String, Integer> inventory = new HashMap<>(), recipe = new HashMap<>();
        inventory.put("Wood", 5); inventory.put("Iron", 3); inventory.put("Coal", 2);
        recipe.put("Iron", 2); recipe.put("Wood", 1);
        System.out.println("Перший меч: " + craftItem(inventory, recipe));
        System.out.println("Другий меч: " + craftItem(inventory, recipe));
        System.out.println("Інвентар: " + inventory);
    }
    public static void runFinalSummary() {
        title(30);
        HashMap<String, Product> products = new HashMap<>();
        Product a = new Product("A", "Миша", 500), b = new Product("B", "Монітор", 6000);
        products.put(a.getSku(), a); products.put(b.getSku(), b);
        HashMap<String, Integer> frequencies = new HashMap<>();
        for (String key : new String[]{"A", "B", "A"})
            frequencies.put(key, frequencies.getOrDefault(key, 0) + 1);
        for (Map.Entry<String, Product> e : products.entrySet())
            System.out.println(e.getKey() + " -> " + e.getValue());
        Iterator<Map.Entry<String, Product>> it = products.entrySet().iterator();
        while (it.hasNext()) if (it.next().getValue().getPrice() > 5000) it.remove();
        ConfigManager cfg = new ConfigManager(); cfg.setParam("mode", "demo");
        HashMap<String, String> safeCopy = cfg.getAllParamsCopy(); safeCopy.clear();
        HashMap<String, Command> commands = new HashMap<>(); commands.put("/help", new HelpCommand());
        commands.get("/help").execute();
        System.out.println("Товари: " + products + ", частоти: " + frequencies);
        System.out.println("Захисна копія: " + safeCopy + ", оригінал: " + cfg.getAllParamsCopy());
    }
}
