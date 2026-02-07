
import java.util.Scanner;

public class fcatorial {
    public static void main(String[] args){
        Scanner vishu = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        int num = vishu.nextInt();

        int fcat = 1;
        for(int i = 1; i <= num; i++){
            fcat = fcat*i;
        }
        System.out.println("Finaal Fcatorial is : " +fcat);
    }
}
