import java.time.LocalTime;

public class Train {
    private String destination;   
    private int trainNumber;       
    private LocalTime departureTime; 
    private int seatsCommon;       
    private int seatsCoupe;        
    private int seatsPlatzkart;    
    private int seatsLux;          

    
    public Train(String destination, int trainNumber, String departureTime,
                 int seatsCommon, int seatsCoupe, int seatsPlatzkart, int seatsLux) {
        this.destination = destination;
        this.trainNumber = trainNumber;
        this.departureTime = LocalTime.parse(departureTime);
        this.seatsCommon = seatsCommon;
        this.seatsCoupe = seatsCoupe;
        this.seatsPlatzkart = seatsPlatzkart;
        this.seatsLux = seatsLux;
    }

    
    public Train() {
        this.destination = "";
        this.trainNumber = 0;
        this.departureTime = LocalTime.MIDNIGHT;
        this.seatsCommon = this.seatsCoupe = this.seatsPlatzkart = this.seatsLux = 0;
    }

    
    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(int trainNumber) {
        this.trainNumber = trainNumber;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = LocalTime.parse(departureTime);
    }

    public int getSeatsCommon() {
        return seatsCommon;
    }

    public void setSeatsCommon(int seatsCommon) {
        this.seatsCommon = seatsCommon;
    }

    public int getSeatsCoupe() {
        return seatsCoupe;
    }

    public void setSeatsCoupe(int seatsCoupe) {
        this.seatsCoupe = seatsCoupe;
    }

    public int getSeatsPlatzkart() {
        return seatsPlatzkart;
    }

    public void setSeatsPlatzkart(int seatsPlatzkart) {
        this.seatsPlatzkart = seatsPlatzkart;
    }

    public int getSeatsLux() {
        return seatsLux;
    }

    public void setSeatsLux(int seatsLux) {
        this.seatsLux = seatsLux;
    }

    
    @Override
    public String toString() {
        return String.format(
                "Поезд №%d, пункт назначения: %s, время отправления: %s\n" +
                "Места -> общие: %d, купе: %d, плацкарт: %d, люкс: %d",
                trainNumber, destination, departureTime,
                seatsCommon, seatsCoupe, seatsPlatzkart, seatsLux
        );
    }
}
