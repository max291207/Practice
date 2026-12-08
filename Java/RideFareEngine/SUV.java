public class SUV extends Ride{
    int passengerCount;

    SUV(String name, int distance, int passengerCount){
        super(name, distance);
        this.passengerCount = passengerCount;
    }
    @Override 
    public double calculateFare(){
        return (this.distance*15)*1.5 + this.passengerCount*100;
    }
}