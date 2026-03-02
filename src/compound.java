import java.util.Scanner;
public class compound {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //Compound Interest Calculator

        double amount, princ,rate;
        int timesCompounded,years;

        System.out.print("Enter the principle:");
        princ =scanner.nextDouble();
        System.out.print("Enter the interest rate:");
        rate=scanner.nextDouble()/100;
        System.out.print("Enter the # times compounded per year:");
        timesCompounded=scanner.nextInt();
        System.out.print("Enter the # of years:");
        years= scanner.nextInt();
        amount= princ *(Math.pow(1+(rate/timesCompounded),timesCompounded*years));
        System.out.printf("The amount after %d years is %.2f",years,amount);



        scanner.close();

    }
}
