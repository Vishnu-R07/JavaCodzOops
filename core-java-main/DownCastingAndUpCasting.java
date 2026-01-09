// import java.util.*;

public class DownCastingAndUpCasting{
    public static void main(String []args){
        A a = new B();  // --------------------------------------------->UPCASTING
        a.display1();
        //a.display2(); won't work as its type is A.
        
        B b = (B) a;    // --------------------------------------------->DOWNCASTING
        b.display2();
    }
}

class A{
    public void display1(){
        System.out.println("xyz");
    }
}

class B extends A{
    public void display2(){
        System.out.println("abc");
    }
}