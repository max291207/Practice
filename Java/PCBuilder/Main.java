import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Computer computer = new Computer("Intel", 8, 16, "DDR5");
        Gamer gamer = new Gamer(computer);

    }
}