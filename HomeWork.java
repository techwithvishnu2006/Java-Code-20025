/*Homework Problems1. Make a Calculator. Take 2 numbers (a & b) from the user and an 
operation as follows : 
1 : + (Addition) a + b 
●  2 : - (Subtraction) a - b 
●  3 : * (Multiplication) a * b 
●  4 : / (Division) a / b 
●  5 : % (Modulo or remainder) a % b 
Calculate the result according to the operation given and 
display it to the user.  */

import java.util.Scanner;

public class HomeWork {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int Operator = sc.nextInt();
        switch (Operator) {
            case 1: System.out.println(a+b);
            break;
            case 2: System.out.println(a-b);
            break;
            case 3: System.out.println(a*b);
            break;
            case 4: if(b==a){
                System.out.println("Ivalid Division");
            }else{
                System.out.println(a/b);
            }
            break;
            case 5: if(b==0){
                System.out.println("Ivalid Division");
            }else{
                System.out.println(a%b);
            }
            break;
            default:
                System.out.println("Invalid operatort!");
        }

    }
}
