import java.util.Scanner;
public class quizGame{
    public static void main(String[] args) throws InterruptedException {
        String[] questions = {
            "What is the fastest mob?", 
            "What has the most health?",
            "What is the best way to find diamonds?"
        };
        String[][] AllOptions = {
            {"wolfs", "baby zombie", "phantom", "2"},
            {"ender dragon", "wither", "warden", "3"},
            {"underwater caving", "strip mining", "caving", "1"}
        };
        int points = 0;
        Scanner scanner = new Scanner(System.in);

        for(int i = 0; i < questions.length; i++){
            System.out.println((i+1) + ") " +questions[i]);
            for(int j = 0; j < 3; j++){
                System.out.println((j+1)+ " " +AllOptions[i][j]);
            }
            System.out.print("Enter your answer: ");
            String answer = scanner.nextLine();
            if(answer.equals(AllOptions[i][3])){
                System.out.println("You are correct.");
                points++;
                Thread.sleep(1000);
            }
            else{
                System.out.printf("Wrong. correct answer is %s\n", AllOptions[i][Integer.parseInt(AllOptions[i][3]) - 1]);
                Thread.sleep(1250);
            }
            System.out.println();
        }
        System.out.printf("You scored %d out of 3\n", points);
    }
}