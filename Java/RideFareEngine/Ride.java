public class Ride{
    int distance;
    String name;

    Ride(String name, int distance){
        this.distance = distance;
        this.name = name;
    }

    public double calculateFare(){
        return 0;
    }

    public void displayFare(){
        System.out.println("passenger: " + this.name + "\n" + "Fare price: " + this.calculateFare());
    }
}