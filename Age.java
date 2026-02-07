import java.util.Scanner;

public class Age {
    public static void main(String[] args) {
        //Using If-else
        Scanner sc = new Scanner(System.in);
        int Age = sc.nextInt();
        if(Age>18){
            System.out.println("Abult");
        }else{
            System.out.println("Not abult");
        }
    }    
}
