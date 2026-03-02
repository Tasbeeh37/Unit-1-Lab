import java.util.*;
public class BGuessinggame {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        int age = 20;
        int guess;

        do { 
            System.out.println("Enter your age: ");
            guess = scan.nextInt();

            if (guess > age){
                System.out.println("TOO big");
            }
            
            else if(guess < age){
                System.out.println("TOO smaal");
            }
        } while (guess != age);
 System.out.println("You guessed the computer age");
        
      scan.close() ;
    }
    
}
