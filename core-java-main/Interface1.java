public class Interface1{
    public static void main(String [] args){
        Computer com1 = new Laptop();
        Computer com2 = new Android();
        System.out.println("\n");
        com1.apps();                        //calling methods without any methods.
        com1.update();
        com2.apps();
        com2.update();
        System.out.println("\n");
        
        
        Type type = new Type();            //calling methods using an object.
        type.apps(com1);
        type.update(com1);
        type.apps(com2);
        type.update(com2);
        System.out.println("\n");


        ((Laptop)com1).keyboard();          //accessing object type methods overcoming class type.
    }
}
interface Computer{
    void apps();
    void update();
}

class Laptop implements Computer{
    public void apps(){
        System.out.println("LAPTOP APPS");
    }
    public void update(){
        System.out.println("SYSTEM UPDATED");
    }
    public void keyboard(){
        System.out.println("KEYBOARD");
    }
}
class Android implements Computer{
    public void apps(){
        System.out.println("MOBILE APPS");
    }
    public void update(){
        System.out.println("Android UPDATED");
    }
    
}
class Type{
    public void update(Computer name){
        name.update();
    }
    public void apps(Computer name){
        name.apps();
    }
}