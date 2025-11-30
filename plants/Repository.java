package plants;

import java.util.ArrayList;
import java.util.List;

/**
 * Класс-репозиторий для управления коллекцией растений
 * Рефакторинг: добавлен в рамках лабораторной работы 4
 */
public class Repository {
    private List<Plant> plants = new ArrayList<>();

    // Метод добавления растения
    public void addPlant(Plant plant) {
        plants.add(plant);
    }

    // Метод удаления растения
    public boolean removePlant(Plant plant) {
        return plants.remove(plant);
    }

    // Метод изменения растения
    public void updatePlant(int index, Plant updatedPlant) {
        if (index >= 0 && index < plants.size()) {
            plants.set(index, updatedPlant);
        }
    }

    // Получение всех растений
    public List<Plant> getAllPlants() {
        return new ArrayList<>(plants);
    }

    // Поиск растений по имени
    public List<Plant> findPlantsByName(String name) {
        List<Plant> result = new ArrayList<>();
        for (Plant plant : plants) {
            if (plant.getName().equalsIgnoreCase(name)) {
                result.add(plant);
            }
        }
        return result;
    }
}