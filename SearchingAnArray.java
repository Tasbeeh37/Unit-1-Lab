import java.util.*;

public class SearchingAnArray {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String[] names = { "Manama","Sitra","Murharraq", "AlAhli", "Riffa" };

        String team;

        System.out.println("Enter the team name:");
        team = scan.nextLine();

        boolean found = false;

        int i = 0;

        while (i < names.length){

            if(team.equals(names[i])){
                found = true;
                break;
            }

            i++;
        }

        if(found){
            System.out.println("Team won the league");
        }
        else{
            System.out.println("Team did not win");
        }

        scan.close();
    }
}