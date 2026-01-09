/* Easy way to use or extract elements in multi-dimentional array */


public class Multidimarray {
    public static void main(String []args){
        int arr[][][] =  new int[4][4][4];
        for(int i=0; i<4; i++){
            for(int j=0; j<4; j++){
                for(int k=0; k<4; k++){
                    arr[i][j][k] = (int)(Math.random()*100);
                }
            }
        }
        /* 
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

                    OR

         for(int n[] : arr){
            for(int m : n){
                System.out.print(m+" ");
            }
            System.out.println();
        }
         */

        for(int n[][] : arr){   /*arr refers to the name of multi-dimentional array */
            for(int m[] : n){
                for(int l : m){
                    System.out.print(l+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
