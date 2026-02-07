/*13. Print the Palindromic pattern
 *                       1
 *                    2  1  2 
 *                 3  2  1  2  3
 *              4  3  2  1  2  3  4
 *           5  4  3  2  1  2  3  4  5
 */
public class Palindromic {
    public static void main(String[] args) {
        int n = 9;
        for(int i = 1; i <= n; i++){

            //Spaces
            for(int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }

            //First part
            for(int j = i; j >= 1; j--){
                System.out.print(j);
            }

            //Second Part
            for(int j = 2; j <= i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
