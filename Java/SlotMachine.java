import java.util.Scanner;
import java.util.Random;

public class SlotMachine{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int balance=100;
        int bet;
        boolean willBet = true;
        while(willBet){
            System.out.print("Bet?: ");
            bet = scanner.nextInt();
            if(bet>0 && bet<=balance){
                balance -= bet;
                int[] symbols = {random.nextInt(7), random.nextInt(7), random.nextInt(7)};
                for(int symbol : symbols){
                    System.out.printf("[%d] ",symbol);
                }
                System.out.println();
                if(symbols[0]==symbols[1]){
                    if(symbols[1]==symbols[2]){
                        System.out.println("GRAND JACKPOT!!!");
                        System.out.printf("You won $%d!\n", bet*5);
                        balance+=bet*5;
                    }
                    else{
                        System.out.println("JACKPOT!!!");
                        System.out.printf("You won $%d!\n", bet*2);
                        balance += bet*2;
                    }
                }
                else{
                    if(symbols[1]==symbols[2]){
                        System.out.println("JACKPOT!!!");
                        System.out.printf("You won $%d!\n", bet*2);  
                        balance += bet*2; 
                    }
                    else{
                        if(symbols[0]==symbols[2]){
                            System.out.println("JACKPOT!!!");
                            System.out.printf("You won $%d!\n", bet*2);
                            balance += bet*2;   
                        }
                        else{
                            System.err.println();
                        }
                    }
                }
            }
            else if(bet>balance){
                System.out.println("Not enough money.");
            }
            else{
                System.out.println("Exiting SlotMachine...");
                break;
            }
            System.out.printf("Balance: $%d\n", balance);
        }

    }
}