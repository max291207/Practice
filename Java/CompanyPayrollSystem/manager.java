public class manager extends employee{

    int performanceBonus = 0;

    manager(String name, int baseSalary, int performanceBonus){
        super(name, baseSalary);
        this.performanceBonus = performanceBonus;
    }
    manager(String name, int baseSalary){
        super(name, baseSalary);
    }
    @Override 
    public int calculatePayout(){
        return this.baseSalary + this.performanceBonus;
    }
}