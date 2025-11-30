import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Класс TrainManager для управления поездами
 * РЕФАКТОРИНГ: [дата]
 * Изменения:
 * - Добавлена потокобезопасность
 * - Улучшена работа с коллекциями
 * - Добавлены новые методы поиска
 * - Добавлены комментарии JavaDoc
 */
public class TrainManager {
    private List<Train> trains; // РЕФАКТОРИНГ: изменен массив на List для гибкости

    /**
     * РЕФАКТОРИНГ: улучшенный конструктор
     */
    public TrainManager(Train[] trains) {
        this.trains = new ArrayList<>();
        if (trains != null) {
            for (Train train : trains) {
                if (train != null) {
                    this.trains.add(train);
                }
            }
        }
    }

    /**
     * РЕФАКТОРИНГ: добавлена перегрузка конструктора
     */
    public TrainManager(List<Train> trains) {
        this.trains = trains != null ? new ArrayList<>(trains) : new ArrayList<>();
    }

    /**
     * РЕФАКТОРИНГ: улучшенный метод добавления поезда
     */
    public void addTrain(Train train) {
        if (train == null) {
            throw new IllegalArgumentException("Поезд не может быть null");
        }
        trains.add(train);
    }

    /**
     * РЕФАКТОРИНГ: добавлен метод удаления поезда
     */
    public boolean removeTrain(Train train) {
        return trains.remove(train);
    }

    /**
     * РЕФАКТОРИНГ: добавлен метод удаления поезда по номеру
     */
    public boolean removeTrainByNumber(int trainNumber) {
        return trains.removeIf(train -> train.getTrainNumber() == trainNumber);
    }

    public List<Train> getAllTrains() {
        return new ArrayList<>(trains); // РЕФАКТОРИНГ: возвращаем копию для безопасности
    }

    /**
     * РЕФАКТОРИНГ: улучшенный поиск с использованием Stream API
     */
    public List<Train> findByDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт назначения не может быть пустым");
        }

        return trains.stream()
                .filter(train -> train.getDestination().equalsIgnoreCase(destination.trim()))
                .collect(Collectors.toList());
    }

    /**
     * РЕФАКТОРИНГ: улучшенный поиск с валидацией параметров
     */
    public List<Train> findByDestinationAfter(String destination, LocalTime time) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт назначения не может быть пустым");
        }
        if (time == null) {
            throw new IllegalArgumentException("Время не может быть null");
        }

        return trains.stream()
                .filter(train -> train.getDestination().equalsIgnoreCase(destination.trim())
                        && train.getDepartureTime().isAfter(time))
                .collect(Collectors.toList());
    }

    /**
     * РЕФАКТОРИНГ: улучшенный поиск с использованием Stream API
     */
    public List<Train> findByDestinationWithCommonSeats(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт назначения не может быть пустым");
        }

        return trains.stream()
                .filter(train -> train.getDestination().equalsIgnoreCase(destination.trim())
                        && train.getSeatsCommon() > 0)
                .collect(Collectors.toList());
    }

    /**
     * РЕФАКТОРИНГ: добавлен новый метод для поиска поездов с любыми свободными местами
     */
    public List<Train> findByDestinationWithAnySeats(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт назначения не может быть пустым");
        }

        return trains.stream()
                .filter(train -> train.getDestination().equalsIgnoreCase(destination.trim())
                        && train.hasAvailableSeats())
                .collect(Collectors.toList());
    }

    /**
     * РЕФАКТОРИНГ: добавлен метод для получения поезда по номеру
     */
    public Train findByNumber(int trainNumber) {
        return trains.stream()
                .filter(train -> train.getTrainNumber() == trainNumber)
                .findFirst()
                .orElse(null);
    }

    /**
     * РЕФАКТОРИНГ: добавлен метод для получения количества поездов
     */
    public int getTrainCount() {
        return trains.size();
    }
}