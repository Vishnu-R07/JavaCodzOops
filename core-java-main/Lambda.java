/*
 
LAMBDA expression (->)  -----> Only works for FUNCTIONAL INTERFACE
                                Functional Interface -----> A type of interface which accepts only ONE METHODS.
                        -----> It is used to reduce the code.
                        -----> Not need to type all the code like method name, or parameter type inside the methods.
                        -----> No need to write RETURN addit ionally for return methods.

 */




public class Lambda {
    public static void main(String []args){

        /*
        
        Lam l = new  Lam(){
            public void show(){
                System.out.println("In Lam show.");
            }
        };
        l.show();

        */

        Lam l = () -> System.out.println("In Lam show.");
        l.show();


        /*
         
        Lam1 addition = new Lam1(){
            public void add(int i, int j){
                return i+j;
            }
        };

         */
        Lam1 addition = (i,j) -> i+j;

        
        int result = addition.add(4,6);
        System.out.println(result);
    }
}

interface Lam{
    void show();
}

@FunctionalInterface
interface Lam1{
    int add(int i, int j);
}

