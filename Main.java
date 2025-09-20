import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.Random;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args){
        // java dice rolling programme;
        // check # of dice from the user;
        // check if the # of dice is > 0;
        // roll all the dice
        // get the total
        // display ascii of dice
        int noOfDice;
        int total = 0;
        System.out.println("enter the no. of dice to roll : ");
        noOfDice = scanner.nextInt();
        if(noOfDice > 0){
            for(int i = 0 ; i < noOfDice ; i++){
                int roll = random.nextInt(1,7);
                printDie(roll);
                System.out.println("you rolled " + roll);
                total = total + roll;
            }
            System.out.println("total : " + total);
        }
        else{
            System.out.println("no of dice must be greater than 0 ");
        }

        scanner.close();
    }
    static void printDie(int roll){
    String dice1 = """
             -------
            |       |
            |   ●   |
            |       |
             -------
            """;
        String dice2 = """
             -------
            | ●     |
            |       |
            |     ● |
             -------
            """;
        String dice3 = """
             -------
            | ●     |
            |   ●   |
            |     ● |
             -------
            """;
        String dice4 = """
             -------
            | ●   ● |
            |       |
            | ●   ● |
             -------
            """;
        String dice5 = """
             -------
            | ●   ● |
            |   ●   |
            | ●   ● |
             -------
            """;
        String dice6 = """
             -------
            | ●   ● |
            | ●   ● |
            | ●   ● |
             -------
            """;
        switch(roll){
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
            default -> System.out.println("invalid roll ");
        }
    }
}




        










