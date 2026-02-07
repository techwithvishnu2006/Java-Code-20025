/*3. Make a function to multiplty two number amd return this product */
import java.util.Scanner;

public class TwoNumMultiply {
    public static int calculateproduct(int a, int b) {
        return a*b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("product of two Number is :" +calculateproduct(a, b));
    }
}
