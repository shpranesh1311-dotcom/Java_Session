import java.util.Scanner;
import java.util.Random;

class Game {

    String getcomputerChoice() {
        Random r = new Random();
        int n = r.nextInt(3);

        if (n == 0)
            return "Rock";
        else if (n == 1)
            return "Paper";
        else
            return "Scissors";
    }

    void displaychoice(String user, String computer) {
        System.out.println("Your Choice: " + user);
        System.out.println("Computer Choice: " + computer);
    }

    void checkwinner(String user, String computer) {
        if (user.equals(computer))
            System.out.println("Match Draw!");

        else if ((user.equals("Rock") && computer.equals("Scissors")) ||
                 (user.equals("Paper") && computer.equals("Rock")) ||
                 (user.equals("Scissors") && computer.equals("Paper")))
            System.out.println("You Win!");

        else
            System.out.println("Computer Wins!");
    }

    void startgame() {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        String user;

        if (choice == 1)
            user = "Rock";
        else if (choice == 2)
            user = "Paper";
        else if (choice == 3)
            user = "Scissors";
        else {
            System.out.println("Invalid Choice!");
            return;
        }

        String computer = getcomputerChoice();

        displaychoice(user, computer);

        checkwinner(user, computer);
    }

    public static void main(String[] args) {
        Game g = new Game();
        g.startgame();
    }
}
