/* 
    
PackageEx is located in oops package(FOLDER).
    --> It was imported as excuted in Package which in normal package(FOLDER).

    The class with public( means --> public class ClassName ) will only execute.

 */

import oops.PackageEx.PackageEx;

import java.util.*;
public class Package {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        A ac = new A();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = ac.add(a,b);
        System.out.println(c);

        System.out.println("\n" + ac.total);
        ac.total = 4;
        System.out.println(ac.total);
        sc.nextLine();
        ac.abc();

        sc.close();
    }
}

class A extends PackageEx{
    int total = PackageEx.total;
    
    public void abc(){
        System.out.println("PackageEx total : "  + PackageEx.total);
    }
}
