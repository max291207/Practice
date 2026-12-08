public class Sedan extends Ride{
    int toll;

    Sedan(String name, int distance, int toll){
        super(name, distance);
        this.toll = toll;
    }
    @Override 
    public double calculateFare(){
        return this.distance*15 + this.toll; 
    }
}