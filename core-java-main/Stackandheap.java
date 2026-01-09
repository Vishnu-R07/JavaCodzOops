import java.util.*;

public class Stackandheap{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();
        Calculator calc1 = new Calculator();
        System.out.println();
        System.out.println("calc.num : " + calc.num);
        System.out.println("Enter the calc.num : ");
        calc.num = sc.nextInt();
        System.out.println("calc.num : " + calc.num);
        System.out.println();
        System.out.println("calc1.num : " + calc1.num);
        System.out.println();
        sc.close();
    }
}

class Calculator{
    int num = 5;
}


/* We can change the variable value of other class from the main class without any error
  
 Ex : calc.num and calc1.num

 We have changed the value of num for object calc though it remains same for calc1 without repeating 
 the change that made for calc. It means we change the value for a particular class.

 */