import java.io.Closeable;
import java.nio.channels.ClosedByInterruptException;
import java.util.Scanner;

public class BlackJackGame {
    private final int WinningGoal= 21;
    private Scanner scan;
    private Player currentPlayer;
    private Player p1;
    private Player p2;
    private Dealer dealer;

    public BlackJackGame(){
        scan = new Scanner(System.in);
        currentPlayer = null;
        p1 = null;
        p2 = null;
    }

    public void play() {
        //basic user input
        System.out.print("Enter player1's name: ");
        String p1name = scan.nextLine();
        System.out.print("Enter player2's name: ");
        String p2name = scan.nextLine();
        p1 = new Player(p1name);
        p2 = new Player(p2name);
        dealer = new Dealer();
        //drawing cards for all players
        System.out.println("--------------------");
        System.out.println(dealer.getCards());
        System.out.println("--------------------");
        currentPlayer = p1;
        System.out.println(currentPlayer.getCards());
        System.out.println("--------------------");
        //checking if each player got blackjack
        if (Wins()) {
            System.out.println(currentPlayer.getName() + " Got BlackJack!!");
        }
        swapPlayers();
        System.out.println(currentPlayer.getCards());
        System.out.println("--------------------");
        if (Wins()) {
            System.out.println(currentPlayer.getName() + " Got BlackJack!!");
        }
        //asking both players if they hit or stand
        swapPlayers();
        String response = "";
        while (!(response.equals("s"))) {
            System.out.print(currentPlayer.getName() + " would you like to hit or stand?(h/s)");
            response = scan.nextLine();
            if (response.equals("h")) {
                currentPlayer.hit();
                System.out.println(currentPlayer.getName() + "'s total is: " + currentPlayer.current());
                System.out.println("--------------------");
                if (Loss()) {
                    System.out.println(currentPlayer.getName() + " loss!!");
                    System.out.println("--------------------");
                    break;
                }
            } else if (response.equals("s")) {
                System.out.println(currentPlayer.getName() + " stands");
                System.out.println("--------------------");
            } else {
                System.out.println("Invalid response");
            }
        }
        response = "";
        swapPlayers();
        while (!(response.equals("s"))) {
            System.out.print(currentPlayer.getName() + " would you like to hit or stand?(h/s)");
            response = scan.nextLine();
            if (response.equals("h")) {
                currentPlayer.hit();
                System.out.println(currentPlayer.getName() + "'s total is: " + currentPlayer.current());
                System.out.println("--------------------");
                if (Loss()) {
                    System.out.println(currentPlayer.getName() + " loss!!");
                    System.out.println("--------------------");
                    break;
                }
            } else if (response.equals("s")) {
                System.out.println(currentPlayer.getName() + " stands");
                System.out.println("--------------------");
            } else {
                System.out.println("Invalid response");
            }
        }
        //dealer draws if both players didn't bust
        if(p1.current()<=21||p2.current()<=21) {
            while (dealer.current() < 17) {
                System.out.println(dealer.Draw());
            }
            //checks if dealer busted
            if (dealer.current() > 21) {
                System.out.println("The dealer busted!!"); // checks if dealer busted
            }
            else {
                if(p1.current() <= 21) { // checks if p1 didn't bust
                    if (p1.current() > dealer.current()) {
                        System.out.println(p1.getName() + " Wins!!"); //checks if p1 wins
                    } else if (p1.current() == dealer.current()) {
                        System.out.println(p1.getName() + " Ties!!"); // checks if p1 ties
                    }
                }
                if(p2.current() <= 21) { //checks if p1 didn't bust
                    if (p2.current() > dealer.current()) {
                        System.out.println(p2.getName() + " Wins!!"); //checks if p2 wins
                    } else if (p1.current() == dealer.current()) {
                        System.out.println(p1.getName() + " Ties!!"); //checks if p2 ties
                    }
                }
                //all conditions which dealer wins
                if (dealer.current() > p1.current() && dealer.current() > p2.current()) {
                    System.out.println("Dealer wins!!");
                }
                if (p1.current() > 21 && dealer.current() >p2.current()){
                    System.out.println("Dealer wins!!");
                }
                if(p2.current() > 21 && dealer.current() > p1.current()){
                    System.out.println("Dealer wins!!");
                }
            }
        }
        else{
            System.out.println("Dealer Wins!!"); //dealer wins if both players busted
        }
    }

    private boolean Wins(){
        if(currentPlayer.current() == 21){
            return true;
        }
        return false;
    }

    private boolean Loss(){
        if(currentPlayer.current()>21){
            return true;
        }
        return false;
    }

    private void swapPlayers(){
        if (currentPlayer == p1){
            currentPlayer = p2;
        }
        else{
            currentPlayer = p1;
        }
    }
}
