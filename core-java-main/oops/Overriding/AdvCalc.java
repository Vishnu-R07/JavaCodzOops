package oops.Overriding;


public class AdvCalc extends Calc{
    public int add(int a, int b){   //this add method overrides the add method from parent class(Calc).
        return a+b+1;
    }
}