public class Developer extends employee{
    int overtime = 0;

    Developer(String name, int baseSalary, int overtime){
        super(name, baseSalary);
        this.overtime = overtime;
    }
    @Override 
    public int calculatePayout(){
        return this.baseSalary + this.overtime*15;
    }
}