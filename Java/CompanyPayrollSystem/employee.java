public class employee{

    String name;
    int baseSalary;

    employee(String name, int baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public int calculatePayout(){
        return this.baseSalary;
    }
    @Override 
    public String toString() {
        return name + " : " + calculatePayout();
    }
    public void displayPayout(){
        System.out.println(this);
    }
}