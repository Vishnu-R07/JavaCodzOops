public class MethodsWithParentClass {

    public static void main(String[] args){
        System.out.println("\nFor Parent : ");
        Parent parent = new Parent();
        System.out.println("\nFor Parent intializing Child1 : ");
        Parent child1 = new Child();
        System.out.println("\nFor Child2 : ");
        Child child2 = new Child(); 
        //Won't return the Child static method for the child2 object as it was already initialzed during the child2 object creation.
        // Any static method in a class will run only once, and calls the same satic method everytime
    }    
}

class Parent {
    {
        System.out.println("Parent class non-static initialiazer");
    }

    static {
        System.out.println("Parent class static initializer");
    }

    public Parent() {
        System.out.println("Parent : Inside the Parent constructor");
    }
}

class Child extends Parent {
    {
        System.out.println("Child class non-static initialiazer");
    }

    static {
        System.out.println("Child class static initializer");
    }

    public Child() {
        System.out.println("Child : Inside the Child constructor");
    }
}
