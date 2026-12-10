import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Computer computer = new Computer("Intel", 8, 16, "DDR5");
        Gamer gamer = new Gamer(computer);

        computer.displaySpecs();

        computer.ram.setSize(100);
        computer.displaySpecs();

        gamer = null;
        computer.displaySpecs();

        computer = null; 
        computer.displaySpecs(); //expecting exception
    }
}