

public class InnerClass {
    public static void main(String []args){
        A a = new A()
        {
            public void show(){
                System.out.println("\nIn A - an anonymous inner class.");   //anonymous inner class
            }
        };
        a.show();

        A.B b = a.new B();      //Non-static class -------> owner-class object reference variable should be used before new(creating object).
        b.display();

        A.C c = new A.C();      //Static class -------> Class owner-name can be used after new.
        c.display();

        A.B.D d = b.new D();    //Non-static class inside a non-static-inner class.
        d.display();

        A.B.E e = new A.B.E();  //static class inside a non-static-inner class.
        e.display();

        A.C.F f = new A.C.F();  //static class inside a static-inner class.
        f.display();

        A.C.G g = c.new G();    //Non-static class inside a static-inner class.
        g.display();

    }
}

class A{
    public void show(){
        System.out.println("\nIn 'A' show.");
    }

    class B{
        public void display(){
            System.out.println("\nIn a B non-static inner class.");
        }
        class D{
            public void display(){
                System.out.println("\nIn a D non-static inner-inner class.");
            }
        }
        static class E{
            public void display(){
                System.out.println("\nIn a static E inner-inner class.");
            }
        }
    }

    static class C{
        public void display(){
            System.out.println("\nIn a static C inner class.");
        }
        static class F{
            public void display(){
                System.out.println("\nIn a static F static-inner class.");
            }
        }
        class G{
            public void display(){
                System.out.println("\nIn a G static-inner class.\n");
            }
        }
    }
}
