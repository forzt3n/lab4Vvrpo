package plants;

/**
 * Абстрактный класс Plant представляет базовое растение
 * РЕФАКТОРИНГ: [дата]
 * Изменения:
 * - Добавлены проверки входных параметров
 * - Добавлены сеттеры с валидацией
 * - Улучшена инкапсуляция полей
 * - Добавлены комментарии JavaDoc
 * - Улучшено сообщение toString()
 */
public abstract class Plant {
    private String name;
    private double height;
    private int lifespan;

    /**
     * Конструктор растения
     * РЕФАКТОРИНГ: добавлены проверки параметров
     * @param name название растения (не может быть null или пустым)
     * @param height высота растения (должна быть положительной)
     * @param lifespan продолжительность жизни (должна быть положительной)
     * @throws IllegalArgumentException если параметры невалидны
     */
    public Plant(String name, double height, int lifespan) {
        // РЕФАКТОРИНГ: добавлены проверки входных параметров
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название растения не может быть пустым");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("Высота растения должна быть положительным числом");
        }
        if (lifespan <= 0) {
            throw new IllegalArgumentException("Продолжительность жизни должна быть положительным числом");
        }

        this.name = name;
        this.height = height;
        this.lifespan = lifespan;
    }

    public String getName() {
        return name;
    }

    /**
     * РЕФАКТОРИНГ: добавлен сеттер с проверкой
     * @param name новое название растения
     * @throws IllegalArgumentException если название null или пустое
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название растения не может быть пустым");
        }
        this.name = name;
    }

    public double getHeight() {
        return height;
    }

    /**
     * РЕФАКТОРИНГ: добавлен сеттер с проверкой
     * @param height новая высота растения
     * @throws IllegalArgumentException если высота не положительная
     */
    public void setHeight(double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Высота растения должна быть положительным числом");
        }
        this.height = height;
    }

    public int getLifespan() {
        return lifespan;
    }

    /**
     * РЕФАКТОРИНГ: добавлен сеттер с проверкой
     * @param lifespan новая продолжительность жизни
     * @throws IllegalArgumentException если продолжительность жизни не положительная
     */
    public void setLifespan(int lifespan) {
        if (lifespan <= 0) {
            throw new IllegalArgumentException("Продолжительность жизни должна быть положительным числом");
        }
        this.lifespan = lifespan;
    }

    /**
     * РЕФАКТОРИНГ: улучшено форматирование строки
     * @return строковое представление растения
     */
    @Override
    public String toString() {
        return String.format("Растение: %s | Высота: %.2f м | Продолжительность жизни: %d лет",
                name, height, lifespan);
    }

    /**
     * РЕФАКТОРИНГ: добавлен метод для получения базовой информации
     * @return краткая информация о растении
     */
    public String getBasicInfo() {
        return String.format("%s (%.2f м)", name, height);
    }
}