/*Interface -------> It is used instead of abstract.
                ----> Every method inside an interface should be an abstract method.
                ----> implements IS USED INSTEAD OF extends.
*/

public class Interface {
    public static void main(String []args){
        Computer desk = new Desktop();
        Computer lap = new Laptop();
        Name chethan = new Name();
        chethan.appDev(lap);
        chethan.appDev(desk);
    }  
}

// abstract class Computer{
//     public abstract void show();
// }

interface Computer{
    void show();
}
class Laptop implements Computer{
    public void show(){
        System.out.println("Code, Run, Compile");
    }
}
class Desktop implements Computer{
    public void show(){
        System.out.println("Code, Run, Compile : Faster");
    }
}
class Name{
    public void appDev(Computer name){
        name.show();
    }
}