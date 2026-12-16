import java.util.Scanner;
public class SimpleInterest{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principle :");
        int p = sc.nextInt();
        System.out.println("Enter the rate of interest :");
        int r = sc.nextInt();
        System.out.println("Enter the time :");
        double t= sc.nextInt();
        double si= p*r*t/100;
        System.out.println("simple interest is :"+si);
    }
}
