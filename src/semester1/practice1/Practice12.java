package semester1.practice1;

import java.util.*;
import java.util.function.*;


// Практична робота №12: множини Set, ітератори та повторення ООП.
public class Practice12 {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        task11();
        task12();
        task13();
        task14();
        task15();
        task16();
        task17();
        task18();
        task19();
        task20();
        task21();
        task22();
        task23();
        task24();
        task25();
        task26();
        task27();
        task28();
        task29();
        task30();
        task31();
        task32();
        task33();
        task34();
        task35();
        task36();
        task37();
        task38();
        task39();
        System.out.println("\nУсі 40 завдань завершено.");
    }

    static void title(int n) {
        System.out.println("\n========== Завдання " + n + " ==========");
    }

    // Завдання 1
    static void task1() {
        title(1);
        Set<String> langs = new HashSet<>();
        for (String lang : List.of("Java", "Python", "C++", "Java", "Kotlin",
                "Python")) System.out.println("Додано " + lang + ": " + langs.add(lang));
        System.out.println("Розмір: " + langs.size() + ", Java: " + langs.contains("Java") + ", Rust: " + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println("Після видалення C++: " + langs);
    }

    // Завдання 2
    static void task2() {
        title(2);
        String[] cities = {"Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці"};
        Set<String> hash = new HashSet<>(Arrays.asList(cities));
        Set<String> linked = new LinkedHashSet<>(Arrays.asList(cities));
        Set<String> tree = new TreeSet<>(Arrays.asList(cities));
        System.out.println("HashSet (порядок не гарантований): " + hash);
        System.out.println("LinkedHashSet (порядок додавання): " + linked);
        System.out.println("TreeSet (сортування): " + tree);
    }

    static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    // Завдання 3
    static void task3() {
        title(3);
        List<String> rawLogs = List.of("192.168.1.10", "10.0.0.2", "192.168.1.10", "172.16.0.1", "10.0.0.3",
                "10.0.0.2", "192.168.1.10", "8.8.8.8", "1.1.1.1", "8.8.8.8", "10.0.0.4", "1.1.1.1");
        List<String> unique = deduplicatePreserveOrder(rawLogs);
        System.out.println("До: " + rawLogs.size() + ", після: " + unique.size() + ", вилучено: " + (rawLogs.size() - unique.size()));
        System.out.println(unique);
    }

    static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (String id : ids) {
            if (!seen.add(id)) {
                return id;
            }
        }
        return null;
    }

    // Завдання 4
    static void task4() {
        title(4);
        System.out.println("З повторенням: " + findFirstDuplicate(List.of("A11", "B12", "C13", "B12", "A11")));
        System.out.println("Без повторень: " + findFirstDuplicate(List.of("A11", "B12", "C13")));
    }

    // Завдання 5
    static void task5() {
        title(5);
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String normalized = text.toLowerCase(Locale.ROOT).replaceAll("[^\\p{L}\\p{N}\\s]", "").trim();
        String[] words = normalized.split("\\s+");
        TreeSet<String> unique = new TreeSet<>(Arrays.asList(words));
        System.out.printf(Locale.US,
                "Слів: %d, унікальних: %d, перше: %s, останнє: %s, різноманіття: %.2f%%%n", words.length,
                unique.size(), unique.first(), unique.last(), 100.0 * unique.size() / words.length);
    }

    static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (code == null || code.isBlank()) {
            return false;
        }
        return activeCodes.add(code.trim().toUpperCase(Locale.ROOT));
    }

    // Завдання 6
    static void task6() {
        title(6);
        Set<String> hash = new HashSet<>();
        Set<String> linked = new LinkedHashSet<>();
        hash.add(null);
        hash.add(null);
        linked.add(null);
        linked.add(null);
        System.out.println("HashSet null: " + hash + ", LinkedHashSet null: " + linked);
        try {
            new TreeSet<String>().add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet не приймає null");
        }
        Set<String> codes = new HashSet<>();
        System.out.println("SAVE10: " + registerPromoCode(codes,
                "save10") + ", повтор: " + registerPromoCode(codes,
                "SAVE10") + ", пустий: " + registerPromoCode(codes, " "));
    }

    // Завдання 7
    static void task7() {
        title(7);
        TreeSet<Double> t = new TreeSet<>(List.of(-4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5));
        System.out.println("Мінімум: " + t.first() + ", максимум: " + t.last());
        System.out.println("Нижче 20: " + t.headSet(20.0));
        System.out.println("Від 25: " + t.tailSet(25.0));
        System.out.println("[15;32): " + t.subSet(15.0, 32.0));
        System.out.println("Найближчі до 20: нижче " + t.floor(20.0) + ", вище " + t.ceiling(20.0));
    }

    // Завдання 8
    static void task8() {
        title(8);
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < 100000; i++) {
            list.add(i);
            set.add(i);
        }
        int[] queries = new int[10000];
        for (int i = 0; i < 10000; i++) {
            queries[i] = (i % 2 == 0) ? 90000 + i / 2 : 110000 + i / 2;
        }
        int countList = 0;
        int countSet = 0;
        long start = System.nanoTime();
        for (int q : queries) {
            if (list.contains(q)) {
                countList++;
            }
        }
        long listTime = System.nanoTime() - start;
        start = System.nanoTime();
        for (int q : queries) {
            if (set.contains(q)) {
                countSet++;
            }
        }
        long setTime = System.nanoTime() - start;
        System.out.printf(Locale.US,
                "ArrayList: %.3f мс; HashSet: %.3f мс; швидше у %.2f разів; знайдено %d/%d%n",
                listTime / 1000000.0, setTime / 1000000.0, (double)listTime / Math.max(1, setTime),
                countList, countSet);
    }

    static <T>Set<T> union(Set<T> a, Set<T> b) {
        Set<T> r = new HashSet<>(a);
        r.addAll(b);
        return r;
    }

    static <T>Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> r = new HashSet<>(a);
        r.retainAll(b);
        return r;
    }

    static <T>Set<T> difference(Set<T> a, Set<T> b) {
        Set<T> r = new HashSet<>(a);
        r.removeAll(b);
        return r;
    }

    static <T>Set<T> symmetricDifference(Set<T> a, Set<T> b) {
        return difference(union(a, b), intersection(a, b));
    }

    // Завдання 9
    static void task9() {
        title(9);
        Set<Integer> a = new LinkedHashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> b = new LinkedHashSet<>(List.of(4, 5, 6, 7, 8));
        System.out.println("A∪B=" + new TreeSet<>(union(a, b)) + ", A∩B=" + new TreeSet<>(intersection(a, b)));
        System.out.println("A\\B=" + new TreeSet<>(difference(a,
                b)) + ", A△B=" + new TreeSet<>(symmetricDifference(a, b)));
        System.out.println("Вихідні A=" + a + ", B=" + b);
    }

    static double jaccard(Set<String> a, Set<String> b) {
        int u = union(a, b).size();
        return u == 0 ? 1.0 : (double)intersection(a, b).size() / u;
    }

    // Завдання 10
    static void task10() {
        title(10);
        Set<String> vacancy = Set.of("Java", "SQL", "Git", "Docker");
        List<Set<String>> candidates = List.of(Set.of("Java", "SQL", "Git"), Set.of("Python", "Git",
                "Docker"), Set.of("Java", "SQL", "Git", "Docker", "Spring"));
        int i = 1;
        for (Set<String> c : candidates) System.out.printf(Locale.US, "Кандидат %d: %.1f%%, бракує %s%n",
                i++, 100 * jaccard(c, vacancy), difference(vacancy, c));
    }

    static boolean hasAccess(Set<String> user, Set<String> required) {
        return user.containsAll(required);
    }

    static Set<String> getMissingPermissions(Set<String> user, Set<String> required) {
        return difference(required, user);
    }

    // Завдання 11
    static void task11() {
        title(11);
        Set<String> user = Set.of("READ", "WRITE", "EXPORT");
        for (Set<String> required : List.of(Set.of("READ", "WRITE"), Set.of("READ", "DELETE"),
                Set.<String>of())) System.out.println("Потрібно " + required + "; доступ " + hasAccess(user,
                required) + "; бракує " + getMissingPermissions(user, required));
    }

    static class BrokenPoint2D {
        private final int x;
        private final int y;

        BrokenPoint2D(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static final class ValidPoint2D {
        private final int x;
        private final int y;

        ValidPoint2D(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean equals(Object o) {
            return o instanceof ValidPoint2D p && x == p.x && y == p.y;
        }

        public int hashCode() {
            return Objects.hash(x, y);
        }

        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    // Завдання 12
    static void task12() {
        title(12);
        Set<BrokenPoint2D> broken = new HashSet<>();
        Set<ValidPoint2D> valid = new HashSet<>();
        for (int[] xy : new int[][]{{0, 0}, {3, 4}, {0, 0}, {3, 4}}) {
            broken.add(new BrokenPoint2D(xy[0], xy[1]));
            valid.add(new ValidPoint2D(xy[0], xy[1]));
        }
        System.out.println("Без equals/hashCode: " + broken.size() + ", з ними: " + valid.size() + ", contains(3,4): " + valid.contains(new ValidPoint2D(3,
                4)));
    }

    static final class StudentRecord {
        private final String studentId;
        private String fullName;
        private double gpa;

        StudentRecord(String id, String name, double gpa) {
            studentId = id;
            fullName = name;
            this.gpa = gpa;
        }

        public boolean equals(Object o) {
            return o instanceof StudentRecord s && studentId.equals(s.studentId);
        }

        public int hashCode() {
            return studentId.hashCode();
        }

        public String toString() {
            return studentId + ": " + fullName + " (" + gpa + ")";
        }
    }

    // Завдання 13
    static void task13() {
        title(13);
        Set<StudentRecord> records = new LinkedHashSet<>();
        for (StudentRecord s : List.of(new StudentRecord("001", "Олег", 90), new StudentRecord("002",
                "Іван", 75), new StudentRecord("003", "Марія", 95), new StudentRecord("004", "Андрій", 88),
                new StudentRecord("002", "Іван Новий",
                99))) System.out.println("Додано " + s.studentId + ": " + records.add(s));
        System.out.println("Унікальних студентів: " + records.size() + " " + records);
    }

    static final class MutableTag {
        private String label;

        MutableTag(String s) {
            label = s;
        }

        void setLabel(String s) {
            label = s;
        }

        public boolean equals(Object o) {
            return o instanceof MutableTag t && Objects.equals(label, t.label);
        }

        public int hashCode() {
            return Objects.hashCode(label);
        }
    }

    // Завдання 14
    static void task14() {
        title(14);
        Set<MutableTag> tags = new HashSet<>();
        MutableTag t = new MutableTag("java");
        tags.add(t);
        System.out.println("До зміни contains: " + tags.contains(t));
        t.setLabel("kotlin");
        System.out.println("Після зміни contains: " + tags.contains(t) + ", remove: " + tags.remove(t) + ", size: " + tags.size());
        tags.clear();
        t.setLabel("java");
        tags.add(t);
        tags.remove(t);
        t.setLabel("kotlin");
        tags.add(t);
        System.out.println("Правильне оновлення (remove -> set -> add): " + tags.contains(t));
    }

    static final class ServerNode implements Comparable<ServerNode> {
        private final String hostName;
        private final int pingMs;
        private final double cpuLoad;

        ServerNode(String h, int p, double c) {
            hostName = h;
            pingMs = p;
            cpuLoad = c;
        }

        public int compareTo(ServerNode o) {
            int c = Integer.compare(pingMs, o.pingMs);
            return c != 0 ? c : hostName.compareTo(o.hostName);
        }

        public String toString() {
            return hostName + " (ping=" + pingMs + ", CPU=" + cpuLoad + ")";
        }
    }

    // Завдання 15
    static void task15() {
        title(15);
        List<ServerNode> servers = List.of(new ServerNode("nodeA", 20, 35), new ServerNode("nodeB", 12, 90),
                new ServerNode("nodeC", 20, 65), new ServerNode("nodeD", 45, 10));
        TreeSet<ServerNode> byPing = new TreeSet<>(servers);
        TreeSet<ServerNode> byCpu = new TreeSet<>(Comparator.comparingDouble((ServerNode s)->s.cpuLoad).reversed().thenComparing((s)->s.hostName));
        byCpu.addAll(servers);
        System.out.println("За ping: " + byPing + "\nЗа CPU: " + byCpu);
    }

    static final class IntVector2D {
        private final int dx;
        private final int dy;

        IntVector2D(int x, int y) {
            dx = x;
            dy = y;
        }

        int dotProduct(IntVector2D v) {
            return dx * v.dx + dy * v.dy;
        }

        double norm() {
            return Math.hypot(dx, dy);
        }

        public boolean equals(Object o) {
            return o instanceof IntVector2D v && dx == v.dx && dy == v.dy;
        }

        public int hashCode() {
            return Objects.hash(dx, dy);
        }

        public String toString() {
            return "(" + dx + "," + dy + ")";
        }
    }

    // Завдання 16
    static void task16() {
        title(16);
        Set<IntVector2D> vs = new LinkedHashSet<>(List.of(new IntVector2D(1, 0), new IntVector2D(0, 1),
                new IntVector2D(2, 2), new IntVector2D(1, -1), new IntVector2D(1, 0), new IntVector2D(0,
                0)));
        List<IntVector2D> v = new ArrayList<>(vs);
        for (int i = 0; i < v.size(); i++) {
            for (int j = i + 1; j < v.size(); j++) {
                if (v.get(i).norm() > 0 && v.get(j).norm() > 0 && v.get(i).dotProduct(v.get(j)) == 0) {
                    System.out.println(v.get(i) + " ⟂ " + v.get(j));
                }
            }
        }
    }

    static <T>void printViaIterator(Iterable<T> collection, String name) {
        System.out.println(name + ":");
        Iterator<T> it = collection.iterator();
        int i = 1;
        while (it.hasNext()) {
            System.out.println((i++) + ". " + it.next());
        }
    }

    // Завдання 17
    static void task17() {
        title(17);
        List<String> planets = List.of("Меркурій", "Венера", "Земля", "Марс", "Юпітер", "Сатурн", "Уран",
                "Нептун");
        printViaIterator(new ArrayList<>(planets), "ArrayList");
        printViaIterator(new HashSet<>(planets), "HashSet");
        printViaIterator(new LinkedHashSet<>(planets), "LinkedHashSet");
        printViaIterator(new TreeSet<>(planets), "TreeSet");
    }

    // Завдання 18
    static void task18() {
        title(18);
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        try {
            for (int n : numbers) {
                if (n % 2 != 0) {
                    numbers.remove(Integer.valueOf(n));
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Перехоплено ConcurrentModificationException при for-each");
        }
        List<Integer> safe = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        Iterator<Integer> it = safe.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 != 0) {
                it.remove();
            }
        }
        System.out.println("Після безпечного видалення: " + safe);
    }

    static final class UserSession {
        private final String token;
        private final int idleMinutes;

        UserSession(String t, int i) {
            token = t;
            idleMinutes = i;
        }

        public boolean equals(Object o) {
            return o instanceof UserSession s && token.equals(s.token);
        }

        public int hashCode() {
            return token.hashCode();
        }

        public String toString() {
            return token + ":" + idleMinutes + " хв";
        }
    }

    static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes) {
        int removed = 0;
        Iterator<UserSession> it = sessions.iterator();
        while (it.hasNext()) if (it.next().idleMinutes > maxIdleMinutes) {
            it.remove();
            removed++;
        }
        return removed;
    }

    // Завдання 19
    static void task19() {
        title(19);
        Set<UserSession> sessions = new LinkedHashSet<>();
        int[] idle = {2, 15, 45, 61, 90, 120, 5};
        for (int i = 0; i < idle.length; i++) {
            sessions.add(new UserSession("token" + (i + 1), idle[i]));
        }
        System.out.println("До: " + sessions + "\nВидалено (>60 хв): " + purgeExpiredSessions(sessions,
                60) + "\nПісля: " + sessions);
    }

    // Завдання 20
    static void task20() {
        title(20);
        List<String> stations = new ArrayList<>(List.of("Вокзальна", "Університет", "Театральна", "Хрещатик",
                "Арсенальна"));
        ListIterator<String> it = stations.listIterator();
        System.out.println("Вперед:");
        while (it.hasNext()) {
            String name = it.next();
            System.out.println(it.previousIndex() + " " + name);
        }
        System.out.println("Назад:");
        while (it.hasPrevious()) {
            String name = it.previous();
            System.out.println(it.nextIndex() + " " + name);
        }
    }

    // Завдання 21
    static void task21() {
        title(21);
        List<String> commands = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        ListIterator<String> it = commands.listIterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.equals("LOAD")) {
                it.add("VALIDATE");
            }
            if (s.equals("ERROR_TEMP")) {
                it.set("RETRY");
            }
        }
        System.out.println(commands);
    }

    static int cleanWithIterator(List<Double> data) {
        int n = 0;
        Iterator<Double> it = data.iterator();
        while (it.hasNext()) {
            Double v = it.next();
            if (v == null || Double.isNaN(v) || v < 0 || v > 100) {
                it.remove();
                n++;
            }
        }
        return n;
    }

    static boolean cleanWithRemoveIf(List<Double> data) {
        return data.removeIf((v)->v == null || Double.isNaN(v) || v < 0 || v > 100);
    }

    // Завдання 22
    static void task22() {
        title(22);
        List<Double> base = new ArrayList<>(Arrays.asList(12.0, Double.NaN, 99.0, -2.0, 40.0, 120.0, 0.0,
                55.0, null, 75.0, 100.0, -8.0));
        List<Double> a = new ArrayList<>(base);
        List<Double> b = new ArrayList<>(base);
        int removed = cleanWithIterator(a);
        cleanWithRemoveIf(b);
        double avg = a.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        System.out.println("Iterator: " + a + ", вилучено=" + removed + "\nremoveIf: " + b + ", однакові=" + a.equals(b) + ", середнє=" + avg);
    }

    static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        Iterator<String> it = list.iterator();
        int n = 0;
        while (it.hasNext()) if (!seen.add(it.next())) {
            it.remove();
            n++;
        }
        return n;
    }

    // Завдання 23
    static void task23() {
        title(23);
        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list",
                "set"));
        System.out.println("До: " + tags);
        System.out.println("Видалено: " + removeDuplicatesInPlace(tags) + ", після: " + tags);
    }

    static List<Integer> mergeUniqueSorted(List<Integer> a, List<Integer> b) {
        Iterator<Integer> ia = a.iterator();
        Iterator<Integer> ib = b.iterator();
        Integer x = ia.hasNext() ? ia.next() : null;
        Integer y = ib.hasNext() ? ib.next() : null;
        List<Integer> result = new ArrayList<>();
        while (x != null || y != null) {
            int value;
            if (y == null || (x != null && x <= y)) {
                value = x;
                x = ia.hasNext() ? ia.next() : null;
            } else {
                value = y;
                y = ib.hasNext() ? ib.next() : null;
            }
            if (result.isEmpty() || result.get(result.size() - 1) != value) {
                result.add(value);
            }
        }
        return result;
    }

    // Завдання 24
    static void task24() {
        title(24);
        System.out.println(mergeUniqueSorted(List.of(1, 4, 7, 12, 20), List.of(2, 4, 9, 12, 15, 25)));
    }

    static final class ArithmeticProgression implements Iterable<Double> {
        private final double first;
        private final double step;
        private final int count;

        ArithmeticProgression(double a, double d, int n) {
            if (n < 0) {
                throw new IllegalArgumentException();
            }
            first = a;
            step = d;
            count = n;
        }

        public Iterator<Double> iterator() {
            return new Iterator<>(){
                int k = 0;

                public boolean hasNext() {
                    return k < count;
                }

                public Double next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    return first + (k++) * step;
                }
            };
        }

        double formula() {
            return count * (2 * first + (count - 1) * step) / 2.0;
        }
    }

    // Завдання 25
    static void task25() {
        title(25);
        ArithmeticProgression progression = new ArithmeticProgression(2, 3, 10);
        double sum = 0;
        for (double x : progression) {
            System.out.print(x + " ");
            sum += x;
        }
        System.out.println("\nСума циклом=" + sum + ", за формулою=" + progression.formula());
    }

    static final class Song {
        private final String title;
        private final String artist;
        private final int durationSec;

        Song(String t, String a, int d) {
            title = t;
            artist = a;
            durationSec = d;
        }

        public boolean equals(Object o) {
            return o instanceof Song s && title.equals(s.title) && artist.equals(s.artist);
        }

        public int hashCode() {
            return Objects.hash(title, artist);
        }

        public String toString() {
            return artist + " — " + title + " (" + durationSec + " с)";
        }
    }

    static final class Playlist implements Iterable<Song> {
        private final Set<Song> tracks = new LinkedHashSet<>();

        void add(Song s) {
            tracks.add(s);
        }

        Set<Song> getTracksCopy() {
            return new LinkedHashSet<>(tracks);
        }

        public Iterator<Song> iterator() {
            return getTracksCopy().iterator();
        }
    }

    // Завдання 26
    static void task26() {
        title(26);
        Playlist playlist = new Playlist();
        playlist.add(new Song("Numb", "Linkin Park", 187));
        playlist.add(new Song("Limp Bizkit", "Take A Look Araound", 320));
        playlist.add(new Song("Numb", "Linkin Park", 187));
        int seconds = 0;
        for (Song song : playlist) {
            System.out.println(song);
            seconds += song.durationSec;
        }
        Set<Song> copy = playlist.getTracksCopy();
        copy.clear();
        System.out.println("Тривалість=" + seconds + " с; після очищення копії у плейлисті є треки: " + playlist.iterator().hasNext());
    }

    interface Scalable {

        void scale(double factor);
    }

    static abstract class AbstractShape {
        protected final String name;

        AbstractShape(String n) {
            name = n;
        }

        abstract double area();

        public String toString() {
            return name + " площа=" + String.format(Locale.US, "%.2f", area());
        }
    }

    static final class Circle extends AbstractShape implements Scalable {
        double radius;

        Circle(double r) {
            super("Коло");
            radius = r;
        }

        double area() {
            return Math.PI * radius * radius;
        }

        public void scale(double f) {
            radius *= f;
        }
    }

    static final class Rectangle extends AbstractShape implements Scalable {
        double w;
        double h;

        Rectangle(double w, double h) {
            super("Прямокутник");
            this.w = w;
            this.h = h;
        }

        double area() {
            return w * h;
        }

        public void scale(double f) {
            w *= f;
            h *= f;
        }
    }

    static final class FixedStampSquare extends AbstractShape {
        private final double side;

        FixedStampSquare(double s) {
            super("Штамп");
            side = s;
        }

        double area() {
            return side * side;
        }
    }

    // Завдання 27
    static void task27() {
        title(27);
        List<AbstractShape> shapes = new ArrayList<>(List.of(new Circle(1), new Circle(3), new Rectangle(2,
                4), new Rectangle(5, 6), new FixedStampSquare(2), new FixedStampSquare(5)));
        Iterator<AbstractShape> it = shapes.iterator();
        while (it.hasNext()) {
            if (it.next().area() < 15) {
                it.remove();
            }
        }
        for (AbstractShape s : shapes) {
            if (s instanceof Scalable sc) {
                sc.scale(1.5);
            }
            System.out.println(s);
        }
    }

    static abstract class FinancialAsset {
        private final String ticker;
        protected double investedAmount;

        FinancialAsset(String t, double amount) {
            ticker = t;
            investedAmount = amount;
        }

        abstract double annualYieldPercent();

        final double calculateAnnualProfit() {
            return investedAmount * annualYieldPercent() / 100;
        }

        public boolean equals(Object o) {
            return o instanceof FinancialAsset a && ticker.equals(a.ticker);
        }

        public int hashCode() {
            return ticker.hashCode();
        }

        public String toString() {
            return ticker + " (" + annualYieldPercent() + "%)";
        }
    }

    static final class GovernmentBond extends FinancialAsset {
        private final double rate;

        GovernmentBond(String t, double a, double r) {
            super(t, a);
            rate = r;
        }

        double annualYieldPercent() {
            return rate;
        }
    }

    static final class TechStock extends FinancialAsset {
        private final double rate;

        TechStock(String t, double a, double r) {
            super(t, a);
            rate = r;
        }

        double annualYieldPercent() {
            return rate;
        }
    }

    // Завдання 28
    static void task28() {
        title(28);
        Set<FinancialAsset> assets = new LinkedHashSet<>();
        assets.add(new GovernmentBond("UA2028", 10000, 8));
        assets.add(new TechStock("NVDA", 15000, 12));
        assets.add(new TechStock("AMD", 12000, 4));
        System.out.println("Повторний NVDA додано: " + assets.add(new TechStock("NVDA", 99999, 20)));
        Iterator<FinancialAsset> it = assets.iterator();
        while (it.hasNext()) {
            if (it.next().annualYieldPercent() < 5) {
                it.remove();
            }
        }
        double profit = 0;
        for (FinancialAsset a : assets) {
            profit += a.calculateAnnualProfit();
            System.out.println(a);
        }
        System.out.println("Річний прибуток: " + profit);
    }

    static final class PrimeNumberGenerator implements Iterable<Integer> {
        private final int maxLimit;

        PrimeNumberGenerator(int limit) {
            maxLimit = limit;
        }

        static boolean prime(int n) {
            if (n < 2) {
                return false;
            }
            for (int k = 2; k <= Math.sqrt(n); k++) {
                if (n % k == 0) {
                    return false;
                }
            }
            return true;
        }

        public Iterator<Integer> iterator() {
            return new Iterator<>(){
                int next = findNext(2);

                private int findNext(int from) {
                    for (int v = from; v <= maxLimit; v++) {
                        if (prime(v)) {
                            return v;
                        }
                    }
                    return maxLimit + 1;
                }

                public boolean hasNext() {
                    return next <= maxLimit;
                }

                public Integer next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int v = next;
                    next = findNext(v + 1);
                    return v;
                }
            };
        }
    }

    // Завдання 29
    static void task29() {
        title(29);
        Set<Integer> primes = new LinkedHashSet<>();
        for (int p : new PrimeNumberGenerator(100)) {
            primes.add(p);
        }
        System.out.println("Прості до 100: " + primes);
        for (int p : primes) if (primes.contains(84 - p)) {
            System.out.println("Гольдбах: 84=" + p + "+" + (84 - p));
            break;
        }
    }

    interface ElementFilter<T> {

        boolean accept(T element);
    }

    static final class FilteredIterator<T> implements Iterator<T> {
        private final Iterator<T> source;
        private final ElementFilter<T> filter;
        private T next;
        private boolean available;

        FilteredIterator(Iterator<T> source, ElementFilter<T> filter) {
            this.source = source;
            this.filter = filter;
            advance();
        }

        private void advance() {
            available = false;
            next = null;
            while (source.hasNext()) {
                T candidate = source.next();
                if (filter.accept(candidate)) {
                    next = candidate;
                    available = true;
                    break;
                }
            }
        }

        public boolean hasNext() {
            return available;
        }

        public T next() {
            if (!available) {
                throw new NoSuchElementException();
            }
            T value = next;
            advance();
            return value;
        }
    }

    // Завдання 30
    static void task30() {
        title(30);
        List<StudentRecord> students = List.of(new StudentRecord("10", "Оля", 93), new StudentRecord("11",
                "Іван", 77), new StudentRecord("12", "Аня", 96));
        FilteredIterator<StudentRecord> good = new FilteredIterator<>(students.iterator(), (s)->s.gpa >= 90);
        System.out.print("Студенти GPA >= 90: ");
        while (good.hasNext()) {
            System.out.print(good.next() + "; ");
        }
        System.out.println();
        FilteredIterator<Integer> divisible = new FilteredIterator<>(new TreeSet<>(List.of(7, 12, 14, 21, 23,
                28)).iterator(), (n)->n % 7 == 0);
        System.out.print("Кратні 7: ");
        while (divisible.hasNext()) {
            System.out.print(divisible.next() + " ");
        }
        System.out.println();
    }

    static final class Book {
        private final String isbn;
        private final String title;
        private final int year;

        Book(String isbn, String title, int year) {
            this.isbn = isbn;
            this.title = title;
            this.year = year;
        }

        public boolean equals(Object o) {
            return o instanceof Book b && isbn.equals(b.isbn);
        }

        public int hashCode() {
            return isbn.hashCode();
        }

        public String toString() {
            return title + " (" + year + ", ISBN " + isbn + ")";
        }
    }

    // Завдання 31
    static void task31() {
        title(31);
        Set<Book> books = new HashSet<>();
        books.add(new Book("1", "Java Basics", 2018));
        books.add(new Book("2", "Algorithms", 2012));
        books.add(new Book("3", "Modern Java", 2024));
        books.add(new Book("1", "Duplicate ISBN", 2025));
        books.add(new Book("4", "Collections", 2020));
        TreeSet<Book> sorted = new TreeSet<>(Comparator.comparingInt((Book b)->b.year).reversed().thenComparing((b)->b.title).thenComparing((b)->b.isbn));
        sorted.addAll(books);
        Iterator<Book> it = sorted.iterator();
        while (it.hasNext()) {
            if (it.next().year < 2015) {
                it.remove();
            }
        }
        System.out.println("Унікальних ISBN: " + books.size() + "; каталог після відбору: " + sorted);
    }

    interface Calibratable {

        void calibrate();
    }

    static abstract class AbstractSensor {
        private final String sensorId;
        private boolean active;

        AbstractSensor(String id, boolean active) {
            sensorId = id;
            this.active = active;
        }

        boolean isActive() {
            return active;
        }

        public boolean equals(Object o) {
            return o instanceof AbstractSensor s && sensorId.equals(s.sensorId);
        }

        public int hashCode() {
            return sensorId.hashCode();
        }

        public String toString() {
            return getClass().getSimpleName() + " " + sensorId;
        }
    }

    static final class TempSensor extends AbstractSensor implements Calibratable {

        TempSensor(String id, boolean a) {
            super(id, a);
        }

        public void calibrate() {
            System.out.println("Калібрування температури: " + this);
        }
    }

    static final class MotionSensor extends AbstractSensor {

        MotionSensor(String id, boolean a) {
            super(id, a);
        }
    }

    static final class SmokeSensor extends AbstractSensor implements Calibratable {

        SmokeSensor(String id, boolean a) {
            super(id, a);
        }

        public void calibrate() {
            System.out.println("Калібрування диму: " + this);
        }
    }

    static final class SmartHomeHub implements Iterable<AbstractSensor> {
        private final Set<AbstractSensor> sensors = new LinkedHashSet<>();

        void add(AbstractSensor s) {
            sensors.add(s);
        }

        public Iterator<AbstractSensor> iterator() {
            return sensors.iterator();
        }

        int removeOfflineSensors() {
            int n = 0;
            Iterator<AbstractSensor> it = sensors.iterator();
            while (it.hasNext()) if (!it.next().isActive()) {
                it.remove();
                n++;
            }
            return n;
        }

        void calibrateAllSupported() {
            for (AbstractSensor s : this) {
                if (s instanceof Calibratable c) {
                    c.calibrate();
                }
            }
        }
    }

    // Завдання 32
    static void task32() {
        title(32);
        SmartHomeHub hub = new SmartHomeHub();
        hub.add(new TempSensor("T1", true));
        hub.add(new MotionSensor("M1", false));
        hub.add(new SmokeSensor("S1", true));
        hub.add(new TempSensor("T1", true));
        System.out.println("Видалено офлайн: " + hub.removeOfflineSensors());
        hub.calibrateAllSupported();
    }

    static Set<String> mutualFriends(Set<String> a, Set<String> b) {
        return intersection(a, b);
    }

    static Set<String> suggestedFriends(String user, Set<String> myFriends, Set<String> friendsOfFriends) {
        Set<String> r = difference(friendsOfFriends, myFriends);
        r.remove(user);
        return r;
    }

    static int uniqueNetworkSize(List<Set<String>> allGroups) {
        Set<String> all = new HashSet<>();
        for (Set<String> g : allGroups) {
            all.addAll(g);
        }
        return all.size();
    }

    // Завдання 33
    static void task33() {
        title(33);
        Set<String> alex = Set.of("Maria", "Bohdan");
        Set<String> maria = Set.of("Alex", "Bohdan", "Olena");
        Set<String> bohdan = Set.of("Alex", "Maria", "Olena");
        Set<String> olena = Set.of("Maria", "Bohdan");
        Set<String> foaf = union(maria, bohdan);
        System.out.println("Спільні друзі Alex і Maria: " + mutualFriends(alex, maria));
        System.out.println("Можливо, ви знаєте (Alex): " + suggestedFriends("Alex", alex, foaf));
        System.out.println("Унікальних людей: " + uniqueNetworkSize(List.of(alex, maria, bohdan, olena)));
    }

    // Завдання 34
    static void task34() {
        title(34);
        int[][] matrix = {{0, 2, 3, 4, 5}, {1, 0, 3, 7, 8}, {8, 9, 0, 2, 3}, {3, 4, 0, 8, 2}};
        Set<Integer> all = new TreeSet<>();
        Set<Integer> first = new HashSet<>();
        Set<Integer> last = new HashSet<>();
        List<String> zeros = new ArrayList<>();
        for (int r = 0; r < matrix.length; r++) for (int c = 0; c < matrix[r].length; c++) {
            int v = matrix[r][c];
            all.add(v);
            if (r == 0) {
                first.add(v);
            }
            if (r == matrix.length - 1) {
                last.add(v);
            }
            if (v == 0) {
                zeros.add(r + "," + c);
            }
        }
        ListIterator<String> it = zeros.listIterator();
        while (it.hasNext()) {
            String[] pos = it.next().split(",");
            it.set("[row=" + pos[0] + ", col=" + pos[1] + "]");
        }
        System.out.println("Унікальні: " + all + "\nСпільні перший/останній рядок: " + intersection(first,
                last) + "\nНулі: " + zeros);
    }

    static final class EmailMessage {
        private final String id;
        private final String senderDomain;
        private final String subject;
        private final double spamScore;

        EmailMessage(String id, String domain, String subject, double spam) {
            this.id = id;
            senderDomain = domain;
            this.subject = subject;
            spamScore = spam;
        }

        public String toString() {
            return id + " " + subject;
        }
    }

    // Завдання 35
    static void task35() {
        title(35);
        Set<String> blacklist = Set.of("spam.com", "fraud.net");
        List<EmailMessage> inbox = new ArrayList<>(List.of(new EmailMessage("m1", "school.ua", "Лекція",
                0.1), new EmailMessage("m2", "spam.com", "Реклама", 0.2), new EmailMessage("m3", "mail.ua",
                "Акція", 0.9), new EmailMessage("m1", "school.ua", "Дубль", 0.1), new EmailMessage("m4",
                "work.ua", "Робота", 0.2), new EmailMessage("m5", "fraud.net", "Підозріле", 0.99)));
        Set<String> seen = new HashSet<>();
        int domains = 0;
        int score = 0;
        int duplicates = 0;
        Iterator<EmailMessage> it = inbox.iterator();
        while (it.hasNext()) {
            EmailMessage e = it.next();
            if (blacklist.contains(e.senderDomain)) {
                it.remove();
                domains++;
            } else if (e.spamScore >= 0.8) {
                it.remove();
                score++;
            } else if (!seen.add(e.id)) {
                it.remove();
                duplicates++;
            }
        }
        System.out.println("Доставлено: " + inbox.size() + ", заблоковані домени: " + domains + ", спам: " + score + ", дублікати: " + duplicates + "\nВхідні: " + inbox);
    }

    static final class Interval implements Comparable<Interval> {
        private final double start;
        private final double end;

        Interval(double a, double b) {
            if (a > b) {
                throw new IllegalArgumentException("start>end");
            }
            start = a;
            end = b;
        }

        public int compareTo(Interval i) {
            int c = Double.compare(start, i.start);
            return c != 0 ? c : Double.compare(end, i.end);
        }

        public String toString() {
            return "[" + start + "; " + end + "]";
        }
    }

    // Завдання 36
    static void task36() {
        title(36);
        TreeSet<Interval> intervals = new TreeSet<>(List.of(new Interval(1, 4), new Interval(2, 6),
                new Interval(8, 10), new Interval(9, 12), new Interval(1, 4), new Interval(15, 16),
                new Interval(16, 20)));
        List<Interval> merged = new ArrayList<>();
        Iterator<Interval> it = intervals.iterator();
        Interval first = it.next();
        double from = first.start;
        double to = first.end;
        while (it.hasNext()) {
            Interval next = it.next();
            if (next.start <= to) {
                to = Math.max(to, next.end);
            } else {
                merged.add(new Interval(from, to));
                from = next.start;
                to = next.end;
            }
        }
        merged.add(new Interval(from, to));
        double length = 0;
        for (Interval i : merged) {
            length += i.end - i.start;
        }
        System.out.println("Початкові: " + intervals + "\nОб\'єднані: " + merged + "\nДовжина: " + length);
    }

    interface InternationalFlight {

        String getDestinationCountry();
    }

    static abstract class AbstractFlight {
        private final String flightCode;
        private final int delayMinutes;

        AbstractFlight(String code, int delay) {
            flightCode = code;
            delayMinutes = delay;
        }

        public boolean equals(Object o) {
            return o instanceof AbstractFlight f && flightCode.equals(f.flightCode);
        }

        public int hashCode() {
            return flightCode.hashCode();
        }

        public String toString() {
            return flightCode + " (затримка " + delayMinutes + " хв)";
        }
    }

    static final class DomesticFlight extends AbstractFlight {

        DomesticFlight(String code, int delay) {
            super(code, delay);
        }
    }

    static final class InternationalCharterFlight extends AbstractFlight implements InternationalFlight {
        private final String country;

        InternationalCharterFlight(String code, int delay, String country) {
            super(code, delay);
            this.country = country;
        }

        public String getDestinationCountry() {
            return country;
        }
    }

    // Завдання 37
    static void task37() {
        title(37);
        Set<AbstractFlight> flights = new LinkedHashSet<>(List.of(new DomesticFlight("PS101", 20),
                new InternationalCharterFlight("CH201", 90, "Польща"),
                new InternationalCharterFlight("CH202", 200, "Німеччина"),
                new InternationalCharterFlight("CH203", 15, "Туреччина"), new DomesticFlight("PS102", 240)));
        Iterator<AbstractFlight> it = flights.iterator();
        int canceled = 0;
        while (it.hasNext()) if (it.next().delayMinutes > 180) {
            it.remove();
            canceled++;
        }
        Set<String> countries = new TreeSet<>();
        for (AbstractFlight f : flights) {
            if (f instanceof InternationalFlight international) {
                countries.add(international.getDestinationCountry());
            }
        }
        System.out.println("Скасовано: " + canceled + ", активні: " + flights + ", країни: " + countries);
    }

    static final class TradeOrder {
        private final String orderId;
        private final String pair;
        private final double price;
        private final double volume;

        TradeOrder(String id, String pair, double price, double volume) {
            orderId = id;
            this.pair = pair;
            this.price = price;
            this.volume = volume;
        }

        public boolean equals(Object o) {
            return o instanceof TradeOrder t && orderId.equals(t.orderId);
        }

        public int hashCode() {
            return orderId.hashCode();
        }

        public String toString() {
            return orderId + " " + pair;
        }
    }

    // Завдання 38
    static void task38() {
        title(38);
        Set<String> binance = Set.of("BTC/USDT", "ETH/USDT", "SOL/USDT");
        Set<String> kraken = Set.of("BTC/USDT", "ETH/USDT", "XRP/USDT");
        Set<String> common = intersection(binance, kraken);
        Set<String> exclusive = symmetricDifference(binance, kraken);
        List<TradeOrder> orders = new ArrayList<>(List.of(new TradeOrder("o1", "BTC/USDT", 65000, 0.5),
                new TradeOrder("o2", "SOL/USDT", 180, 10), new TradeOrder("o3", "ETH/USDT", 3200, -1),
                new TradeOrder("o4", "ETH/USDT", 3200, 2)));
        Iterator<TradeOrder> it = orders.iterator();
        double liquidity = 0;
        while (it.hasNext()) {
            TradeOrder o = it.next();
            if (!common.contains(o.pair) || o.volume <= 0) it.remove(); else liquidity += o.price * o.volume;
        }
        System.out.println("Спільні пари: " + common + ", ексклюзивні: " + exclusive + ", ордери: " + orders + ", ліквідність: " + liquidity);
    }

    interface Poisonable {

        boolean isPoisoned();

        void tickPoison();
    }

    interface Regenerating {

        void healTurn();
    }

    static abstract class RpgHero {
        private final String name;
        protected int hp;
        private final Set<String> activeBuffs = new HashSet<>();

        RpgHero(String name, int hp) {
            this.name = name;
            this.hp = hp;
        }

        void addBuff(String b) {
            System.out.println(name + " отримує " + b + ": " + activeBuffs.add(b));
        }

        public String toString() {
            return name + " HP=" + hp + " buffs=" + activeBuffs;
        }
    }

    static final class Warrior extends RpgHero implements Poisonable {
        private boolean poisoned;

        Warrior(String n, int hp, boolean poison) {
            super(n, hp);
            poisoned = poison;
        }

        public boolean isPoisoned() {
            return poisoned;
        }

        public void tickPoison() {
            hp -= 8;
        }
    }

    static final class Mage extends RpgHero implements Regenerating {

        Mage(String n, int hp) {
            super(n, hp);
        }

        public void healTurn() {
            hp += 5;
        }
    }

    static final class Ranger extends RpgHero implements Poisonable, Regenerating {

        Ranger(String n, int hp) {
            super(n, hp);
        }

        public boolean isPoisoned() {
            return true;
        }

        public void tickPoison() {
            hp -= 6;
        }

        public void healTurn() {
            hp += 2;
        }
    }

    // Завдання 39
    static void task39() {
        title(39);

        List<RpgHero> party = new ArrayList<>(List.of(
                new Warrior("Warrior", 20, true),
                new Mage("Mage", 35),
                new Ranger("Ranger", 9)
        ));

        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("Хід " + turn);
            Iterator<RpgHero> iterator = party.iterator();

            while (iterator.hasNext()) {
                RpgHero hero = iterator.next();
                hero.addBuff("HASTE");

                if (hero instanceof Poisonable poisonable && poisonable.isPoisoned()) {
                    poisonable.tickPoison();
                }
                if (hero instanceof Regenerating regenerating) {
                    regenerating.healTurn();
                }

                if (hero.hp <= 0) {
                    System.out.println("Вибув: " + hero);
                    iterator.remove();
                } else {
                    System.out.println(hero);
                }
            }
        }
    }

    // Завдання 40: підсумкове повторення List, Set, Iterator, Iterable та ООП.
    static void runFinalSummary() {
        List<StudentRecord> students = List.of(
                new StudentRecord("A1", "Іван", 85),
                new StudentRecord("A1", "Іван дублікат", 90),
                new StudentRecord("B2", "Олена", 95)
        );

        Set<StudentRecord> uniqueStudents = new LinkedHashSet<>(students);
        System.out.println("List -> Set: " + students.size() + " -> " + uniqueStudents.size());

        Set<Integer> firstSet = Set.of(1, 2, 3);
        Set<Integer> secondSet = Set.of(3, 4, 5);
        System.out.println("Union: " + union(firstSet, secondSet));
        System.out.println("Intersection: " + intersection(firstSet, secondSet));

        List<Integer> values = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        Iterator<Integer> iterator = values.iterator();

        while (iterator.hasNext()) {
            int value = iterator.next();
            if (value % 2 == 0) {
                iterator.remove();
            }
        }
        System.out.println("Iterator.remove: " + values);

        System.out.print("Власний Iterable: ");
        for (double value : new ArithmeticProgression(1, 2, 4)) {
            System.out.print(value + " ");
        }
        System.out.println();

        List<AbstractShape> shapes = List.of(
                new Circle(3),
                new FixedStampSquare(5)
        );

        for (AbstractShape shape : shapes) {
            if (shape instanceof Scalable scalable) {
                scalable.scale(1.5);
            }
            System.out.println("Поліморфізм: " + shape);
        }
    }
}
