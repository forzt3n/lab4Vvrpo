import plants.FloweringPlant;
import plants.Palm;
import plants.Plant;
import plants.Succulent;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main3
{
    public static void main(String[] args)
    {
        List<Plant> plants = new ArrayList<>();
        plants.add(new FloweringPlant("Роза", 0.5, 3, 6));
        plants.add(new FloweringPlant("Орхидея", 0.4, 5, 4));
        plants.add(new FloweringPlant("Фиалка", 0.2, 2, 3));
        plants.add(new Succulent("Алоэ", 0.3, 10));
        plants.add(new Succulent("Кактус", 0.1, 15));
        plants.add(new Succulent("Эхеверия", 0.15, 8));
        plants.add(new Palm("Финиковая пальма", 2.0, 20));
        plants.add(new Palm("Ховея", 1.5, 25));
        plants.add(new Palm("Арека", 1.8, 18));
        plants.add(new FloweringPlant("Гибискус", 1.0, 4, 5)); // 10-й объект

        System.out.println("Красивоцветущие растения:");
        for (Plant plant : plants)
        {
            if (plant instanceof FloweringPlant)
            {
                System.out.println(plant);
            }
        }

        // 1.5 Растения с жизнью < 5 лет
        System.out.println("\nРастения с жизнью менее 5 лет:");
        for (Plant plant : plants)
        {
            if (plant.getLifespan() < 5)
            {
                System.out.println(plant);
            }
        }

        // 1.6 Пальмы с высотой > заданной
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nВведите минимальную высоту для пальм (в метрах): ");
        double minHeight = scanner.nextDouble();
        System.out.println("Пальмы выше " + minHeight + " м:");
        for (Plant plant : plants)
        {
            if (plant instanceof Palm && plant.getHeight() > minHeight)
            {
                System.out.println(plant);
            }
        }
    }
}