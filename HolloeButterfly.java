/*Print the hollow butterfly:  */

import java.util.Scanner;

public class HolloeButterfly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows of number:");
        int n =  sc.nextInt();

        //Upper Half of the butterfly
        for(int i = 1; i <= n; i++){

            //Left Wing
            for(int j = 1; j <= i; j++){
                if(j == 1 || j == i) {
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            
            //Spaces in the middle
            for(int j = 1; j <= 2*(n-i); j++){
                System.out.print(" ");
            }

            //Right wings
            for(int j = 1; j <= i; j++){
                if(j == 1 || j == i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        //Upper Half of the butterfly
        for(int i = n; i >= 1; i--){

            //Left Wing
                for(int j = 1; j <= i; j++){
                    if(j == 1 || j == i) {
                            System.out.print("*");
                        }else{
                            System.out.print(" ");
                        }
                    }
                    
                //Spaces in the middle
                for(int j = 1; j <= 2*(n-i); j++){
                    System.out.print(" ");
                }
        
            //Right wings
                for(int j = 1; j <= i; j++){
                    if(j == 1 || j == i){
                            System.out.print("*");
                        }else{
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
    }
}
