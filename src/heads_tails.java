import java.util.Random;
public class heads_tails {
    public static void main(String[] args){
        Random random = new Random();

        boolean Toss;
        Toss=random.nextBoolean();
        if(Toss){
            System.out.println("Heads");
        }
        else{
            System.out.println("Tails");
        }
    }
}
