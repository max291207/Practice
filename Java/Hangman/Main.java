import java.util.ArrayList;
import java.util.Scanner;

// Better way to do exists. using ArrayList to store character board.
// Using arrayList(index, guess) to update '_' to the guess.

public class Main {    
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        String word = "aphrodasaic";
        int tries = 6;
        char guess = '\0';
        ArrayList<Character> correctLetters= new ArrayList<>();

        while(tries>0){
            
            for(int i=0; i<word.length(); i++){
                if(word.charAt(i) == guess || correctLetters.contains(word.charAt(i))){
                    System.out.printf("%c ", word.charAt(i));
                    if(!correctLetters.contains(word.charAt(i))){
                        correctLetters.add(guess);
                    }
                }
                else{ 
                    System.out.print("_ ");
                }
            }
            System.out.println("\n");
            drawMan(6-tries);
            System.out.println();

            System.out.print("Guess a letter/word: ");
            String Guess = scanner.nextLine();
            if(Guess.toLowerCase().equals(word)){
                System.out.println("That is Correct. The Word is " + word);
                break;
            }
            else if(Guess.length()>1){
                System.out.println("Word was wrong. ");
                tries--;
                drawMan(6-tries);
                continue;
            }
            guess = Guess.toLowerCase().charAt(0);
            if(correctLetters.contains(guess)){
                System.out.println("You already guessed it.");
                continue;
            }

            if (word.indexOf(guess) != -1){
                System.out.println("You guessed right. ");
                continue;
            }
            else{
                System.out.println("You guessed wrong. ");
                tries--;
                if(tries==0){
                    System.out.println("you lost. The word was " + word);
                    drawMan(6);
                }
            }
        }
    }
    public static void drawMan(int i){
        switch(i){
            case 1 -> System.out.println(" o");
            case 2 -> System.out.println(" o \n |");
            case 3 -> System.out.println(" o\n/|");
            case 4 -> System.out.println(" o\n/|\\");
            case 5 -> System.out.println(" o\n/|\\\n/");
            case 6 -> System.out.println(" o\n/|\\\n/ \\");
        }
    }
}


