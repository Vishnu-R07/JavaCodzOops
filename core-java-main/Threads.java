public class Threads{
    public static void main(String []args){
        A a = new A();
        B b = new B();
        a.start();
        try{
            Thread.sleep(20);
        }
        catch(Exception e){
            System.out.println("Error");
        }
        b.start();
    }
}

class A extends Thread{
    public void run(){
        for(int i=0;i<100;i++){
            System.out.println("Hi");
            try{
                this.setPriority(1);
                Thread.sleep(10);
                Thread.sleep(10);
                Thread.sleep(10);
            }
            catch(Exception e){
                System.out.println("Error");
            }
        }
    }
}
class B extends Thread{
    public void run(){
        for(int i=0;i<100;i++){
            System.out.println("Hello....");
            try{
                this.setPriority(1);
                Thread.sleep(10);
                Thread.sleep(10);
                Thread.sleep(10);
            }
            catch(Exception e){
                System.out.println("Error");
            }
        }
    }
}

/*
 
public class Threads{
    static final Object lock = new Object();;
    public static void main(String []args){
        A a = new A();
        B b = new B();
        a.start();
        b.start();
    }
}

class A extends Thread{
    public void run(){
        for(int i=0;i<10;i++){
            synchronized(Threads.lock){
                System.out.println("Hi");
                Threads.lock.notify();
                try{
                    Thread.sleep(10);
                }
                catch(Exception e){
                    System.out.println("Error");
                }
            }
        }
    }
}
class B extends Thread{
    public void run(){
        for(int i=0;i<10;i++){
            synchronized(Threads.lock){
                System.out.println("Hello....");
                Threads.lock.notify();
                try{
                    Thread.sleep(10);
                }
                catch(Exception e){
                    System.out.println("Error");
                }
            }
        }
    }
}

 */