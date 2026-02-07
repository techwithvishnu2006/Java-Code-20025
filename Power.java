/* 8.  Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to
 the power of another i.e. X^n .  */

import java.util.Scanner;

public class Power {
    public static void main(String[] args) {

        System.out.println("Enter X:");  // X is a Number
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();

        System.out.println("Enter n:");  //n is a Power
        int n = sc.nextInt();
        int result = 1;
        
        //Please see that n is not too large or else  result will exceed the size of int:
        for(int i = 0; i < n; i++){
            result = result * X;
        } 
        System.out.println("X to the power n is :" +result);
    }
}
