

public class AbstractingClass{
    public static void main(String []args){
        Car car =  new Bmw();
        car.driving();
        car.playMusic();

        Phone iqoo = new Iqoo();
        iqoo.calling();

    }
}



abstract class Car{                             //Abstract class cnanot be in called in main class.
public abstract void driving();                 //If abstract method is present in a class then the class should also be an abstract class.

    public void playMusic(){                    //An abstract class can contain both abstract methods and normal methods.
        System.out.println("Play Music..");
    }
}

class Bmw extends Car{                          //Child class extended to parent class which is an ABSTRACT class should have code for abstract methods of parent class.
    public void driving(){
        System.out.println("Driving..");
    }
}



abstract class Phone{                           //An abstract class can also contain all abstract methods.
    public abstract void calling();
    public abstract void games();
}

class Iqoo extends Phone{
    public void calling(){
        System.out.println("Call to a number");
    }
    public void games(){
        System.out.println("Play a game");
    }
}


abstract class Computer{                                //An abstract class can have all normal methods, but cannot be called in main class.
    public void msOffice(){
        System.out.println("Welcome to MS Office");     //This can overcome by extending the class with sub-class. So that we can call the sub-class in main class.
    }
    public void mail(){
        System.out.println("This is Email");
    }
}
