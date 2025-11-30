import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Класс-репозиторий для управления коллекцией поездов
 * РЕФАКТОРИНГ: [дата]
 * Добавлен в рамках лабораторной работы 4
 */
public class TrainRepository {
    private List<Train> trains = new ArrayList<>();

    /**
     * Метод добавления поезда в репозиторий
     */
    public void addTrain(Train train) {
        if (train == null) {
            throw new IllegalArgumentException("Поезд не может быть null");
        }
        // РЕФАКТОРИНГ: проверка на дубликаты по номеру
        if (trains.stream().anyMatch(t -> t.getTrainNumber() == train.getTrainNumber())) {
            throw new IllegalArgumentException("Поезд с номером " + train.getTrainNumber() + " уже существует");
        }
        trains.add(train);
    }

    /**
     * Метод удаления поезда
     */
    public boolean removeTrain(Train train) {
        return trains.remove(train);
    }

    /**
     * Метод удаления поезда по номеру
     */
    public boolean removeTrainByNumber(int trainNumber) {
        return trains.removeIf(train -> train.getTrainNumber() == trainNumber);
    }

    /**
     * Метод изменения поезда
     */
    public void updateTrain(int trainNumber, Train updatedTrain) {
        for (int i = 0; i < trains.size(); i++) {
            if (trains.get(i).getTrainNumber() == trainNumber) {
                trains.set(i, updatedTrain);
                return;
            }
        }
        throw new IllegalArgumentException("Поезд с номером " + trainNumber + " не найден");
    }

    /**
     * Получение всех поездов
     */
    public List<Train> getAllTrains() {
        return new ArrayList<>(trains);
    }

    /**
     * Поиск поездов по пункту назначения
     */
    public List<Train> findTrainsByDestination(String destination) {
        return trains.stream()
                .filter(train -> train.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }

    /**
     * Поиск поезда по номеру
     */
    public Train findTrainByNumber(int trainNumber) {
        return trains.stream()
                .filter(train -> train.getTrainNumber() == trainNumber)
                .findFirst()
                .orElse(null);
    }

    /**
     * Получение поездов со свободными местами
     */
    public List<Train> findTrainsWithAvailableSeats() {
        return trains.stream()
                .filter(Train::hasAvailableSeats)
                .collect(Collectors.toList());
    }

    /**
     * Получение количества поездов в репозитории
     */
    public int getTrainCount() {
        return trains.size();
    }

    /**
     * Очистка репозитория
     */
    public void clear() {
        trains.clear();
    }
}