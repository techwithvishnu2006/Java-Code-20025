/*12. Print the Number pyramid patterns 
 *                     1
 *                   2   2
 *                  3  3   3
 *                4   4   4   4
 *             5   5    5   5   5       */
public class pyramidnuber{
    public static void main(String[] args) {
        int n = 9;
        for(int i = 1; i <= n; i++){

            //Spaces
            for(int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }
            
            //Number ---> print row number, row number times
            for(int j = 1; j <= i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
