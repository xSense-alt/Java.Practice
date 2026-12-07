package semester1.practice1;

import java.util.*;
import java.time.DayOfWeek;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.*;

public class Practice14 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("\nБлок 1");
        System.out.println("\nЗавдання 1"); task1();
        System.out.println("\nЗавдання 2"); task2();
        System.out.println("\nЗавдання 3"); task3();
        System.out.println("\nЗавдання 4"); task4();
        System.out.println("\nЗавдання 5"); task5();
        System.out.println("\nЗавдання 6"); task6();
        System.out.println("\nЗавдання 7"); task7();
        System.out.println("\nЗавдання 8"); task8();
        System.out.println("\nБлок 2");
        System.out.println("\nЗавдання 9"); task9();
        System.out.println("\nЗавдання 10"); task10();
        System.out.println("\nЗавдання 11"); task11();
        System.out.println("\nЗавдання 12"); task12();
        System.out.println("\nЗавдання 13"); task13();
        System.out.println("\nЗавдання 14"); task14();
        System.out.println("\nЗавдання 15"); task15();
        System.out.println("\nЗавдання 16"); task16();
        System.out.println("\nБлок 3");
        System.out.println("\nЗавдання 17"); task17();
        System.out.println("\nЗавдання 18"); task18();
        System.out.println("\nЗавдання 19"); task19();
        System.out.println("\nЗавдання 20"); task20();
        System.out.println("\nЗавдання 21"); task21();
        System.out.println("\nЗавдання 22"); task22();
        System.out.println("\nЗавдання 23"); task23();
        System.out.println("\nЗавдання 24"); task24();
        System.out.println("\nБлок 4");
        System.out.println("\nЗавдання 25"); task25();
        System.out.println("\nЗавдання 26"); task26();
        System.out.println("\nЗавдання 27"); task27();
        System.out.println("\nЗавдання 28"); task28();
        System.out.println("\nЗавдання 29"); task29();
        System.out.println("\nЗавдання 30"); task30();
        System.out.println("\nЗавдання 31"); task31();
        System.out.println("\nЗавдання 32"); task32();
        System.out.println("\nБлок 5");
        System.out.println("\nЗавдання 33"); task33();
        System.out.println("\nЗавдання 34"); task34();
        System.out.println("\nЗавдання 35"); task35();
        System.out.println("\nЗавдання 36"); task36();
        System.out.println("\nЗавдання 37"); task37();
        System.out.println("\nЗавдання 38"); task38();
        System.out.println("\nЗавдання 39"); task39();
    }

    // ==================== Блок 1: HashMap, LinkedHashMap та TreeMap (1–8) ====================


    // Завдання 1
    static void task1() {
        String[] cities = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] population = {2950,720,1010,980,1420,370};
        Map<String,Integer> a = new HashMap<>(), b = new LinkedHashMap<>(), c = new TreeMap<>();
        for (int i=0;i<cities.length;i++) { a.put(cities[i],population[i]); b.put(cities[i],population[i]); c.put(cities[i],population[i]); }
        System.out.println(a); System.out.println(b); System.out.println(c);
        // HashMap не гарантує порядок, LinkedHashMap зберігає порядок вставки, TreeMap сортує ключі.
    }

    // Завдання 2
    static void task2() {
        Map<String,Double> products = new LinkedHashMap<>();
        products.put("Монітор",6000.0); products.put("Миша",800.0); products.put("SSD",2500.0); products.put("Клавіатура",1500.0); products.put("Навушники",2000.0);
        for(String name:products.keySet()) System.out.println(name);
        double sum=0; for(double p:products.values()) sum+=p;
        Map.Entry<String,Double> max=null;
        for(Map.Entry<String,Double> e:products.entrySet()) if(max==null || e.getValue()>max.getValue()) max=e;
        System.out.println("Сума: "+sum+", найдорожчий: "+max);
        System.out.println(products instanceof Map);
        // Collection<?> collection = products; // Не компілюється.
    }

    // Завдання 3
    static void task3() {
        Map<String,String> map=new LinkedHashMap<>(16,0.75f,true);
        for(String s: List.of("home","catalog","cart","profile")) map.put(s,s);
        System.out.println(map.keySet()); map.get("home"); map.get("catalog"); System.out.println(map.keySet());
    }

    // Завдання 4
    static void task4() {
        Map<Integer,String> cache=new LinkedHashMap<Integer,String>(16,0.75f,true) {
            @Override protected boolean removeEldestEntry(Map.Entry<Integer,String> eldest) {return size()>3;}
        };
        cache.put(1,"A"); cache.put(2,"B"); cache.put(3,"C"); cache.get(1); cache.put(4,"D");
        System.out.println(cache); System.out.println("Ключ 2: "+cache.containsKey(2)+", ключ 1: "+cache.containsKey(1));
    }

    // Завдання 5
    static void task5() {
        NavigableMap<Integer,String> t=new TreeMap<>();
        t.put(1995,"Java 1.0"); t.put(2004,"Java 5 (Generics)"); t.put(2014,"Java 8 (Lambdas)"); t.put(2018,"Java 11 LTS"); t.put(2021,"Java 17 LTS"); t.put(2023,"Java 21 LTS");
        System.out.println(t.firstKey()+" "+t.lastKey()); System.out.println(t.floorKey(2015)+" "+t.ceilingKey(2015)); System.out.println(t.subMap(2004,true,2021,true));
    }

    // Завдання 6
    static void task6() {
        TreeMap<Integer,String> p=new TreeMap<>(Collections.reverseOrder());
        p.put(1800,"Player1"); p.put(2500,"Player2"); p.put(1500,"Player3"); p.put(2000,"Player4"); p.put(1200,"Player5");
        System.out.println(p); System.out.println(p.subMap(2000,true,1500,true));
        TreeMap<String,Integer> words=new TreeMap<>(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        words.put("Java",1); words.put("Computer",2); words.put("Map",3); words.put("Code",4); words.put("PC",5); System.out.println(words);
    }

    // Завдання 7
    static void task7() {
        HashMap<String,Integer> scores=new HashMap<>(); scores.put("Анна",85); scores.put("Олег",70); scores.put("Іван",98); scores.put("Максим",65);
        System.out.println(scores.getOrDefault("Анна",0)); System.out.println(scores.getOrDefault("Петро",0)); scores.putIfAbsent("Петро",60);
        Map<String,List<Integer>> grades=new HashMap<>(); grades.computeIfAbsent("Анна",k->new ArrayList<>()).add(85); grades.computeIfAbsent("Анна",k->new ArrayList<>()).add(90);
        scores.replaceAll((k,v)->Math.min(100,v+5)); System.out.println(grades); System.out.println(scores);
    }

    // Завдання 8
    static void task8() {
        NavigableMap<Double,String> tariffs=new TreeMap<>(); double[] prices={99,149,249,399,599,899}; String[] names={"Basic","Standard","Comfort","Premium","Pro","Ultra"};
        for(int i=0;i<prices.length;i++) tariffs.put(prices[i],names[i]);
        System.out.println(tariffs.headMap(300.0,false)); System.out.println(tariffs.tailMap(399.0,true));
        NavigableMap<Double,String> reverse=tariffs.descendingMap(); System.out.println(reverse); reverse.put(999.0,"Maximum"); System.out.println(tariffs);
    }

    // ==================== Блок 2: Спеціалізовані реалізації Map (9–16) ====================


    // Допоміжний код до завдання 9
    enum OrderStatus {NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED}
    static void updateStats(EnumMap<OrderStatus,Integer> stats, OrderStatus[] orders) {for(OrderStatus s:orders) stats.merge(s,1,Integer::sum);}

    // Завдання 9
    static void task9() {
        EnumMap<OrderStatus,Integer> stats=new EnumMap<>(OrderStatus.class);
        for(OrderStatus s:OrderStatus.values()) stats.put(s,0);
        OrderStatus[] orders={OrderStatus.NEW,OrderStatus.NEW,OrderStatus.PROCESSING,OrderStatus.SHIPPED,OrderStatus.DELIVERED,OrderStatus.CANCELLED,OrderStatus.NEW,OrderStatus.SHIPPED,OrderStatus.DELIVERED,OrderStatus.PROCESSING};
        updateStats(stats,orders); System.out.println(stats);
    }

    // Завдання 10
    static void task10() {
        EnumMap<DayOfWeek,ArrayList<String>> schedule=new EnumMap<>(DayOfWeek.class);
        schedule.computeIfAbsent(DayOfWeek.WEDNESDAY,d->new ArrayList<>()).add("Java");
        schedule.computeIfAbsent(DayOfWeek.MONDAY,d->new ArrayList<>()).add("Математика");
        schedule.computeIfAbsent(DayOfWeek.FRIDAY,d->new ArrayList<>()).add("Англійська"); System.out.println(schedule);
    }
    static <K> void nullCheck(Map<K,Integer> map,K key) {
        String a,b; try {map.put(null,1); a="Так";} catch(NullPointerException e){a="Ні";}
        try {map.put(key,null); b="Так";} catch(NullPointerException e){b="Ні";}
        System.out.printf("%-20s %-10s %-10s%n",map.getClass().getSimpleName(),a,b);
    }
    public static void testNullSupport() {
        System.out.printf("%-20s %-10s %-10s%n","Map","null key","null value");
        nullCheck(new HashMap<String,Integer>(),"a"); nullCheck(new TreeMap<String,Integer>(),"a"); nullCheck(new EnumMap<OrderStatus,Integer>(OrderStatus.class),OrderStatus.NEW); nullCheck(new ConcurrentHashMap<String,Integer>(),"a");
    }

    // Завдання 11
    static void task11(){testNullSupport();}

    // Завдання 12
    static void task12() {
        ConcurrentHashMap<String,Integer> wordFreq=new ConcurrentHashMap<>();
        wordFreq.putIfAbsent("kotlin",1); wordFreq.putIfAbsent("kotlin",99); System.out.println(wordFreq.get("kotlin"));
        for(String word:new String[]{"java","map","generics","java","big-o","map","java"}) wordFreq.merge(word,1,Integer::sum);
        wordFreq.compute("java",(k,v)->v==null?0:v*10); System.out.println(wordFreq);
    }

    // Завдання 13
    static void task13() {
        Properties p=new Properties(); p.setProperty("db.host","localhost"); p.setProperty("db.port","5432"); p.setProperty("app.mode","dev");
        System.out.println(p.getProperty("db.host","unknown")); System.out.println(p.getProperty("db.user","admin"));
        String a=new String("KEY"),b=new String("KEY"); Map<String,Integer> normal=new HashMap<>(), identity=new IdentityHashMap<>();
        normal.put(a,1); normal.put(b,2); identity.put(a,1); identity.put(b,2); System.out.println(normal.size()+" "+identity.size());
        Map<String,Integer> weak=new WeakHashMap<>(); weak.put(new String("temp"),1); weak.put("literal",2);
        // GC може видалити ключ без сильних посилань; літерал, на який є сильне посилання, залишиться.
        System.gc(); System.out.println(weak); // Результат залежить від GC.
    }
    static volatile long sink;
    static long putGet(Map<Integer,Integer> map,int n) {
        long start=System.nanoTime(); long sum=0; for(int i=0;i<n;i++) map.put(i,i); for(int i=0;i<n;i++) sum+=map.get(i); sink=sum; return System.nanoTime()-start;
    }
    static double ms(long ns){return ns/1_000_000.0;}

    // Завдання 14
    static void task14() {
        nullCheck(new Hashtable<String,Integer>(),"a"); nullCheck(new ConcurrentHashMap<String,Integer>(),"a");
        System.out.println("Hashtable: "+ms(putGet(new Hashtable<>(),100_000))+" ms");
        System.out.println("ConcurrentHashMap: "+ms(putGet(new ConcurrentHashMap<>(),100_000))+" ms");
        // ConcurrentHashMap дозволяє паралельні операції без глобального блокування всієї мапи.
    }

    // Завдання 15
    static void task15() throws InterruptedException {
        ConcurrentHashMap<String,Integer> hits=new ConcurrentHashMap<>(); Thread[] threads=new Thread[4];
        for(int i=0;i<threads.length;i++){threads[i]=new Thread(()->{for(int j=0;j<10_000;j++) hits.merge("/api/orders",1,Integer::sum);}); threads[i].start();}
        for(Thread t:threads)t.join(); System.out.println(hits);
    }

    // Допоміжний код до завдання 16
    static class MutableKey {
        String code; MutableKey(String code){this.code=code;} void setCode(String code){this.code=code;}
        @Override public boolean equals(Object o){return o instanceof MutableKey && Objects.equals(code,((MutableKey)o).code);}
        @Override public int hashCode(){return Objects.hashCode(code);}
    }
    record ImmutableKey(String code){}

    // Завдання 16
    static void task16(){Map<MutableKey,String> m=new HashMap<>(); MutableKey k=new MutableKey("A1"); m.put(k,"Дані"); k.setCode("B2"); System.out.println(m.get(k)); Map<ImmutableKey,String> good=new HashMap<>(); good.put(new ImmutableKey("A1"),"Дані"); System.out.println(good.get(new ImmutableKey("A1")));}

    // ==================== Блок 3: Generics та Map (17–24) ====================


    // Допоміжний код до завдання 17
    static class Repository<K,V> {
        private final Map<K,V> storage=new LinkedHashMap<>();
        public void save(K id,V entity){if(id!=null && entity!=null) storage.put(id,entity);}
        public V findById(K id){return storage.get(id);}
        public boolean deleteById(K id){return storage.remove(id)!=null;}
        public Map<K,V> findAllSnapshot(){return new LinkedHashMap<>(storage);}
    }

    // Завдання 17
    static void task17(){Repository<Integer,String> a=new Repository<>(); a.save(1,"Анна"); a.save(2,"Олег"); System.out.println(a.findById(1)); System.out.println(a.deleteById(2)); System.out.println(a.findAllSnapshot()); Repository<String,Double> b=new Repository<>(); b.save("USD",42.0); b.save("EUR",48.0); System.out.println(b.findById("USD")); System.out.println(b.findAllSnapshot()); System.out.println(b.deleteById("EUR"));}

    // Допоміжний код до завдання 18
    public static <K,V> Map<V,List<K>> invertMap(Map<K,V> source){Map<V,List<K>> result=new LinkedHashMap<>(); for(Map.Entry<K,V> e:source.entrySet()) result.computeIfAbsent(e.getValue(),k->new ArrayList<>()).add(e.getKey()); return result;}

    // Завдання 18
    static void task18(){Map<String,String> m=new LinkedHashMap<>(); m.put("Анна","ІПЗ-11"); m.put("Богдан","ІПЗ-12"); m.put("Віра","ІПЗ-11"); m.put("Денис","ІПЗ-12"); System.out.println(invertMap(m));}

    // Допоміжний код до завдання 19
    public static <K extends Comparable<K>,V> TreeMap<K,V> sortByKey(Map<K,V> input){return new TreeMap<>(input);}
    public static <K extends Comparable<K>,V> K findMaxKey(Map<K,V> map){K max=null; for(K k:map.keySet()) if(max==null||k.compareTo(max)>0)max=k; return max;}

    // Завдання 19
    static void task19(){Map<String,Integer> a=Map.of("B",2,"A",1); Map<Integer,String> b=Map.of(3,"C",1,"A"); System.out.println(sortByKey(a)+" "+findMaxKey(a)); System.out.println(sortByKey(b)+" "+findMaxKey(b));}

    // Допоміжний код до завдання 20
    public static <K,V extends Number> double sumValues(Map<K,V> map){double sum=0; for(V v:map.values())sum+=v.doubleValue(); return sum;}
    public static <K,V extends Number> K findKeyWithMaxValue(Map<K,V> map){Map.Entry<K,V> max=null; for(Map.Entry<K,V> e:map.entrySet())if(max==null||e.getValue().doubleValue()>max.getValue().doubleValue())max=e; return max==null?null:max.getKey();}

    // Завдання 20
    static void task20(){Map<String,Integer> a=Map.of("SSD",5,"PC",8); Map<Integer,Double> b=Map.of(1,500.0,2,800.0); System.out.println(sumValues(a)+" "+findKeyWithMaxValue(a)); System.out.println(sumValues(b)+" "+findKeyWithMaxValue(b));}

    // Допоміжний код до завдання 21
    static class FrequencyCounter<T>{
        private final Map<T,Integer> counts=new HashMap<>();
        public void record(T item){counts.merge(item,1,Integer::sum);}
        public int getCount(T item){return counts.getOrDefault(item,0);}
        public T getMostFrequent(){return findKeyWithMaxValue(counts);}
        public static <T extends Comparable<T>> TreeMap<T,Integer> sorted(FrequencyCounter<T> counter){return new TreeMap<>(counter.counts);}
    }

    // Завдання 21
    static void task21(){FrequencyCounter<String> a=new FrequencyCounter<>(); for(String s:List.of("java","map","java"))a.record(s); System.out.println(a.getCount("java")+" "+a.getMostFrequent()+" "+FrequencyCounter.sorted(a)); FrequencyCounter<Character> b=new FrequencyCounter<>(); for(char c:"hello world".toCharArray())b.record(c); System.out.println(b.getCount('l')+" "+b.getMostFrequent()+" "+FrequencyCounter.sorted(b));}

    // Допоміжний код до завдання 22
    public static void printNumericMap(Map<?,? extends Number> map){System.out.println(map);}
    public static <K,V> void copyEntries(Map<? extends K,? extends V> source,Map<? super K,? super V> target){target.putAll(source);}

    // Завдання 22
    static void task22(){Map<String,Integer> a=Map.of("A",1); printNumericMap(a); printNumericMap(Map.of(1,2.5)); printNumericMap(Map.of(DayOfWeek.MONDAY,10L)); Map<Object,Number> target=new HashMap<>(); copyEntries(a,target); System.out.println(target);}

    // Допоміжний код до завдання 23
    public static <K,V> Map<K,V> mergeMaps(Map<K,V> first,Map<K,V> second,BinaryOperator<V> resolver){Map<K,V> result=new LinkedHashMap<>(first); second.forEach((k,v)->result.merge(k,v,resolver)); return result;}

    // Завдання 23
    static void task23(){System.out.println(mergeMaps(Map.of("A",1),Map.of("A",2,"B",3),Integer::sum)); System.out.println(mergeMaps(Map.of("A","Java"),Map.of("A","Python"),(a,b)->a+", "+b));}

    // Допоміжний код до завдання 24
    public static <K,V> Map<K,V> filterMap(Map<K,V> source,Predicate<Map.Entry<K,V>> condition){Map<K,V> result=new LinkedHashMap<>(); for(Map.Entry<K,V> e:source.entrySet())if(condition.test(e))result.put(e.getKey(),e.getValue()); return result;}

    // Завдання 24
    static void task24(){Map<String,Double> a=Map.of("SSD",800.0,"Mouse",300.0); Map<Integer,String> b=Map.of(1,"A",2,"B",4,"C"); System.out.println(filterMap(a,e->e.getValue()>500)); System.out.println(filterMap(b,e->e.getKey()%2==0)); System.out.println("Оригінали: "+a+" "+b);}

    // ==================== Блок 4: Big-O та оптимізація алгоритмів (25–32) ====================


    // Допоміжний код до завдання 25
    static long operations;
    static int[] twoSumNaive(int[] nums,int target){operations=0; for(int i=0;i<nums.length;i++)for(int j=i+1;j<nums.length;j++){operations++; if((long)nums[i]+nums[j]==target)return new int[]{i,j};} return new int[0];}
    static int[] twoSumFast(int[] nums,int target){operations=0; Map<Integer,Integer> seen=new HashMap<>(); for(int i=0;i<nums.length;i++){operations++; long need=(long)target-nums[i]; if(need>=Integer.MIN_VALUE&&need<=Integer.MAX_VALUE&&seen.containsKey((int)need))return new int[]{seen.get((int)need),i}; seen.put(nums[i],i);} return new int[0];}

    // Завдання 25
    static void task25(){int[] a=new int[5000]; Arrays.fill(a,1); a[4998]=20; a[4999]=30; System.out.println(Arrays.toString(twoSumNaive(a,50))+"; операцій: "+operations); System.out.println(Arrays.toString(twoSumFast(a,50))+"; операцій: "+operations);}

    // Завдання 26
    static void task26(){ArrayList<Integer> list=new ArrayList<>(); HashMap<Integer,Boolean> map=new HashMap<>(); for(int i=0;i<50_000;i++){list.add(i); map.put(i,true);} int count=0; long start=System.nanoTime(); for(int i=0;i<10_000;i++)if(list.contains(45_000+i))count++; long a=System.nanoTime()-start; sink=count; count=0; start=System.nanoTime(); for(int i=0;i<10_000;i++)if(map.containsKey(45_000+i))count++; long b=System.nanoTime()-start; sink=count; System.out.printf("ArrayList: %.3f ms, HashMap: %.3f ms, прискорення: %.2f%n",ms(a),ms(b),(double)a/b); System.out.println("O(m*n) проти середнього O(m)");}

    // Завдання 27
    static void task27(){int[] a=new int[20_000],b=new int[20_000]; for(int i=0;i<a.length;i++){a[i]=i;b[i]=i+10_000;} long start=System.nanoTime(); int c=0; for(int x:a)for(int y:b)if(x==y){c++;break;} long slow=System.nanoTime()-start; start=System.nanoTime(); Set<Integer> set=new HashSet<>(); for(int y:b)set.add(y); int d=0; for(int x:a)if(set.contains(x))d++; long fast=System.nanoTime()-start; System.out.println("Збіги: "+c+" / "+d+", однакові: "+(c==d)); System.out.println("Час: "+ms(slow)+" / "+ms(fast)+" ms");}

    // Завдання 28
    static void task28(){System.out.println("HashMap: "+ms(putGet(new HashMap<>(),100_000))+" ms"); System.out.println("TreeMap: "+ms(putGet(new TreeMap<>(),100_000))+" ms"); System.out.println("HashMap: середнє O(1); TreeMap: O(log n), пошук діапазону O(log n + k), де k — кількість результатів.");}

    // Допоміжний код до завдання 29
    public static boolean areAnagrams(String a,String b){if(a.length()!=b.length())return false; HashMap<Character,Integer> counts=new HashMap<>(); for(char c:a.toCharArray())counts.merge(c,1,Integer::sum); for(char c:b.toCharArray())counts.merge(c,-1,Integer::sum); for(int n:counts.values())if(n!=0)return false; return true;}

    // Завдання 29
    static void task29(){System.out.println(areAnagrams("listen","silent")); System.out.println(areAnagrams("літо","тіло")); System.out.println(areAnagrams("java","code"));}

    // Допоміжний код до завдання 30
    static long fibNaive(int n){operations++; if(n<=1)return n; return fibNaive(n-1)+fibNaive(n-2);}
    static long fibMemo(int n,Map<Integer,Long> cache){operations++; if(n<=1)return n; if(cache.containsKey(n))return cache.get(n); long result=fibMemo(n-1,cache)+fibMemo(n-2,cache); cache.put(n,result);return result;}

    // Завдання 30
    static void task30(){operations=0; long start=System.nanoTime(); long a=fibNaive(35); System.out.println("Наївний: "+a+", викликів: "+operations+", ms: "+ms(System.nanoTime()-start)); operations=0; start=System.nanoTime(); long b=fibMemo(35,new HashMap<>()); System.out.println("Кеш: "+b+", викликів: "+operations+", ms: "+ms(System.nanoTime()-start));}

    // Допоміжний код до завдання 31
    public static Character findFirstUniqueChar(String text){LinkedHashMap<Character,Integer> counts=new LinkedHashMap<>(); for(char c:text.toCharArray())counts.merge(c,1,Integer::sum); for(Map.Entry<Character,Integer> e:counts.entrySet())if(e.getValue()==1)return e.getKey(); return null;}

    // Завдання 31
    static void task31(){System.out.println(findFirstUniqueChar("abacabad")); System.out.println(findFirstUniqueChar("swiss"));}

    // Завдання 32
    static void task32(){HashMap<Integer,String> map=new HashMap<>(); for(int i=0;i<50_000;i++)map.put(i,"VAL-"+i); int count=0; long start=System.nanoTime(); for(int i=0;i<1000;i++)if(map.containsKey(49_500+i))count++; long a=System.nanoTime()-start; sink=count; count=0; start=System.nanoTime(); for(int i=0;i<1000;i++)if(map.containsValue("VAL-"+(49_500+i)))count++; long b=System.nanoTime()-start; sink=count; System.out.println("containsKey: "+ms(a)+" ms; containsValue: "+ms(b)+" ms"); int[] arr=new int[1_000_000]; for(int i=0;i<arr.length;i++)arr[i]=i; int target=999_999,linear=0,binary=0; for(int x:arr){linear++;if(x==target)break;} int low=0,high=arr.length-1; while(low<=high){binary++;int mid=low+(high-low)/2; if(arr[mid]==target)break; if(arr[mid]<target)low=mid+1;else high=mid-1;} System.out.println("Ітерації: "+linear+" / "+binary);}

    // ==================== Блок 5: Комплексні прикладні задачі (33–40) ====================


    // Допоміжний код до завдання 33
    static final Map<String,Set<Integer>> index=new HashMap<>();
    static Set<Integer> searchWord(String word){return index.getOrDefault(word.toLowerCase(Locale.ROOT),Collections.emptySet());}

    // Завдання 33
    static void task33(){Map<Integer,String> docs=Map.of(1,"Java collections",2,"Java map",3,"Map and generics",4,"Java algorithms"); index.clear(); for(Map.Entry<Integer,String> e:docs.entrySet())for(String word:e.getValue().toLowerCase(Locale.ROOT).split("[^\\p{L}\\p{N}]+"))if(!word.isEmpty())index.computeIfAbsent(word,k->new TreeSet<>()).add(e.getKey()); System.out.println(index); System.out.println(searchWord("JAVA")); System.out.println(searchWord("map"));}

    // Допоміжний код до завдання 34
    static class SimpleLruCache<K,V> extends LinkedHashMap<K,V>{
        private final int maxCapacity; private int hits,misses;
        SimpleLruCache(int maxCapacity){super(16,0.75f,true);this.maxCapacity=maxCapacity;}
        @Override protected boolean removeEldestEntry(Map.Entry<K,V> eldest){return size()>maxCapacity;}
        public V fetch(K key){if(containsKey(key))hits++;else misses++;return get(key);}
        public double getHitRate(){return hits+misses==0?0:100.0*hits/(hits+misses);}
    }

    // Завдання 34
    static void task34(){SimpleLruCache<Integer,String> cache=new SimpleLruCache<>(3); for(int key:new int[]{1,2,1,3,4,1}){String value=cache.fetch(key); if(value==null)cache.put(key,"Value "+key); System.out.println(cache);} System.out.printf("Влучання: %d, промахи: %d, частка влучань: %.2f%%%n",cache.hits,cache.misses,cache.getHitRate());}

    // Допоміжний код до завдання 35
    enum Department{ENGINEERING,DESIGN,MARKETING}

    // Завдання 35
    static void task35(){EnumMap<Department,TreeMap<String,Double>> staff=new EnumMap<>(Department.class); staff.computeIfAbsent(Department.ENGINEERING,k->new TreeMap<>()).put("Шевченко",30000.0); staff.get(Department.ENGINEERING).put("Бондар",25000.0); staff.computeIfAbsent(Department.DESIGN,k->new TreeMap<>()).put("Коваль",22000.0); staff.computeIfAbsent(Department.MARKETING,k->new TreeMap<>()).put("Мельник",20000.0); double total=0; for(Map.Entry<Department,TreeMap<String,Double>> e:staff.entrySet()){double sum=sumValues(e.getValue());total+=sum;System.out.println(e.getKey()+": "+e.getValue()+", фонд: "+sum);} System.out.println("Бюджет: "+total);}

    // Завдання 36
    static void task36(){LinkedHashMap<String,Integer> activeSessions=new LinkedHashMap<>(); int[] minutes={45,10,35,5,60,20}; for(int i=0;i<minutes.length;i++)activeSessions.put("token"+(i+1),minutes[i]); Map<String,Integer> original=new LinkedHashMap<>(activeSessions); try{for(String k:activeSessions.keySet())if(activeSessions.get(k)>30)activeSessions.remove(k);}catch(ConcurrentModificationException e){System.out.println("Не можна видаляти під час for-each");} activeSessions.clear();activeSessions.putAll(original); Iterator<Map.Entry<String,Integer>> it=activeSessions.entrySet().iterator(); while(it.hasNext())if(it.next().getValue()>30)it.remove(); System.out.println(activeSessions);}

    // Допоміжний код до завдання 37
    static class ProductRegistry{private final HashMap<String,Double> productPrices=new HashMap<>(); private final TreeMap<Double,List<String>> priceIndex=new TreeMap<>(); void add(String sku,double price){Double old=productPrices.put(sku,price); if(old!=null){List<String> items=priceIndex.get(old);items.remove(sku);if(items.isEmpty())priceIndex.remove(old);} priceIndex.computeIfAbsent(price,k->new ArrayList<>()).add(sku);}}

    // Завдання 37
    static void task37(){ProductRegistry r=new ProductRegistry(); r.add("A1",300);r.add("A2",500);r.add("A3",800);r.add("A4",800);r.add("A5",1500);r.add("A6",2000);System.out.println(r.productPrices.get("A3"));System.out.println(r.priceIndex.subMap(500.0,true,1500.0,true));}
    public static Map<String,List<String>> groupAnagrams(List<String> words){Map<String,List<String>> result=new HashMap<>(); for(String word:words){char[] chars=word.toCharArray();Arrays.sort(chars);result.computeIfAbsent(new String(chars),k->new ArrayList<>()).add(word);}return result;}

    // Завдання 38
    static void task38(){System.out.println(groupAnagrams(List.of("eat","tea","tan","ate","nat","bat","tab")));System.out.println("Складність: O(n * k log k)");}

    // Допоміжний код до завдання 39
    enum Environment{DEV,STAGE,PROD}
    static class ConfigHub{private final EnumMap<Environment,ConcurrentHashMap<String,String>> configs=new EnumMap<>(Environment.class); ConfigHub(){for(Environment e:Environment.values())configs.put(e,new ConcurrentHashMap<>());} public void setConfig(Environment env,String key,String value){if(env!=null&&key!=null&&value!=null)configs.get(env).put(key,value);} public String getConfig(Environment env,String key,String fallback){if(env==null||key==null)return fallback;return configs.get(env).getOrDefault(key,fallback);} public Properties exportAsProperties(Environment env){Properties p=new Properties();if(env!=null)p.putAll(configs.get(env));return p;}}

    // Завдання 39
    static void task39(){ConfigHub hub=new ConfigHub();hub.setConfig(Environment.DEV,"host","localhost");hub.setConfig(Environment.STAGE,"host","stage.example");hub.setConfig(Environment.PROD,"host","prod.example");for(Environment e:Environment.values())System.out.println(e+": "+hub.exportAsProperties(e));hub.setConfig(Environment.DEV,"host","dev.example");System.out.println("DEV: "+hub.getConfig(Environment.DEV,"host","unknown"));System.out.println("PROD: "+hub.getConfig(Environment.PROD,"host","unknown"));System.out.println(hub.getConfig(Environment.PROD,"port","8080"));Properties snapshot=hub.exportAsProperties(Environment.PROD);snapshot.setProperty("host","changed");System.out.println("PROD після зміни копії: "+hub.getConfig(Environment.PROD,"host","unknown"));}
}
