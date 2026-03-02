import java.util.Scanner;

public class Main{
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("enter your age:");
        int age= scanner.nextInt();
        scanner.nextLine();
        System.out.println("the color you like ?:");
        String color=scanner.nextLine();

        System.out.println("your age is "+age);
        System.out.println("you like the color "+color);
        System.out.println("My name is "+name);
        scanner.close();

    }
}