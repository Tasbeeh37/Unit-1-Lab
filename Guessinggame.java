import java.util.*;
public class Guessinggame {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        int age = 20;
        int guess;

        do { 
            System.out.println("Enter your age: ");
            guess = scan.nextInt();
        } while (guess != age);
        System.out.println("You guessed the computer age");
        
        scan.close();
    }
    
}
