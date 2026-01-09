public class Randomfunction {
    public static void main(String []args){
        int arr[] = new int[4];
        for(int i=0;i<4;i++){
            arr[i] = (int)(Math.random()*100);
        }
        for(int i=0;i<4;i++){
            System.out.print(arr[i]+" ");
        }
    }
}

/* 
 
Generating a random value in Java :

Math.random(); -> But it gives double values ranges between 0 and 9.

You can multiply with 10 multiples to get the value between required numbers and give (int) to get integer value.

 */