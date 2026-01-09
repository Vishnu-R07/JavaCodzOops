import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BufferedReaderAndInputStreamReader{
    public static void main(String []args){
        
        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(in);
        try{
            int i = Integer.parseInt(bf.readLine());
            double d = Double.parseDouble(bf.readLine());
            char c = bf.readLine().charAt(0);
            String str = bf.readLine();
            System.out.println();
            System.out.println(i);
            System.out.println(d);
            System.out.println(c);
            System.out.println(str);
        }
        catch(Exception e){
            System.out.println("Something went wrong : " + e);
        }
    }
}