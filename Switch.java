import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();
        switch (button) {
            case 1:System.out.println("hello");
            break;
            case 2: System.out.println("Namasat!");
            break;
            case 3: System.out.println("Bnajour!");
            break;
            case 4: System.out.println("Bye-Bye");
            break;
            case 5: System.out.println("Come in!");
            break;
            case 6: System.out.println("Go out!");
            break;
            default:
                System.out.println("invaild button!");
        }
    }
}
