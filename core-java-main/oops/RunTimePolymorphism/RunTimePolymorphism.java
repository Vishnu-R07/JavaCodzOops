/*
Runtime polymrphism can be possible with Dynamic method dispatch.
            ---------> Run-time polymorphism ---> is achieved by overriding
            ---------> Compile-time polymorphism ---> is achieved by overloading

*/
package oops.RunTimePolymorphism;

public class RunTimePolymorphism {
    public static void main(String []args){
        A obj = new A();        //B obj = new A(); is wrong. Since only a parent class can handle child class.
        obj.show();

        obj = new B();
        obj.show();

        obj = new C();
        obj.show();
    }
}

class A{
    public void show(){
        System.out.println("In A show.");
    }
}
class B extends A{
    public void show(){
        System.out.println("In B show.");
    }
}
class C extends B{
    public void show(){
        System.out.println("In C show.");
    }
}