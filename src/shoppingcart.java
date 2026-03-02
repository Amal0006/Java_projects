import java.util.Scanner;
public class shoppingcart {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double price;
        String item;
        int quantity;
        double total;
        char currency='$';

        System.out.print("Enter the item:");
        item=scanner.nextLine();
        System.out.print("How much you want:");
        quantity=scanner.nextInt();
        System.out.print("Enter the price:");
        price=scanner.nextDouble();
        total=price*quantity;
        System.out.println("The total for "+item+" is "+currency+total);
        scanner.close();
    }
}
