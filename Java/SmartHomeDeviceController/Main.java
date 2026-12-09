import java.util.Scanner;

public class Main{
    public static void main(String[] args){
    
        SmartLight smartLight = new SmartLight();
        SmartAC smartAC = new SmartAC();

        Connectable[] connectables = {smartLight, smartAC};

        for(Connectable connectable : connectables){
            connectable.connectToNetwork("*home");
        }

        SmartDevice smartDevice1 = null;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Turn on Light/Ac(1/2)");
        int choice = scanner.nextInt();
        if(choice == 1){
            smartDevice1 = new SmartLight();
        }
        else if(choice == 2){
            smartDevice1 = new SmartAC();
        }
        else{
            System.out.println("invalid input.");
        }
        if(smartDevice1 != null){
            smartDevice1.turnOn();
        }
        scanner.close();
    }
}