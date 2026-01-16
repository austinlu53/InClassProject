import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Collections;

public class Player {
    private String name;
    private int current;
    private boolean loss;

    public Player(String name){
        this.name = name;
        current = 0;
    }
    public String getName(){
        return name;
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
        int randomCard2 = cards.get(1);
        current = randomCard + randomCard2;
        return name+"'s first card is " +  randomCard + "\n"+
                name+"'s second card is " + randomCard2 + "\n" +
                name +"'s total is currently "+ current;
    }
    public String hit(){
        int A = 11;
        int J = 10;
        int Q = 10;
        int K = 10;
        ArrayList<Integer> cards = new ArrayList<>(List.of(A,2,3,4,5,6,7,8,9,10,J,Q,K));
        Collections.shuffle(cards);
        int randomCard = cards.get(0);
        current += randomCard;
        return name+"' drew " + randomCard +"\n" +
                name +"s total is currently " + current;
    }
    public String stand(){
        return name +" stands";
    }
}
