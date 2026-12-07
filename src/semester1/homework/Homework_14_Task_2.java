package semester1.homework;

import java.util.*;

public class Homework_14_Task_2 {
    // Завдання 2. Рейтингова таблиця гравців
    public static void main(String[] args) {
        LeaderboardRegistry registry = new LeaderboardRegistry();
        System.out.println("1. Реєстрація гравців та оновлення балів");
        registry.registerOrUpdatePlayer("CyberWolf", 1450);
        registry.registerOrUpdatePlayer("NovaStar", 2100);
        registry.registerOrUpdatePlayer("ByteNinja", 1820);
        registry.registerOrUpdatePlayer("PixelQueen", 2480);
        registry.registerOrUpdatePlayer("ShadowFox", 1290);
        registry.registerOrUpdatePlayer("IronByte", 1960);
        registry.registerOrUpdatePlayer("ByteNinja", 2220);
        System.out.println("ByteNinja: 1820 -> 2220");
        System.out.println("Старий бал залишився: " + registry.getPlayersInScoreRange(1820, 1820).containsKey(1820));

        System.out.println("\n2. Пошук балів за нікнеймом");
        System.out.println("NovaStar: " + registry.getScore("NovaStar"));
        System.out.println("GhostPlayer: " + registry.getScore("GhostPlayer"));

        System.out.println("\n3. Рейтинг гравців");
        registry.printTopPlayers(6);
        registry.printFirstAndLast();
        System.out.println("Топ-3:");
        registry.printTopPlayers(3);
        System.out.println("Діапазон 2300–1800: " + registry.getPlayersInScoreRange(2300, 1800));

        System.out.println("\n4. Перевірка null та захисної копії");
        registry.testNullKey();
        Map<String, Integer> snapshot = registry.getScoresSnapshot();
        snapshot.put("HACKER", 99999);
        System.out.println("HACKER в оригіналі: " + registry.getScore("HACKER"));
        System.out.println("Кількість гравців в оригіналі: " + registry.getScoresSnapshot().size());
    }
}

// Реєстр гравців на основі двох мап
class LeaderboardRegistry {
    private final Map<String, Integer> playerScores = new HashMap<>();
    private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());

    public void registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.isBlank()) {
            throw new IllegalArgumentException("Некоректний нікнейм");
        }
        // TreeMap зберігає лише одного гравця на кожен унікальний бал.
        String existing = rankedPlayers.get(newScore);
        if (existing != null && !existing.equals(nickname)) {
            throw new IllegalArgumentException("Такий бал уже зайнятий");
        }
        if (playerScores.containsKey(nickname)) {
            rankedPlayers.remove(playerScores.get(nickname));
        }
        playerScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
    }

    public int getScore(String nickname) {
        return playerScores.getOrDefault(nickname, -1);
    }

    public void printTopPlayers(int limit) {
        int position = 1;
        for (Map.Entry<Integer, String> entry : rankedPlayers.entrySet()) {
            if (position > limit) break;
            System.out.println("#" + position + " | " + entry.getValue() + " — " + entry.getKey() + " балів");
            position++;
        }
    }

    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        return new LinkedHashMap<>(rankedPlayers.subMap(maxScore, true, minScore, true));
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playerScores);
    }

    public void printFirstAndLast() {
        System.out.println("Лідер: " + rankedPlayers.firstEntry());
        System.out.println("Останнє місце: " + rankedPlayers.lastEntry());
    }

    public void testNullKey() {
        try {
            rankedPlayers.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("TreeMap не підтримує null-ключі.");
        }
    }
}
