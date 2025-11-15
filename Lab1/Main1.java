import java.time.LocalTime;
import java.util.List;

public class Main1
{
    public static void main(String[] args) {
        Train[] arr = new Train[] {
            new Train("Москва", 101, "09:30", 10, 20, 30, 5),
            new Train("Киев",   102, "12:00", 0, 10, 15, 2),
            new Train("Москва", 103, "15:45", 5, 10, 0, 0),
            new Train("Минск",  104, "18:10", 0, 5, 5, 1),
            new Train("Москва", 105, "20:00", 0, 0, 10, 1)
        };

        TrainManager manager = new TrainManager(arr);

        String destination = "Москва";
        LocalTime time = LocalTime.parse("12:00");

        System.out.println("a) Поезда до " + destination + ":");
        List<Train> listA = manager.findByDestination(destination);
        for (Train t : listA) {
            System.out.println(t);
            System.out.println("----");
        }

        System.out.println("\nb) Поезда до " + destination + " после " + time + ":");
        List<Train> listB = manager.findByDestinationAfter(destination, time);
        for (Train t : listB) {
            System.out.println(t);
            System.out.println("----");
        }

        System.out.println("\nc) Поезда до " + destination + " с общими местами:");
        List<Train> listC = manager.findByDestinationWithCommonSeats(destination);
        for (Train t : listC) {
            System.out.println(t);
            System.out.println("----");
        }
    }
}
