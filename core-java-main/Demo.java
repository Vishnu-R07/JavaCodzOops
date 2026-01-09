import java.util.*;


public class Demo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number :");
        int a = sc.nextInt();
        System.out.println("Enter second number :");
        int b = sc.nextInt();
        
        Calculator calc = new Calculator();
        int result = calc.add(a,b);
        System.out.println("Addition : "+ result);
        //calc.add(a,b);
        sc.close();
    }
}

class Calculator{
    public int /* void */ add(int a, int b){
        return a+b;
        // int c = a+b;
        // System.out.println("Result : "+c);
    }
}


