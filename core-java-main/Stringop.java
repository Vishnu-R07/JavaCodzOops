import java.util.*;
import java.util.stream.IntStream;

public class Stringop{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuffer str = new StringBuffer(sc.nextLine());
        IntStream xyz = str.chars();
        System.out.println(str);
        xyz.mapToObj(Character::toChars).forEach(System.out::println);




        sc.close();
    }
}