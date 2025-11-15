import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class TrainManager {
    private Train[] trains;

    public TrainManager(Train[] trains) 
    {
        this.trains = trains != null ? trains.clone() : new Train[0];
    }

    public void addTrain(Train train) {
        Train[] newArr = new Train[trains.length + 1];
        System.arraycopy(trains, 0, newArr, 0, trains.length);
        newArr[trains.length] = train;
        this.trains = newArr;
    }

    public Train[] getAllTrains() {
        return trains.clone();
    }

    public List<Train> findByDestination(String destination) {
        List<Train> result = new ArrayList<>();
        for (Train t : trains) {
            if (t.getDestination().equalsIgnoreCase(destination)) {
                result.add(t);
            }
        }
        return result;
    }

    public List<Train> findByDestinationAfter(String destination, LocalTime time) {
        List<Train> result = new ArrayList<>();
        for (Train t : trains) {
            if (t.getDestination().equalsIgnoreCase(destination) && t.getDepartureTime().isAfter(time)) {
                result.add(t);
            }
        }
        return result;
    }

    public List<Train> findByDestinationWithCommonSeats(String destination) {
        List<Train> result = new ArrayList<>();
        for (Train t : trains) {
            if (t.getDestination().equalsIgnoreCase(destination) && t.getSeatsCommon() > 0) {
                result.add(t);
            }
        }
        return result;
    }
}
    