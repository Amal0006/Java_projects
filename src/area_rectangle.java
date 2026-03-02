import java.util.Scanner;
public class area_rectangle {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        double width;
        double length;
        double area;

        System.out.println("Enter the width;");
        width=scanner.nextDouble();
        System.out.println("Enter the height:");
        length=scanner.nextDouble();
        area=width*length;
        System.out.println("The area is:"+area);
        scanner.close();
    }
}
