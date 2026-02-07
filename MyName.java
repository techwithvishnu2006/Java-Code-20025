/*1. Print the given my name in a function */
import java.util.Scanner;

public class MyName {
    //Function
    public static void printMyName(String name) {
        System.out.println(name);
        return;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        
        //call  bt fuction
        printMyName(name);
    }
}
