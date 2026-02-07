/*2. Make a function to multiply two number add and return this sum */
import java.util.Scanner;

public class TwoNumSum {

    public static int calculatesum(int a, int b) {
        int sum = a+b;
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        //Call Function
        int sum = calculatesum(a, b);
        System.out.println("Sum of two number is:" +sum);
    }

}
