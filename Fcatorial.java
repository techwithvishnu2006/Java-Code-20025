/*4. Find a Factorial of a number */
import java.util.Scanner;

public class Fcatorial {
   public static void PrintFcatorial(int n) {

    //Use Condition
    if(n < 0){
        System.out.println("Invalid Number:");
        return;
    }

    //Use loop
    int fcatorial = 1;
    for(int i = n; i >= 1; i--){
        fcatorial = fcatorial * i;
    }
    System.out.println(fcatorial);
    return;
   } 

   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
    
       int n = sc.nextInt();
       PrintFcatorial(n);
   }
}
