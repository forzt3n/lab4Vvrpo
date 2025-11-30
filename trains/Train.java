import java.time.LocalTime;

/**
 * Класс Train представляет поезд
 * РЕФАКТОРИНГ: [дата]
 * Изменения:
 * - Добавлены проверки входных параметров
 * - Улучшена валидация времени
 * - Добавлены комментарии JavaDoc
 * - Улучшена инкапсуляция
 */
public class Train {
    private String destination;
    private int trainNumber;
    private LocalTime departureTime;
    private int seatsCommon;
    private int seatsCoupe;
    private int seatsPlatzkart;
    private int seatsLux;

    /**
     * Конструктор поезда
     * РЕФАКТОРИНГ: добавлены проверки параметров
     */
    public Train(String destination, int trainNumber, String departureTime,
                 int seatsCommon, int seatsCoupe, int seatsPlatzkart, int seatsLux) {
        // РЕФАКТОРИНГ: проверка параметров
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт назначения не может быть пустым");
        }
        if (trainNumber <= 0) {
            throw new IllegalArgumentException("Номер поезда должен быть положительным");
        }
        if (seatsCommon < 0 || seatsCoupe < 0 || seatsPlatzkart < 0 || seatsLux < 0) {
            throw new IllegalArgumentException("Количество мест не может быть отрицательным");
        }

        this.destination = destination.trim();
        this.trainNumber = trainNumber;
        this.departureTime = parseTime(departureTime); // РЕФАКТОРИНГ: вынесена валидация времени
        this.seatsCommon = seatsCommon;
        this.seatsCoupe = seatsCoupe;
        this.seatsPlatzkart = seatsPlatzkart;
        this.seatsLux = seatsLux;
    }

    /**
     * РЕФАКТОРИНГ: улучшенный конструктор по умолчанию
     */
    public Train() {
        this.destination = "Не указано";
        this.trainNumber = 0;
        this.departureTime = LocalTime.MIDNIGHT;
        this.seatsCommon = 0;
        this.seatsCoupe = 0;
        this.seatsPlatzkart = 0;
        this.seatsLux = 0;
    }

    /**
     * РЕФАКТОРИНГ: метод для парсинга и валидации времени
     */
    private LocalTime parseTime(String timeStr) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            throw new IllegalArgumentException("Время отправления не может быть пустым");
        }
        try {
            return LocalTime.parse(timeStr);
        } catch (Exception e) {
            throw new IllegalArgumentException("Неверный формат времени. Используйте HH:mm");
        }
    }

    // Геттеры остаются без изменений
    public String getDestination() { return destination; }
    public int getTrainNumber() { return trainNumber; }
    public LocalTime getDepartureTime() { return departureTime; }
    public int getSeatsCommon() { return seatsCommon; }
    public int getSeatsCoupe() { return seatsCoupe; }
    public int getSeatsPlatzkart() { return seatsPlatzkart; }
    public int getSeatsLux() { return seatsLux; }

    /**
     * РЕФАКТОРИНГ: сеттеры с проверкой
     */
    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Пункт назначения не может быть пустым");
        }
        this.destination = destination.trim();
    }

    public void setTrainNumber(int trainNumber) {
        if (trainNumber <= 0) {
            throw new IllegalArgumentException("Номер поезда должен быть положительным");
        }
        this.trainNumber = trainNumber;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = parseTime(departureTime);
    }

    public void setSeatsCommon(int seatsCommon) {
        if (seatsCommon < 0) throw new IllegalArgumentException("Количество мест не может быть отрицательным");
        this.seatsCommon = seatsCommon;
    }

    public void setSeatsCoupe(int seatsCoupe) {
        if (seatsCoupe < 0) throw new IllegalArgumentException("Количество мест не может быть отрицательным");
        this.seatsCoupe = seatsCoupe;
    }

    public void setSeatsPlatzkart(int seatsPlatzkart) {
        if (seatsPlatzkart < 0) throw new IllegalArgumentException("Количество мест не может быть отрицательным");
        this.seatsPlatzkart = seatsPlatzkart;
    }

    public void setSeatsLux(int seatsLux) {
        if (seatsLux < 0) throw new IllegalArgumentException("Количество мест не может быть отрицательным");
        this.seatsLux = seatsLux;
    }

    /**
     * РЕФАКТОРИНГ: улучшенный toString с форматированием
     */
    @Override
    public String toString() {
        return String.format(
                "Поезд №%d | Направление: %s | Отправление: %s\n" +
                        "Места: общие: %d, купе: %d, плацкарт: %d, люкс: %d",
                trainNumber, destination, departureTime,
                seatsCommon, seatsCoupe, seatsPlatzkart, seatsLux
        );
    }

    /**
     * РЕФАКТОРИНГ: добавлен метод для проверки наличия свободных мест
     */
    public boolean hasAvailableSeats() {
        return seatsCommon > 0 || seatsCoupe > 0 || seatsPlatzkart > 0 || seatsLux > 0;
    }

    /**
     * РЕФАКТОРИНГ: добавлен метод для получения общего количества мест
     */
    public int getTotalSeats() {
        return seatsCommon + seatsCoupe + seatsPlatzkart + seatsLux;
    }
}