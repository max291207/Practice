public class main{
    public static void main(String[] args){

        manager manager1 = new manager("David", 15000, 10000);
        manager manager2 = new manager("Drake", 15000);
        Developer dev1 = new Developer("Alex", 125000, 144);
        Developer dev2 = new Developer("Dan", 100000, 160);

        manager1.displayPayout();
        manager2.displayPayout();
        dev1.displayPayout();
        dev2.displayPayout();
    }
}