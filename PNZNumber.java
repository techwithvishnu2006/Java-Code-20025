/* 7.  Write a program to enter the numbers till the user wants and at the end it 
 should display the count of positive, negative and zeros entered.  */

import java.util.Scanner;

public class PNZNumber {
    public static void main(String[] args) {

        int positive = 0; int negative = 0; int zero = 0;
        System.out.println("press 1 to continue & 0 to stop ");

        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();

        // Using While loop
        while(input==1){
           System.out.println("Enter your number:");
           int Number = sc.nextInt();

           if(Number > 0){
            positive++;
           }else if(Number < 0){
            negative++;
           }else{
            zero++;
           }

           System.out.println("press 1 to continue & 0 to stop");
           input = sc.nextInt();
        }

        System.out.println("positive" +positive);
        System.out.println("negative" +negative);
        System.out.println("zero" +zero);
    }
}
