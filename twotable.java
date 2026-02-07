
import java.util.Scanner;

public class twotable {
    public static void main(String[] args) {
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        int num = vishu.nextInt();

        for(int i = 1; i <= 10; i++){
            System.out.println(num*i);
        }
    }
}
