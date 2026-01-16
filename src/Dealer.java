import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Dealer {
    private int current;

    public Dealer(){
        current = 0;
    }

    public int current(){
        return current;
    }
    public String getCards(){
        int A = 11;
        int J = 10;
        int Q = 10;
        int K = 10;
        ArrayList<Integer> cards = new ArrayList<>(List.of(A,2,3,4,5,6,7,8,9,10,J,Q,K));
        Collections.shuffle(cards);
        int randomCard = cards.get(0);
        current += randomCard;
        return "The dealers first card is " +  randomCard;

    }

    public String Draw(){
        int A = 11;
        int J = 10;
        int Q = 10;
        int K = 10;
        ArrayList<Integer> cards = new ArrayList<>(List.of(A,2,3,4,5,6,7,8,9,10,J,Q,K));
        Collections.shuffle(cards);
        int randomCard = cards.get(0);
        current += randomCard;
        return "The dealer drew "+randomCard+"\n"+
                "The dealers total is currently " +current+ "\n"+
                "--------------------";
    }

}
