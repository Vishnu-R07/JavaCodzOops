package oops.Overloading;

import java.util.*;

public class Overloading{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number :");
        int a = sc.nextInt();
        System.out.println("Enter second number :");
        int b = sc.nextInt();
        System.out.println("Enter double value number :");
        double c = sc.nextDouble();

        Calculator calc = new Calculator();
        int result = calc.add(a,b);
        System.out.println("Addition : "+ result);
        //calc.add(a,b);
        double r1 = calc.add(c,a);
        System.out.println(r1);
        sc.close();
    }
}

class Calculator{
    public int /* void */ add(int a, int b){
        return a+b;
        // int c = a+b;
        // System.out.println("Result : "+c);
    }
    public double add(double a, int b){
        return a+b;
    }
}


//We can use same method name with different instances. Example : add method.