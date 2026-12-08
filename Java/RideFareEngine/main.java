public class main{
    public static void main(String[] args){
        
        Sedan s1 = new Sedan("alice", 10, 50);
        Sedan s2 = new Sedan("baron", 20, 50);
        SUV u1 = new SUV("sarah", 10, 2);
        SUV u2 = new SUV("micheal", 20, 5);

        s1.displayFare(); 
        System.out.println();
        s2.displayFare();
        System.out.println();
        u1.displayFare();
        System.out.println();
        u2.displayFare();
        System.out.println();
    }
    
}