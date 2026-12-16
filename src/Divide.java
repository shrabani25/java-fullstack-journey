import java.util.Scanner;
public class Divide {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number :");
        int num1 = sc.nextInt();
        System.out.println("Enter second number :");
        int num2 = sc.nextInt();
        int div = num1/num2;
        System.out.print("Num is :" + div);
    }
}

