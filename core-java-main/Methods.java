import java.util.*;
public class Methods {
    public static void main(String[] args){
        //Scanner sc = new Scanner(System.in);
        //System.out.println("Enter the price : ");
        Method met = new Method();
        String com = met.computer();
        System.out.println(com);

        String pen1 = met.pen();
        System.out.println(pen1);
    }
}

class Method{
    Scanner sc = new Scanner(System.in);
    public String computer(){
        return "This is a Computer.";
    }
    public String pen(){
        System.out.println("Enter the price : ");
        int a = sc.nextInt();
        if(a>0){
            return "Pen";
        }
        return "Nothing";
    }
}
