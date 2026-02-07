/*11. Print the Solid Rhombus 
 *                * * * * *
 *              * * * * *
 *            * * * * *
 *          * * * * *
 *        * * * * *         */
public class SolidRhombus {
    public static void main(String[] args) {


        int n = 9;
        for(int i = 1; i <= n; i++){

            //Spaces
            for(int j = 1; j <= n-i; j++){
                System.out.print("  ");
            }
            
            //Stars
            for(int j = 1; j <= n; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
