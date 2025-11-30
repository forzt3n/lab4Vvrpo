import java.time.LocalTime;
import java.util.List;

/**
 * Основной класс для демонстрации работы с поездами
 * РЕФАКТОРИНГ: [дата]
 * Изменения:
 * - Добавлена обработка исключений
 * - Улучшено форматирование вывода
 * - Добавлены комментарии
 */
public class Main1 {
    public static void main(String[] args) {
        try {
            // РЕФАКТОРИНГ: улучшенная инициализация массива
            Train[] trains = {
                    new Train("Москва", 101, "09:30", 10, 20, 30, 5),
                    new Train("Киев",   102, "12:00", 0, 10, 15, 2),
                    new Train("Москва", 103, "15:45", 5, 10, 0, 0),
                    new Train("Минск",  104, "18:10", 0, 5, 5, 1),
                    new Train("Москва", 105, "20:00", 0, 0, 10, 1)
            };

            TrainManager manager = new TrainManager(trains);
            displayTrainStatistics(manager);

            String destination = "Москва";
            LocalTime time = LocalTime.parse("12:00");

            // РЕФАКТОРИНГ: вынесены методы для лучшей читаемости
            displayTrainsToDestination(manager, destination);
            displayTrainsAfterTime(manager, destination, time);
            displayTrainsWithCommonSeats(manager, destination);
            displayTrainsWithAnySeats(manager, destination); // РЕФАКТОРИНГ: новый функционал

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * РЕФАКТОРИНГ: добавлен метод для отображения статистики
     */
    private static void displayTrainStatistics(TrainManager manager) {
        System.out.println("=== СТАТИСТИКА ПОЕЗДОВ ===");
        System.out.println("Общее количество поездов: " + manager.getTrainCount());
        System.out.println("========================\n");
    }

    /**
     * РЕФАКТОРИНГ: вынесен метод для отображения поездов до пункта назначения
     */
    private static void displayTrainsToDestination(TrainManager manager, String destination) {
        System.out.println("a) Поезда до " + destination + ":");
        List<Train> trains = manager.findByDestination(destination);
        if (trains.isEmpty()) {
            System.out.println("  Поездов не найдено");
        } else {
            trains.forEach(train -> {
                System.out.println(train);
                System.out.println("----");
            });
        }
        System.out.println();
    }

    /**
     * РЕФАКТОРИНГ: вынесен метод для отображения поездов после указанного времени
     */
    private static void displayTrainsAfterTime(TrainManager manager, String destination, LocalTime time) {
        System.out.println("b) Поезда до " + destination + " после " + time + ":");
        List<Train> trains = manager.findByDestinationAfter(destination, time);
        if (trains.isEmpty()) {
            System.out.println("  Поездов не найдено");
        } else {
            trains.forEach(train -> {
                System.out.println(train);
                System.out.println("----");
            });
        }
        System.out.println();
    }

    /**
     * РЕФАКТОРИНГ: вынесен метод для отображения поездов с общими местами
     */
    private static void displayTrainsWithCommonSeats(TrainManager manager, String destination) {
        System.out.println("c) Поезда до " + destination + " с общими местами:");
        List<Train> trains = manager.findByDestinationWithCommonSeats(destination);
        if (trains.isEmpty()) {
            System.out.println("  Поездов не найдено");
        } else {
            trains.forEach(train -> {
                System.out.println(train);
                System.out.println("----");
            });
        }
        System.out.println();
    }

    /**
     * РЕФАКТОРИНГ: добавлен новый метод для отображения поездов с любыми свободными местами
     */
    private static void displayTrainsWithAnySeats(TrainManager manager, String destination) {
        System.out.println("d) Поезда до " + destination + " с любыми свободными местами:");
        List<Train> trains = manager.findByDestinationWithAnySeats(destination);
        if (trains.isEmpty()) {
            System.out.println("  Поездов не найдено");
        } else {
            trains.forEach(train -> {
                System.out.println(train);
                System.out.println("----");
            });
        }
        System.out.println();
    }
}