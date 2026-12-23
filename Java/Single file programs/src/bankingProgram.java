import java.util.Scanner;

public class bankingProgram{
    static double balance = 0;
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        while(!exit){
            System.out.print("""
                ****************
                1. Balance
                2. Deposite
                3. Withdraw
                4. Exit
                Enter Action Choice: """);
            int bankingChoice = scanner.nextInt();
            switch(bankingChoice){
                case 1 -> System.out.printf("Balance: %.2f\n",balance);
                case 2 -> {
                    double amount = getPositiveInput("Enter deposit amount: ");
                    deposite(amount);
                }
                case 3 -> {
                    double amount = getPositiveInput("Enter withdrawal amount: ");
                    if(amount<=balance){
                        withdraw(amount);
                    }
                    else{
                        System.out.printf("not enough balance...\nBalance: %f\n", balance);
                    }
                }
                case 4 -> {System.out.println("Exiting Program..."); exit=true;}
                default -> System.out.println("Invalid Input...");
            }                    
        }

    }
    static void deposite(double amount){
        balance+=amount;
        System.out.printf("""
            %.2f deposited...
            Balance: %.2f
            ****************""", amount, balance);
    }
    static void withdraw(double amount){
        balance-=amount;        
        System.out.printf("""
            %.2f Withdrawn...
            Balance: %.2f
            ****************""", amount, balance);
    }
    static double getPositiveInput(String str){
        Scanner scanner = new Scanner(System.in);
        boolean isRetry = false;
        double input;
        do{
            if(isRetry){
                System.out.println("Invalid Input... Enter positive value.");
            }
            System.out.print(str);
            input = scanner.nextDouble();
            isRetry = true;    
        }while(input<0);
        return input;
    }
}