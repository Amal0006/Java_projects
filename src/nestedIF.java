import java.util.Scanner;
public class nestedIF {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean isStudent,isSenior;
        double price=9.99;

        System.out.print("Are you a student:");
        isStudent= scanner.nextBoolean();
        System.out.print("Are you a senior:");
        isSenior=scanner.nextBoolean();
        if(isStudent){
            if(isSenior){
                System.out.print("You get a student discount of 10%\n");
                System.out.print("You get a Senior discount of 20%\n");
                price*=0.7;
                System.out.printf("Total price %.2f",price);
            }
            else{
                System.out.print("You get a student discount 10%\n");
                price*=0.9;
                System.out.printf("Total price %.2f",price);
            }
        }
        else{
            if(isSenior){
                System.out.print("You get a senior discount of 20%\n");
                price*=0.8;
                System.out.printf("Total price %.2f",price);
            }
            else{
                System.out.printf("Total price is %.2f",price);
            }
        }
        scanner.close();

    }
}
