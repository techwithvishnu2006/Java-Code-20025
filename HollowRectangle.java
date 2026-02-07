/*2. Print the Hollow Rectangle 
 *         * * * * *
 *         *       *
 *         *       *
 *         * * * * *    
 */

public class HollowRectangle {
    public static void main(String[] args) {
        int n = 9;
        int m = 9;
        //Outer loop
        for(int i=0; i<n; i++){
            //Inner loop
            for(int j=0; j<m; j++){
                //Cell ---> (i, j)
                if(  i  ==  0  ||  i  ==  n  -  1  ||  j  ==  0  ||  j  ==  m  -  1) {
                    System.out.print(" * ");
                }else{
                    System.out.print("   ");
                }
             
            }
            System.out.println();
        }
    }
}