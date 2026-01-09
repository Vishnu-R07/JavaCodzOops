package oops.Inheritance;

import java.util.*;


public class Inheritance
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);

        System.out.print("a : ");
	    int a = sc.nextInt();
        sc.nextLine();
        System.out.print("b : ");
	    int b = sc.nextInt();
        sc.nextLine();

	    Calc calc = new Calc();
	    int c = calc.add(a,b);
	    System.out.println("addition of a and b (c): " + c);

        AdvCalc advcalc = new AdvCalc();
        int d = advcalc.add(a,c);
        int e = advcalc.mul(c,d);
        System.out.println("addition of a and c (d): " + d);
        System.out.println("Multiplication of c and d (e): " + e);

        SciCalc scicalc = new SciCalc();
        int f = scicalc.power(a,b);
        System.out.println("Power of a and b (f) : " + f);
        
        sc.close();
	}
}

class Calc{
    public int add(int a, int b){
        return a+b;
    }
    public int sub(int a, int b){
        return a-b;
    }
}

class AdvCalc extends Calc{
    public int mul(int a, int b){
        return a*b;
    }
    public int div(int a, int b){
        return a/b;
    }
}

class SciCalc extends AdvCalc{
    public int power(int a, int b){
        return (int)Math.pow(a,b);
    }
}