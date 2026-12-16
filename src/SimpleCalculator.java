import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");

        System.out.print("Choose: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println(a + b);
        }else if (choice == 2) {
                System.out.println(a - b);
            } else if (choice == 3) {
                System.out.println(a * b);
            } else if (choice == 4) {
                System.out.println(a / b);
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

