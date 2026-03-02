import java.util.Random;
public class random {
    public static void main (String[] args){
        Random random = new Random();

        int num;
        num=random.nextInt(1,3);
        System.out.println(num);
    }
}
