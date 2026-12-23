import java.util.Scanner;
public class CompoundInterest{
    public static void main(String[] arg){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter principle amound|interest|number of years");
        double principleAmount = scanner.nextDouble();
        double interest = scanner.nextDouble();
        double years = scanner.nextDouble();

        double compoundInterest = principleAmount * Math.pow(1 + interest/100, years);
        System.out.println(compoundInterest);
        scanner.close();
    }
}