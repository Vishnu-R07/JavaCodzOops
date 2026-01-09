/*
 * 
 OVERRIDING

        When an inheritence is used, among different classes, it uses its own method without using parent class method with same name.

        --> Example : the method add() with same parameters but with different functionality in class AdvCalc.
 * 
 */


package oops.Overriding;

import java.util.*;

public class Overriding {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        AdvCalc ac = new AdvCalc();
        int c = ac.add(a,b);
        int d = ac.sub(a,b);
        System.out.println("Add : " + c + "\nSub : " + d);
        
        sc.close();
    }
}




