import java.util.*;

public class Mapping{
    public static void main(String []args){
        Map <String, Integer> students = new HashMap<>();
        students.put("Chethan" , 78);
        students.put("Pushkala" , 77);
        students.put("Vishnu" , 87);
        students.put("Vamsi" , 121);
        students.put("Prasad" , 78);
        
        String []key = key(students, 7);
        int c = 0;
        if(key!=null){
            for(int i = 0; i<key.length; i++){
                if(key[i]!=null)   System.out.println(key[i]);
                else c++;
            }
        }
        if(c == students.size()) System.out.println("Enter correct details.");
        
    }
    public static String[] key(Map<String, Integer> map, int n){
        String[] str = new String[map.size()];
        int i=0;
        for(String key : map.keySet()){
            if(map.get(key) == n){
                str[i] = key.toString();
                i++;
            }
        }
        return str;
    }
}
