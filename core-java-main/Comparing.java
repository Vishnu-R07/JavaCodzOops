import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comparing {
    public static void main(String []args){
        List<String> str = new ArrayList<String>();
        str.add("a");
        str.add("W");
        str.add("k");
        str.add("D");
        str.add("t");

        Comparator<String> com = new Comparator<String>(){
            public int compare(String a, String b){
                if(a.length()>b.length()) return 1;
                else if(a.length()<b.length()) return -1;
                else return 0; 
            }
        };
        Collections.sort(str, com);
        System.out.println(str);
        

    }
}
