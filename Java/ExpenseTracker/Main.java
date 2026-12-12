import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int choice;
        boolean exit = false;
        String filePath = "ExpenseFile.txt";

        while(!exit){
            System.out.print("""
                Expense Tracker
                1. Add Expense
                2. View Expense
                3. Exit
            """);
            try {
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter Integer.");
                continue;
            }
            
            switch (choice) {
                case 1 -> {
                    try(FileWriter writer = new FileWriter(filePath, true)){

                        System.out.print("Enter Expense Name: ");
                        String ExpenseName = scanner.nextLine();

                        System.out.println("Enter Expenditure: ");
                        double Expenditure = scanner.nextDouble();
                        scanner.nextLine();

                        String lineContent = ExpenseName + "," + Double.toString(Expenditure).trim();
                        writer.write(lineContent + "\n");
                        System.out.println("Content saved.");

                    } catch(FileNotFoundException e){
                        System.out.println("File Not Found");

                    } catch (IOException e) {
                        System.out.println("Something went wrong");
                    } 
                }
                case 2 -> {
                    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                        String lineContent ;
                        reader.mark(10000);

                        while ((lineContent = reader.readLine()) != null){
                            if(lineContent.trim().isEmpty()){
                                continue;
                            }
                            String name = lineContent.substring(0, lineContent.indexOf(",")).trim();
                            String expenditure = lineContent.substring(lineContent.indexOf(",")+1).trim();
                            System.out.println(name + " = " + expenditure);
                        }
                        System.out.println("Total Expense : " + ExpenseTotal(reader));

                    } catch(FileNotFoundException e){
                        System.out.println("File Not Found");

                    } catch (IOException e) {
                        System.out.println("Something went wrong");
                    } 
                }
                case 3 -> {
                    System.out.println("Exiting...");
                    exit = true;
                }
                default -> System.out.println("Invalid Choice");
            }

        }
        scanner.close(); 
    }

    public static double ExpenseTotal(BufferedReader reader){
        String lineContent;
        try {
            double total = 0;
            reader.reset();
            while((lineContent = reader.readLine()) != null) {
                if(lineContent.trim().isEmpty()){
                    continue;
                }
                String cost = lineContent.substring(lineContent.indexOf(",") + 1).trim();
                total += Double.parseDouble(cost);
            }
            return total;

        } catch (IOException e) {
            System.out.println("Something went wrong. Defaulting Expense to -1.");
            return -1;
        }
    }
}
