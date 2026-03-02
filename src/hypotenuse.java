import java.util.Scanner;
public class hypotenuse {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int a,b;
        System.out.print("Enter the side A:");
        a=scanner.nextInt();
        System.out.print("Enter the side B:");
        b=scanner.nextInt();
        double c=Math.sqrt(Math.pow(a,2)+Math.pow(b,2));
        System.out.println("The Hypotenuse C:"+c);

        scanner.close();
    }
}
